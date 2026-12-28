package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** SATUSEHAT administrative codes, never Khanza's internal region primary keys. */
public final class WilayahIhsService {
    public enum Level {
        PROVINSI("provinces","",2), KABUPATEN("cities","province_codes",4),
        KECAMATAN("districts","city_codes",6), DESA("sub-districts","district_codes",10);
        final String resource,filter; final int digits;
        Level(String resource,String filter,int digits) { this.resource=resource; this.filter=filter; this.digits=digits; }
    }
    public static final class Item {
        public final String code,name;
        public Item(String code,String name) { this.code=code; this.name=name; }
        @Override public String toString() { return name+"  ["+code+"]"; }
    }
    public static final class Result {
        public final List<Item> items;
        public final String note;
        Result(List<Item> items,String note) { this.items=Collections.unmodifiableList(items); this.note=note; }
    }
    private final RegistrasiIhsService api;
    private final Path folder;
    private static final ObjectMapper JSON=new ObjectMapper();
    private static final long TTL=30L*24*60*60*1000;

    public WilayahIhsService() throws Exception {
        api=new RegistrasiIhsService();
        byte[] hash=MessageDigest.getInstance("SHA-256").digest(api.wilayahEndpoint().getBytes(StandardCharsets.UTF_8));
        StringBuilder key=new StringBuilder(); for(byte b:hash) key.append(String.format("%02x",b & 255));
        folder=Paths.get("cache","satusehat-wilayah",key.toString());
    }

    public synchronized Result list(Level level,String parent,boolean force) throws Exception {
        int expected=level==Level.PROVINSI?0:level==Level.KABUPATEN?2:level==Level.KECAMATAN?4:6;
        if(!parent.matches("[0-9]{"+expected+"}")) throw new IOException("Pilih wilayah induk terlebih dahulu.");
        Path file=folder.resolve(level.resource+"-"+(parent.isEmpty()?"all":parent)+".json");
        List<Item> cached=null; long saved=0;
        try {
            JsonNode root=JSON.readTree(file.toFile()); saved=root.path("saved").asLong();
            if(!parent.equals(root.path("parent").asText()) || !level.name().equals(root.path("level").asText())) throw new IOException();
            cached=parseItems(root.path("data"),level,parent);
            if(!force && saved>0 && System.currentTimeMillis()-saved<TTL)
                return new Result(cached,"Data wilayah tersimpan. Ketik nama atau kode untuk mencari.");
        } catch(Exception ignored) { cached=null; }
        try {
            LinkedHashMap<String,Item> all=new LinkedHashMap<>();
            String cursor="";
            int total=-1;
            for(int page=1;page<=100;page++) {
                String query=level.resource+"?current_page="+page;
                if(!parent.isEmpty()) query+="&"+level.filter+"="+parent;
                if(!cursor.isEmpty()) query+="&next="+URLEncoder.encode(cursor,"UTF-8");
                JsonNode root=api.wilayahRequest(query);
                if(root.path("status").asInt()!=200 || root.path("error").asBoolean(true)) throw new IOException("Respons wilayah tidak valid.");
                List<Item> batch=parseItems(root.path("data"),level,parent);
                JsonNode meta=root.path("meta").path("page");
                int pages=meta.path("total_page").asInt(-1), count=meta.path("total").asInt(-1);
                if(meta.path("current").asInt(-1)!=page || pages<0 || pages>100 || count<0
                        || (total>=0 && total!=count)) throw new IOException("Halaman wilayah tidak lengkap.");
                total=count;
                for(Item item:batch) if(all.put(item.code,item)!=null) throw new IOException("Halaman wilayah berulang.");
                if(all.size()>total) throw new IOException("Jumlah wilayah tidak sesuai.");
                // Some live responses round total_page down (38 provinces / 10 => 3).
                // Completion must follow the declared item count, not that rounded page count.
                if(all.size()==total) {
                    List<Item> items=new ArrayList<>(all.values());
                    items.sort(Comparator.comparing(item->item.name.toUpperCase(Locale.ROOT)));
                    boolean stored=save(file,level,parent,items);
                    return new Result(items,stored?"Data Master Wilayah SATUSEHAT. Ketik nama atau kode untuk mencari.":
                            "Data SATUSEHAT dimuat; cache lokal tidak dapat disimpan.");
                }
                String next=root.path("meta").path("cursors").path("next").asText();
                if(batch.isEmpty() || next.isEmpty() || next.equals(cursor)) throw new IOException("Kursor wilayah tidak lengkap.");
                cursor=next;
            }
            throw new IOException("Terlalu banyak halaman wilayah.");
        } catch(Exception e) {
            if(cached!=null) return new Result(cached,"Gagal memperbarui; memakai data tersimpan tanggal "
                    +new java.text.SimpleDateFormat("dd-MM-yyyy").format(new Date(saved))+". Periksa kembali jika ada pemekaran wilayah.");
            throw e;
        }
    }
    public static List<Item> parseItems(JsonNode data,Level level,String parent) throws IOException {
        if(!data.isArray()) throw new IOException("Daftar wilayah tidak valid.");
        List<Item> result=new ArrayList<>(); Set<String> seen=new HashSet<>();
        for(JsonNode row:data) {
            String code=row.path("code").asText(),name=row.path("name").asText().trim();
            if(!code.matches("[0-9]{"+level.digits+"}") || name.isEmpty() || !code.startsWith(parent)
                    || !parent.equals(row.path("parent_code").asText()) || !seen.add(code))
                throw new IOException("Kode wilayah tidak sesuai induknya.");
            result.add(new Item(code,name));
        }
        return result;
    }
    private static boolean save(Path file,Level level,String parent,List<Item> items) {
        Path temp=null;
        try {
            Files.createDirectories(file.getParent()); temp=Files.createTempFile(file.getParent(),"wilayah-",".tmp");
            ObjectNode root=JSON.createObjectNode(); root.put("saved",System.currentTimeMillis());
            root.put("level",level.name()); root.put("parent",parent);
            root.putArray("data");
            for(Item item:items) {
                ObjectNode row=root.withArray("data").addObject(); row.put("code",item.code); row.put("name",item.name); row.put("parent_code",parent);
            }
            JSON.writeValue(temp.toFile(),root);
            try { Files.move(temp,file,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING); }
            catch(AtomicMoveNotSupportedException e) { Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING); }
            return true;
        } catch(Exception e) { return false; }
        finally { if(temp!=null) try { Files.deleteIfExists(temp); } catch(Exception ignored) { } }
    }
    public static String error(Exception error) {
        Throwable e=error;
        while(e instanceof java.util.concurrent.ExecutionException && e.getCause()!=null) e=e.getCause();
        if(e instanceof RegistrasiIhsService.ApiFailure) {
            RegistrasiIhsService.ApiFailure failure=(RegistrasiIhsService.ApiFailure)e;
            return "Master Wilayah gagal dimuat (HTTP "+failure.status+"). Periksa izin akses Master Wilayah dan konfigurasi SATUSEHAT.";
        }
        return "Wilayah belum dapat dimuat. Periksa koneksi/konfigurasi SATUSEHAT, kemudian klik Muat ulang.";
    }
}
