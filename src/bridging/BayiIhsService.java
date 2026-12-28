package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

/** Explicit newborn creation only. No network calls are made by table renderers. */
public final class BayiIhsService {
    private final RegistrasiIhsService api;
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final String MATERNAL = "https://fhir.kemkes.go.id/id/nik-ibu";

    /** Messages are authored here; raw API responses and credentials are never shown. */
    public static final class Problem extends Exception {
        public Problem(String message) { super(message); }
    }
    public static final class Bayi {
        public final String rm, nik, nama, lahir, jk, alamat, ibu, telepon;
        public Bayi(String rm, String nik, String nama, String lahir, String jk,
                String alamat, String ibu, String telepon) {
            this.rm=rm; this.nik=nik; this.nama=nama; this.lahir=lahir; this.jk=jk;
            this.alamat=alamat; this.ibu=ibu; this.telepon=telepon;
        }
        public String gender() { return "L".equals(jk) ? "male" : "P".equals(jk) ? "female" : ""; }
    }
    public static final class Form {
        public final Bayi bayi;
        public String nikIbu="", namaIbu="", telepon="", alamat="", kota="", pos="";
        public String provinsi="", kabupaten="", kecamatan="", kelurahan="", rt="", rw="";
        public int urutan;
        public Form(Bayi bayi) { this.bayi=bayi; }
        public void validate() throws Problem {
            if (!nikIbu.matches("[0-9]{16}") || nikIbu.matches("0+")) throw new Problem("NIK ibu harus 16 digit dan bukan seluruhnya nol.");
            if (bayi.nik.matches("[0-9]{16}") && !bayi.nik.matches("0+"))
                throw new Problem("Pasien sudah memiliki NIK. Gunakan pengecekan IHS berdasarkan NIK pasien.");
            if (bayi.nama.trim().isEmpty() || bayi.gender().isEmpty()) throw new Problem("Nama/jenis kelamin bayi belum lengkap. Perbaiki master pasien.");
            try {
                if (LocalDate.parse(bayi.lahir).isAfter(LocalDate.now())) throw new IllegalArgumentException();
            } catch (Exception e) { throw new Problem("Tanggal lahir bayi tidak valid. Perbaiki master pasien."); }
            if (urutan < 0 || urutan > 20) throw new Problem("Urutan kelahiran tidak valid.");
            if (alamat.isEmpty() || kota.isEmpty() || !pos.matches("[0-9]{5}"))
                throw new Problem("Lengkapi alamat ibu, nama kota/kabupaten, dan kode pos 5 digit.");
            if (!provinsi.matches("[0-9]{2}") || !kabupaten.matches("[0-9]{4}")
                    || !kecamatan.matches("[0-9]{6}") || !kelurahan.matches("[0-9]{10}")
                    || !kabupaten.startsWith(provinsi) || !kecamatan.startsWith(kabupaten) || !kelurahan.startsWith(kecamatan))
                throw new Problem("Kode wilayah Kemendagri harus berurutan: provinsi 2, kabupaten/kota 4, kecamatan 6, desa 10 digit (tanpa titik).");
            if (!rt.matches("[0-9]{1,3}") || !rw.matches("[0-9]{1,3}")) throw new Problem("RT dan RW harus 1 sampai 3 digit.");
        }
    }
    public static final class Search {
        public final List<JsonNode> candidates;
        public final String id;
        Search(List<JsonNode> candidates, String id) { this.candidates=candidates; this.id=id; }
    }

    public BayiIhsService() throws Exception { api = new RegistrasiIhsService(); }

    public Bayi baca(String rm) throws Exception {
        try (Connection c=api.connect(); PreparedStatement q=c.prepareStatement(
                "SELECT no_rkm_medis,COALESCE(no_ktp,''),nm_pasien,tgl_lahir,jk,COALESCE(alamat,''),COALESCE(nm_ibu,''),COALESCE(no_tlp,'') FROM pasien WHERE no_rkm_medis=?")) {
            q.setString(1,rm); q.setQueryTimeout(15);
            try (ResultSet r=q.executeQuery()) {
                if (!r.next()) throw new Problem("Data pasien tidak ditemukan.");
                return new Bayi(r.getString(1),r.getString(2).trim(),r.getString(3),r.getString(4),r.getString(5),
                        r.getString(6),r.getString(7),r.getString(8));
            }
        }
    }

    public String endpoint() throws Exception { return api.patientEndpoint(); }

    public Search periksa(Form f) throws Exception {
        f.validate();
        if (api.cari(f.nikIbu).isEmpty()) throw new Problem("IHS ibu belum ditemukan. Selesaikan pendaftaran IHS ibu terlebih dahulu.");
        return cariBayi(f);
    }

    private Search cariBayi(Form f) throws Exception {
        return parseSearch(api.patientRequest("?identifier=" + URLEncoder.encode(MATERNAL+"|"+f.nikIbu,"UTF-8"),null),f);
    }

    public static String name(JsonNode p) { return p.path("name").path(0).path("text").asText(); }
    private static String normalized(String s) { return s.trim().replaceAll("\\s+"," ").toUpperCase(Locale.ROOT); }
    private static boolean motherMatches(JsonNode p, String nik) {
        for (JsonNode i:p.path("identifier")) {
            if (MATERNAL.equals(i.path("system").asText()) && RegistrasiIhsService.nikSesuai(nik,i.path("value").asText())) return true;
        }
        return false;
    }
    private static boolean identityMatches(JsonNode p, Form f) {
        return "Patient".equals(p.path("resourceType").asText()) && motherMatches(p,f.nikIbu)
                && normalized(f.bayi.nama).equals(normalized(name(p)))
                && f.bayi.lahir.equals(p.path("birthDate").asText()) && f.bayi.gender().equals(p.path("gender").asText())
                && p.path("multipleBirthInteger").isIntegralNumber() && p.path("multipleBirthInteger").asInt(-1)==f.urutan;
    }
    public static String parseCreated(JsonNode p, Form f) throws Problem {
        String id=p.path("id").asText().trim();
        if (!identityMatches(p,f) || id.isEmpty() || id.length()>100)
            throw new Problem("Identitas pada respons Patient tidak cocok/lengkap. Jangan kirim ulang sebelum hasil diperiksa.");
        return id;
    }

    public static Search parseSearch(JsonNode root, Form f) throws Problem {
        if (!"Bundle".equals(root.path("resourceType").asText()) || !"searchset".equals(root.path("type").asText())
                || (root.has("entry") && !root.path("entry").isArray())) throw new Problem("Respons pencarian bayi tidak valid; pembuatan dibatalkan.");
        for (JsonNode link:root.path("link")) if ("next".equals(link.path("relation").asText()))
            throw new Problem("Hasil pencarian bayi memiliki halaman lanjutan. Verifikasi seluruh hasil sebelum membuat IHS.");
        JsonNode entries=root.path("entry");
        if ((entries.size()==0 && root.path("total").asInt(-1)!=0)
                || (root.has("total") && root.path("total").asInt(-1)!=entries.size()))
            throw new Problem("Hasil pencarian bayi belum lengkap; pembuatan dibatalkan.");
        List<JsonNode> patients=new ArrayList<>();
        String id="";
        for (JsonNode entry:entries) {
            JsonNode p=entry.path("resource");
            if (!"Patient".equals(p.path("resourceType").asText()) || !motherMatches(p,f.nikIbu)
                    || p.path("id").asText().isEmpty() || p.path("birthDate").asText().isEmpty()
                    || !p.path("multipleBirthInteger").isIntegralNumber())
                throw new Problem("Identitas hasil pencarian bayi tidak lengkap. Verifikasi di SATUSEHAT sebelum membuat IHS.");
            patients.add(p);
            if (identityMatches(p,f)) {
                String found=parseCreated(p,f);
                if (!id.isEmpty() && !id.equals(found)) throw new Problem("Lebih dari satu IHS cocok dengan bayi ini. Perlu verifikasi sebelum disimpan.");
                id=found;
            } else if (f.bayi.lahir.equals(p.path("birthDate").asText()) && p.path("multipleBirthInteger").asInt(-1)==f.urutan) {
                throw new Problem("Ada bayi dengan tanggal dan urutan kelahiran yang sama, tetapi nama/jenis kelamin berbeda atau tersamarkan. Verifikasi data terlebih dahulu.");
            }
        }
        return new Search(patients,id);
    }

    public static ObjectNode payload(Form f) throws Problem {
        f.validate();
        ObjectNode p=JSON.createObjectNode();
        p.put("resourceType","Patient");
        p.putObject("meta").putArray("profile").add("https://fhir.kemkes.go.id/r4/StructureDefinition/Patient");
        ObjectNode identifier=p.putArray("identifier").addObject();
        identifier.put("use","official"); identifier.put("system",MATERNAL); identifier.put("value",f.nikIbu);
        p.put("active",true);
        ObjectNode name=p.putArray("name").addObject(); name.put("use","official"); name.put("text",f.bayi.nama);
        p.put("gender",f.bayi.gender()); p.put("birthDate",f.bayi.lahir); p.put("deceasedBoolean",false);
        p.put("multipleBirthInteger",f.urutan);
        ObjectNode address=p.putArray("address").addObject();
        address.put("use","home"); address.putArray("line").add(f.alamat);
        address.put("city",f.kota); address.put("postalCode",f.pos); address.put("country","ID");
        ObjectNode ext=address.putArray("extension").addObject();
        ext.put("url","https://fhir.kemkes.go.id/r4/StructureDefinition/administrativeCode");
        com.fasterxml.jackson.databind.node.ArrayNode codes=ext.putArray("extension");
        String[] keys={"province","city","district","village","rt","rw"};
        String[] values={f.provinsi,f.kabupaten,f.kecamatan,f.kelurahan,f.rt,f.rw};
        for (int i=0;i<keys.length;i++) { ObjectNode code=codes.addObject(); code.put("url",keys[i]); code.put("valueCode",values[i]); }
        ObjectNode marital=p.putObject("maritalStatus");
        ObjectNode coding=marital.putArray("coding").addObject();
        coding.put("system","http://terminology.hl7.org/CodeSystem/v3-MaritalStatus");
        coding.put("code","S"); coding.put("display","Never Married"); marital.put("text","Never Married");
        if (!f.telepon.isEmpty()) {
            ObjectNode phone=p.putArray("telecom").addObject(); phone.put("system","phone"); phone.put("value",f.telepon); phone.put("use","mobile");
        }
        if (!f.namaIbu.isEmpty()) {
            ObjectNode contact=p.putArray("contact").addObject();
            ObjectNode relation=contact.putArray("relationship").addObject().putArray("coding").addObject();
            relation.put("system","http://terminology.hl7.org/CodeSystem/v2-0131"); relation.put("code","C");
            ObjectNode mother=contact.putObject("name"); mother.put("use","official"); mother.put("text",f.namaIbu);
            if (!f.telepon.isEmpty()) {
                ObjectNode phone=contact.putArray("telecom").addObject(); phone.put("system","phone"); phone.put("value",f.telepon); phone.put("use","mobile");
            }
        }
        ObjectNode communication=p.putArray("communication").addObject();
        ObjectNode language=communication.putObject("language"); ObjectNode lang=language.putArray("coding").addObject();
        lang.put("system","urn:ietf:bcp:47"); lang.put("code","id-ID"); lang.put("display","Indonesian");
        language.put("text","Indonesian"); communication.put("preferred",true);
        return p;
    }

    /** Persist only a hash marker, no demographics/token/body. It survives a crash or restart. */
    private Path marker(Form f) throws Exception {
        byte[] digest=MessageDigest.getInstance("SHA-256").digest((endpoint()+"|"+f.bayi.rm).getBytes(StandardCharsets.UTF_8));
        StringBuilder name=new StringBuilder(); for (byte b:digest) name.append(String.format("%02x",b & 255));
        return Paths.get("cache","ihs-bayi-pending",name+".pending");
    }

    public String simpan(Form f, boolean allowCreate) throws Exception {
        f.validate();
        String lock="khanza.bayi."+f.bayi.rm;
        try (Connection c=api.connect()) {
            try (PreparedStatement q=c.prepareStatement("SELECT GET_LOCK(?,0)")) {
                q.setString(1,lock);
                try (ResultSet r=q.executeQuery()) { if (!r.next() || r.getInt(1)!=1) throw new Problem("Bayi ini sedang diproses petugas lain. Coba periksa kembali nanti."); }
            }
            try {
                Bayi current=baca(f.bayi.rm);
                if (!current.nik.equals(f.bayi.nik) || !current.nama.equals(f.bayi.nama)
                        || !Objects.equals(current.lahir,f.bayi.lahir) || !current.jk.equals(f.bayi.jk))
                    throw new Problem("Data master bayi sudah berubah. Tutup form dan buka kembali.");
                RegistrasiIhsService.Pasien cached=api.baca(Collections.singletonList(f.bayi.rm)).get(f.bayi.rm);
                if (cached==null) throw new Problem("Data bayi tidak ditemukan.");
                if (!cached.ihs.isEmpty()) return cached.ihs;
                Search found=periksa(f); // Recheck immediately before POST, never use an old UI result.
                String id=found.id;
                Path pending=marker(f);
                if (id.isEmpty()) {
                    if (!allowCreate) throw new Problem("IHS sebelumnya tidak lagi ditemukan. Lakukan pemeriksaan ulang.");
                    if (Files.exists(pending)) throw new Problem("Pengiriman sebelumnya belum terkonfirmasi. Pencarian belum menemukan bayi; jangan POST ulang. Minta admin merekonsiliasi hasil SATUSEHAT terlebih dahulu.");
                    String body=payload(f).toString();
                    Files.createDirectories(pending.getParent());
                    Files.createFile(pending);
                    try { id=parseCreated(api.patientRequest("",body),f); }
                    catch (RegistrasiIhsService.ApiFailure e) {
                        if (e.tokenRequest || e.status==400 || e.status==401 || e.status==403 || e.status==422) Files.deleteIfExists(pending);
                        throw new Problem("POST Patient gagal (HTTP "+e.status+"). Periksa data, kredensial, dan endpoint. Untuk hasil tidak pasti, lakukan pencarian sebelum mencoba lagi.");
                    } catch (Exception e) {
                        throw new Problem("Hasil POST Patient belum dapat dipastikan. Jangan kirim ulang; gunakan Periksa IHS untuk mencari hasil pengiriman sebelumnya.");
                    }
                }
                try {
                    RegistrasiIhsService.simpan(c,cached,id,new String[]{f.bayi.nama,f.bayi.lahir,f.bayi.jk});
                } catch (Exception e) {
                    throw new Problem("IHS ditemukan/dibuat: "+id+", tetapi gagal disimpan ke RM bayi. Periksa konflik RM/koneksi database, lalu gunakan Periksa IHS; jangan buat pasien baru.");
                }
                Files.deleteIfExists(pending);
                return id;
            } finally {
                try (PreparedStatement q=c.prepareStatement("SELECT RELEASE_LOCK(?)")) { q.setString(1,lock); q.execute(); }
            }
        }
    }

    public static String error(Exception e) {
        Throwable cause=e;
        while (cause instanceof java.util.concurrent.ExecutionException && cause.getCause()!=null) cause=cause.getCause();
        if (cause instanceof Problem) return cause.getMessage();
        if (cause instanceof SQLException) return "Gagal membaca/menyimpan data bayi. Periksa koneksi database dan struktur tabel.";
        return RegistrasiIhsService.alasanGagal(cause instanceof Exception ? (Exception)cause : e);
    }
}
