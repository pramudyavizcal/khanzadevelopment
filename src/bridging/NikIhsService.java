package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

/** User-initiated Patient creation. Preparing a response never attaches it to a local RM. */
public final class NikIhsService {
    private final RegistrasiIhsService api=new RegistrasiIhsService();
    private static final ObjectMapper JSON=new ObjectMapper();
    private static final String NIK_SYSTEM="https://fhir.kemkes.go.id/id/nik";
    public NikIhsService() throws Exception { }
    public static final class Problem extends Exception { public Problem(String message) { super(message); } }
    public static final class Pasien {
        public final String rm,nik,nama,lahir,jk,alamat,kontak,nikah;
        public Pasien(String rm,String nik,String nama,String lahir,String jk,String alamat,String kontak,String nikah) {
            this.rm=rm; this.nik=nik; this.nama=nama; this.lahir=lahir; this.jk=jk;
            this.alamat=alamat; this.kontak=kontak; this.nikah=nikah;
        }
        public String gender() { return "L".equals(jk)?"male":"P".equals(jk)?"female":""; }
        public void validate() throws Problem {
            if(!nik.matches("[0-9]{16}") || nik.matches("0+")) throw new Problem("NIK pasien harus 16 digit. Perbaiki NIK di master pasien terlebih dahulu.");
            if(nama.trim().isEmpty() || gender().isEmpty()) throw new Problem("Nama/jenis kelamin belum lengkap. Perbaiki master pasien.");
            try { if(LocalDate.parse(lahir).isAfter(LocalDate.now())) throw new IllegalArgumentException(); }
            catch(Exception e) { throw new Problem("Tanggal lahir tidak valid. Perbaiki master pasien."); }
        }
    }
    public enum Nikah {
        S("Belum pernah menikah","Never Married"), M("Menikah","Married"),
        D("Cerai hidup","Divorced"), W("Cerai mati","Widowed");
        public final String label,display;
        Nikah(String label,String display) { this.label=label; this.display=display; }
        @Override public String toString() { return label; }
    }
    public static final class Form {
        public final Pasien pasien;
        public String alamat="",kota="",pos="",provinsi="",kabupaten="",kecamatan="",desa="",rt="",rw="",kontak="",telepon="";
        public Nikah nikah;
        public boolean deceased;
        public int urutan;
        public Form(Pasien pasien) { this.pasien=pasien; }
        public void validate() throws Problem {
            pasien.validate();
            if(alamat.isEmpty() || kota.isEmpty() || !pos.matches("[0-9]{5}")) throw new Problem("Lengkapi alamat sesuai KTP, wilayah, dan kode pos 5 digit.");
            if(!provinsi.matches("[0-9]{2}") || !kabupaten.matches("[0-9]{4}") || !kecamatan.matches("[0-9]{6}")
                    || !desa.matches("[0-9]{10}") || !kabupaten.startsWith(provinsi) || !kecamatan.startsWith(kabupaten) || !desa.startsWith(kecamatan))
                throw new Problem("Pilih wilayah berurutan sampai desa/kelurahan.");
            if(!rt.matches("[0-9]{1,3}") || !rw.matches("[0-9]{1,3}")) throw new Problem("RT/RW harus 1 sampai 3 digit.");
            if(nikah==null) throw new Problem("Pilih status perkawinan. Janda/duda perlu dibedakan cerai hidup atau cerai mati.");
            if(urutan<0 || urutan>20) throw new Problem("Urutan kelahiran tidak valid.");
            if(!telepon.isEmpty() && kontak.isEmpty()) throw new Problem("Isi nama kontak untuk nomor telepon kontak tersebut.");
        }
    }
    public static final class Hasil {
        public final String id,nama,lahir,gender;
        private final String nik;
        private Hasil(String id,String nama,String lahir,String gender,String nik) {
            this.id=id; this.nama=nama; this.lahir=lahir; this.gender=gender; this.nik=nik;
        }
        public boolean berbeda(Pasien p) {
            return !normal(nama).equals(normal(p.nama)) || !lahir.equals(p.lahir) || !gender.equals(p.gender());
        }
    }
    private static String normal(String s) { return s.trim().replaceAll("\\s+"," ").toUpperCase(Locale.ROOT); }
    public Pasien baca(String rm) throws Exception {
        api.requireManualReview(rm); // Keep automatic lookup from attaching an unreviewed response after restart.
        try(Connection c=api.connect(); PreparedStatement q=c.prepareStatement(
                "SELECT no_rkm_medis,COALESCE(no_ktp,''),nm_pasien,tgl_lahir,jk,COALESCE(alamat,''),COALESCE(namakeluarga,''),COALESCE(stts_nikah,'') FROM pasien WHERE no_rkm_medis=?")) {
            q.setString(1,rm); q.setQueryTimeout(15);
            try(ResultSet r=q.executeQuery()) {
                if(!r.next()) throw new Problem("Pasien tidak ditemukan.");
                return new Pasien(r.getString(1),r.getString(2).trim(),r.getString(3),r.getString(4),r.getString(5),r.getString(6),r.getString(7),r.getString(8));
            }
        }
    }
    public String endpoint() throws Exception { return api.patientEndpoint(); }
    public Hasil periksa(Pasien p) throws Exception {
        p.validate();
        return parseSearch(api.patientRequest("?identifier="+URLEncoder.encode(NIK_SYSTEM+"|"+p.nik,"UTF-8"),null),p.nik);
    }
    public static Hasil parsePatient(JsonNode root,String nik) throws Problem {
        if(root==null || !"Patient".equals(root.path("resourceType").asText())) throw new Problem("Respons bukan Patient yang valid.");
        boolean match=false;
        for(JsonNode i:root.path("identifier")) if(NIK_SYSTEM.equals(i.path("system").asText())
                && RegistrasiIhsService.nikSesuai(nik,i.path("value").asText())) match=true;
        String id=root.path("id").asText().trim();
        if(!match || !id.matches("[A-Za-z0-9.-]{1,64}")) throw new Problem("NIK/ID pada respons tidak sesuai. IHS tidak disimpan; periksa hasil di SATUSEHAT.");
        if(root.has("active") && !root.path("active").asBoolean()) throw new Problem("Patient pada respons sudah tidak aktif. Periksa identitas di SATUSEHAT.");
        String name="";
        for(JsonNode n:root.path("name")) {
            if(name.isEmpty() || "official".equals(n.path("use").asText())) name=n.path("text").asText();
            if("official".equals(n.path("use").asText())) break;
        }
        return new Hasil(id,name,root.path("birthDate").asText(),root.path("gender").asText(),nik);
    }
    public static Hasil parseSearch(JsonNode root,String nik) throws Problem {
        if(root==null || !"Bundle".equals(root.path("resourceType").asText()) || !"searchset".equals(root.path("type").asText())
                || (root.has("entry") && !root.path("entry").isArray())) throw new Problem("Respons pencarian tidak valid; pembuatan dibatalkan.");
        JsonNode entries=root.path("entry");
        if(entries.size()==0) {
            if(root.path("total").asInt(-1)!=0) throw new Problem("Hasil pencarian belum lengkap.");
            for(JsonNode link:root.path("link")) if("next".equals(link.path("relation").asText())) throw new Problem("Pencarian memiliki halaman lanjutan.");
            return null;
        }
        if(root.path("total").asInt(-1)==0) throw new Problem("Jumlah hasil pencarian tidak sesuai.");
        // Same response order as existing registration lookup; never fall through an invalid first entry.
        return parsePatient(entries.get(0).path("resource"),nik);
    }
    public static ObjectNode payload(Form f) throws Problem {
        f.validate(); ObjectNode p=JSON.createObjectNode();
        p.put("resourceType","Patient"); p.putObject("meta").putArray("profile").add("https://fhir.kemkes.go.id/r4/StructureDefinition/Patient");
        ObjectNode i=p.putArray("identifier").addObject(); i.put("use","official"); i.put("system",NIK_SYSTEM); i.put("value",f.pasien.nik);
        p.put("active",true); ObjectNode n=p.putArray("name").addObject(); n.put("use","official"); n.put("text",f.pasien.nama);
        p.put("gender",f.pasien.gender()); p.put("birthDate",f.pasien.lahir); p.put("deceasedBoolean",f.deceased); p.put("multipleBirthInteger",f.urutan);
        ObjectNode a=p.putArray("address").addObject(); a.put("use","home"); a.putArray("line").add(f.alamat);
        a.put("city",f.kota); a.put("postalCode",f.pos); a.put("country","ID");
        ObjectNode e=a.putArray("extension").addObject(); e.put("url","https://fhir.kemkes.go.id/r4/StructureDefinition/administrativeCode");
        e.putArray("extension");
        String[] keys={"province","city","district","village","rw","rt"}, values={f.provinsi,f.kabupaten,f.kecamatan,f.desa,f.rw,f.rt};
        for(int k=0;k<keys.length;k++) { ObjectNode code=e.withArray("extension").addObject(); code.put("url",keys[k]); code.put("valueCode",values[k]); }
        ObjectNode m=p.putObject("maritalStatus"), mc=m.putArray("coding").addObject();
        mc.put("system","http://terminology.hl7.org/CodeSystem/v3-MaritalStatus"); mc.put("code",f.nikah.name()); mc.put("display",f.nikah.display); m.put("text",f.nikah.display);
        if(!f.kontak.isEmpty()) {
            ObjectNode c=p.putArray("contact").addObject(), rel=c.putArray("relationship").addObject().putArray("coding").addObject();
            rel.put("system","http://terminology.hl7.org/CodeSystem/v2-0131"); rel.put("code","C");
            ObjectNode cn=c.putObject("name"); cn.put("use","official"); cn.put("text",f.kontak);
            if(!f.telepon.isEmpty()) { ObjectNode t=c.putArray("telecom").addObject(); t.put("system","phone"); t.put("value",f.telepon); t.put("use","mobile"); }
        }
        ObjectNode comm=p.putArray("communication").addObject(), lang=comm.putObject("language"), coding=lang.putArray("coding").addObject();
        coding.put("system","urn:ietf:bcp:47"); coding.put("code","id-ID"); coding.put("display","Indonesian"); lang.put("text","Indonesian"); comm.put("preferred",true);
        return p;
    }
    private String key(Pasien p) throws Exception {
        byte[] bytes=MessageDigest.getInstance("SHA-256").digest((endpoint()+"|"+p.nik).getBytes(StandardCharsets.UTF_8));
        StringBuilder b=new StringBuilder(); for(byte v:bytes) b.append(String.format("%02x",v & 255)); return b.toString();
    }
    private Path marker(Pasien p) throws Exception { return Paths.get("cache","ihs-nik-pending",key(p)+".pending"); }
    private void unchanged(Pasien p) throws Exception {
        Pasien now=baca(p.rm);
        if(!p.nik.equals(now.nik) || !p.nama.equals(now.nama) || !Objects.equals(p.lahir,now.lahir) || !p.jk.equals(now.jk))
            throw new Problem("Identitas master pasien sudah berubah. Tutup form lalu buka kembali.");
    }
    /** Rechecks before POST. The caller saves matching identities automatically; differences require review. */
    public Hasil siapkan(Form f) throws Exception {
        f.validate(); String lock="khanza.nik."+key(f.pasien).substring(0,40);
        try(Connection c=api.connect()) {
            try(PreparedStatement q=c.prepareStatement("SELECT GET_LOCK(?,0)")) {
                q.setString(1,lock); try(ResultSet r=q.executeQuery()) { if(!r.next() || r.getInt(1)!=1) throw new Problem("NIK ini sedang diproses petugas lain. Periksa kembali nanti."); }
            }
            try {
                unchanged(f.pasien);
                Hasil found=periksa(f.pasien); if(found!=null) return found;
                RegistrasiIhsService.Pasien cached=api.baca(Collections.singletonList(f.pasien.rm)).get(f.pasien.rm);
                if(cached==null) throw new Problem("Pasien tidak ditemukan.");
                if(!cached.ihs.isEmpty()) throw new Problem("RM sudah memiliki IHS lokal tetapi tidak ditemukan pada pencarian. Periksa kesesuaian lingkungan/cache; POST dibatalkan.");
                Path pending=marker(f.pasien);
                if(Files.exists(pending)) throw new Problem("Hasil POST sebelumnya belum terselesaikan. Jangan POST ulang; periksa hasil SATUSEHAT dan lakukan rekonsiliasi.");
                String body=payload(f).toString(); Files.createDirectories(pending.getParent()); Files.createFile(pending);
                try { return parsePatient(api.patientRequest("",body),f.pasien.nik); }
                catch(RegistrasiIhsService.ApiFailure ex) {
                    if(ex.tokenRequest || ex.status==400 || ex.status==401 || ex.status==403 || ex.status==422) Files.deleteIfExists(pending);
                    throw new Problem("POST Patient gagal (HTTP "+ex.status+"). Periksa data, izin API, dan endpoint. Gunakan Periksa IHS sebelum mencoba lagi.");
                } catch(Exception ex) { throw new Problem("Hasil POST belum terkonfirmasi atau identitas respons tidak sesuai. Jangan POST ulang; gunakan Periksa IHS atau rekonsiliasi SATUSEHAT."); }
            } finally { try(PreparedStatement q=c.prepareStatement("SELECT RELEASE_LOCK(?)")) { q.setString(1,lock); q.execute(); } }
        }
    }
    public void simpan(Pasien p,Hasil result) throws Exception {
        p.validate();
        if(result==null || !p.nik.equals(result.nik)) throw new Problem("Hasil IHS bukan untuk NIK terpilih.");
        try(Connection c=api.connect()) {
            RegistrasiIhsService.simpan(c,new RegistrasiIhsService.Pasien(p.rm,p.nik,""),result.id,new String[]{p.nama,p.lahir,p.jk});
        } catch(Exception e) { throw new Problem("IHS "+result.id+" belum tersimpan. Periksa perubahan master pasien, konflik IHS pada RM lain, atau koneksi database. Jangan membuat Patient lagi."); }
        try { Files.deleteIfExists(marker(p)); } catch(Exception ignored) { /* Cache saved; retained marker is safe. */ }
        try { api.clearManualReview(p.rm); }
        catch(Exception e) { throw new Problem("IHS sudah tersimpan, tetapi penanda peninjauan belum dapat dihapus. Periksa izin folder cache lalu ulangi penyimpanan."); }
    }
    public static String error(Exception e) {
        Throwable cause=e; while(cause instanceof java.util.concurrent.ExecutionException && cause.getCause()!=null) cause=cause.getCause();
        if(cause instanceof Problem) return cause.getMessage();
        if(cause instanceof SQLException) return "Gagal membaca data pasien/cache IHS. Periksa koneksi database.";
        return RegistrasiIhsService.alasanGagal(cause instanceof Exception?(Exception)cause:e);
    }
}
