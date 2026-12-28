package bridging;

import AESsecurity.EnkripsiAES;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.*;

/** Shared token/HTTP transport and local IHS cache; creation requires an explicit workflow. */
public final class RegistrasiIhsService {
    public static final class ApiFailure extends IOException {
        public final int status;
        public final boolean tokenRequest, productMismatch;
        public ApiFailure(int status, boolean tokenRequest, boolean productMismatch) {
            super("HTTP " + status);
            this.status = status; this.tokenRequest = tokenRequest; this.productMismatch = productMismatch;
        }
    }

    /** Only fixed, safe descriptions; never display arbitrary response bodies or exception messages. */
    public static String alasanGagal(Exception error) {
        if (error instanceof ApiFailure) {
            ApiFailure failure = (ApiFailure) error;
            String stage = failure.tokenRequest ? "Permintaan token" : "Pencarian Patient";
            if (failure.productMismatch) return stage + " ditolak (HTTP " + failure.status
                    + "): akses produk API tidak cocok dengan token. Periksa izin aplikasi dan endpoint SATUSEHAT.";
            return stage + " gagal (HTTP " + failure.status + "). Periksa "
                    + (failure.tokenRequest ? "kredensial dan endpoint autentikasi." : "izin akses, endpoint, dan layanan SATUSEHAT.");
        }
        if (error instanceof javax.net.ssl.SSLException) return "Koneksi HTTPS gagal diverifikasi; periksa sertifikat dan waktu PC.";
        if (error instanceof SocketTimeoutException) return "Koneksi SATUSEHAT melewati batas waktu; coba cek ulang.";
        if (error instanceof UnknownHostException || error instanceof ConnectException) return "Server SATUSEHAT tidak dapat dihubungi; periksa jaringan/DNS.";
        if (error instanceof IOException && "Hasil IHS ambigu".equals(error.getMessage()))
            return "SATUSEHAT mengembalikan lebih dari satu ID IHS; perlu verifikasi identitas sebelum disimpan.";
        if (error instanceof IOException && "Identitas hasil tidak sesuai".equals(error.getMessage()))
            return "Identitas hasil SATUSEHAT tidak sesuai dengan pencarian; ID IHS tidak disimpan.";
        return "Pengecekan IHS gagal; periksa konfigurasi dan kesesuaian respons SATUSEHAT.";
    }
    public static final class Pasien {
        public final String rm, nik, ihs;
        Pasien(String rm, String nik, String ihs) {
            this.rm = rm; this.nik = nik; this.ihs = ihs;
        }
    }
    private final Properties config = new Properties();
    private final ObjectMapper mapper = new ObjectMapper();
    private String token;
    private long tokenUntil;

    public RegistrasiIhsService() throws Exception {
        try (InputStream in = new FileInputStream("setting/database.xml")) { config.loadFromXML(in); }
    }

    Connection connect() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://" + secret("HOST") + ":" + secret("PORT")
                + "/" + secret("DATABASE") + "?zeroDateTimeBehavior=convertToNull&connectTimeout=5000&socketTimeout=15000",
                secret("USER"), secret("PAS"));
    }

    private String secret(String key) throws Exception { return EnkripsiAES.decrypt(config.getProperty(key)); }

    public Map<String, Pasien> baca(List<String> rms) throws Exception {
        Map<String, Pasien> result = new LinkedHashMap<>();
        if (rms.isEmpty()) return result;
        try (Connection c = connect()) {
            for (int start = 0; start < rms.size(); start += 200) {
                List<String> part = rms.subList(start, Math.min(start + 200, rms.size()));
                String marks = String.join(",", Collections.nCopies(part.size(), "?"));
                try (PreparedStatement q = c.prepareStatement("SELECT p.no_rkm_medis,COALESCE(p.no_ktp,'') AS nik,"
                        + "COALESCE(MAX(NULLIF(TRIM(i.id_ihs),'')),'') AS ihs FROM pasien p "
                        + "LEFT JOIN satu_sehat_cek_ihs i ON i.no_rkm_medis=p.no_rkm_medis "
                        + "WHERE p.no_rkm_medis IN (" + marks + ") GROUP BY p.no_rkm_medis,p.no_ktp")) {
                    q.setQueryTimeout(15);
                    for (int j = 0; j < part.size(); j++) q.setString(j + 1, part.get(j));
                    try (ResultSet rs = q.executeQuery()) {
                        while (rs.next()) {
                            String rm = rs.getString(1);
                            result.put(rm, new Pasien(rm, rs.getString(2).trim(), rs.getString(3)));
                        }
                    }
                }
            }
        }
        return result;
    }

    public String cari(String nik) throws Exception {
        if (!nik.matches("[0-9]{16}") || nik.matches("0+")) throw new IOException("NIK tidak valid");
        ensureToken();
        try {
            return parsePatient(request(base("URLFHIRSATUSEHAT") + "/Patient?identifier="
                    + encode("https://fhir.kemkes.go.id/id/nik|" + nik), null, token), nik);
        } catch (Exception e) {
            token = null;
            throw e;
        }
    }

    private void ensureToken() throws Exception {
        if (token == null || System.currentTimeMillis() >= tokenUntil) {
            String form = "client_id=" + encode(secret("CLIENTIDSATUSEHAT"))
                    + "&client_secret=" + encode(secret("SECRETKEYSATUSEHAT"));
            JsonNode auth = request(base("URLAUTHSATUSEHAT") + "/accesstoken?grant_type=client_credentials", form, null);
            token = auth.path("access_token").asText();
            if (token.isEmpty()) throw new IOException("Token tidak tersedia");
            long seconds = Math.min(3600, Math.max(0, auth.path("expires_in").asLong(300) - 30));
            tokenUntil = System.currentTimeMillis() + seconds * 1000;
        }
    }

    JsonNode patientRequest(String suffix, String json) throws Exception {
        ensureToken();
        try { return request(base("URLFHIRSATUSEHAT") + "/Patient" + suffix, json, token, true); }
        catch (Exception e) { token = null; throw e; } // Never automatically repeat a POST.
    }

    String patientEndpoint() throws IOException { return base("URLFHIRSATUSEHAT") + "/Patient"; }

    private java.nio.file.Path manualReviewPath(String rm) throws Exception {
        byte[] digest=java.security.MessageDigest.getInstance("SHA-256")
                .digest((base("URLFHIRSATUSEHAT")+"|"+rm).getBytes(StandardCharsets.UTF_8));
        StringBuilder key=new StringBuilder();
        for(byte b:digest) key.append(String.format("%02x",b & 255));
        return java.nio.file.Paths.get("cache","ihs-manual-review",key+".pending");
    }
    public void requireManualReview(String rm) throws Exception {
        java.nio.file.Path path=manualReviewPath(rm);
        java.nio.file.Files.createDirectories(path.getParent());
        try { java.nio.file.Files.createFile(path); }
        catch(java.nio.file.FileAlreadyExistsException ignored) { }
    }
    public boolean needsManualReview(String rm) throws Exception { return java.nio.file.Files.exists(manualReviewPath(rm)); }
    public void clearManualReview(String rm) throws Exception { java.nio.file.Files.deleteIfExists(manualReviewPath(rm)); }

    String wilayahEndpoint() throws Exception {
        URI uri = new URI(base("URLFHIRSATUSEHAT"));
        return new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), "/masterdata/v2/", null, null).toString();
    }

    JsonNode wilayahRequest(String query) throws Exception {
        ensureToken();
        try { return request(wilayahEndpoint() + query, null, token); }
        catch (Exception e) { token = null; throw e; }
    }

    /** Empty only for a valid search response containing no matches. Errors never mean not found. */
    public static String parsePatient(JsonNode root, String nik) throws IOException {
        if (!"Bundle".equals(root.path("resourceType").asText())
                || !"searchset".equals(root.path("type").asText())) throw new IOException("Respons bukan hasil pencarian");
        if (root.has("entry") && !root.path("entry").isArray()) throw new IOException("Daftar hasil tidak valid");
        JsonNode entries = root.path("entry");
        if (entries.size() == 0) {
            if (root.path("total").asInt(-1) == 0) return "";
            throw new IOException("Hasil pencarian tidak lengkap");
        }
        if (root.path("total").asInt(-1) == 0) throw new IOException("Jumlah hasil tidak sesuai");
        // Registration uses the first result, preserving the API response order.
        JsonNode patient = entries.get(0).path("resource");
        if (!"Patient".equals(patient.path("resourceType").asText())) throw new IOException("Respons pasien tidak valid");
        boolean matches = false;
        for (JsonNode identifier : patient.path("identifier")) {
            if ("https://fhir.kemkes.go.id/id/nik".equals(identifier.path("system").asText())
                    && nikSesuai(nik, identifier.path("value").asText())) matches = true;
        }
        String id = patient.path("id").asText().trim();
        if (!matches || id.isEmpty() || id.length() > 100) throw new IOException("Identitas hasil tidak sesuai");
        return id;
    }
    // Patient search responses may mask the identifier (documented as ################).
    // The exact NIK search is already sent in the request; validate any visible digits.
    static boolean nikSesuai(String requested, String returned) {
        if (!requested.matches("[0-9]{16}") || returned.length() != 16) return false;
        for (int i = 0; i < 16; i++) {
            char value = returned.charAt(i);
            if (value != '#' && value != '*' && value != requested.charAt(i)) return false;
        }
        return true;
    }

    private String base(String key) throws IOException {
        String value = config.getProperty(key, "").trim().replaceAll("/+$", "");
        if (!value.startsWith("https://")) throw new IOException("URL SATUSEHAT harus HTTPS");
        return value;
    }
    private static String encode(String value) throws Exception { return URLEncoder.encode(value, "UTF-8"); }

    private JsonNode request(String url, String form, String bearer) throws Exception {
        return request(url, form, bearer, false);
    }

    private JsonNode request(String url, String form, String bearer, boolean fhir) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setConnectTimeout(5000); c.setReadTimeout(10000); c.setInstanceFollowRedirects(false);
        c.setRequestProperty("Accept", "application/fhir+json, application/json");
        if (bearer != null) c.setRequestProperty("Authorization", "Bearer " + bearer);
        try {
            if (form != null) {
                c.setRequestMethod("POST"); c.setDoOutput(true);
                c.setRequestProperty("Content-Type", fhir ? "application/fhir+json" : "application/x-www-form-urlencoded");
                try (OutputStream out = c.getOutputStream()) { out.write(form.getBytes(StandardCharsets.UTF_8)); }
            }
            int status = c.getResponseCode();
            if (status != 200 && !(fhir && form != null && status == 201)) {
                boolean productMismatch = false;
                try (InputStream error = c.getErrorStream()) {
                    if (error != null) {
                        JsonNode fault = mapper.readTree(error);
                        productMismatch = "keymanagement.service.InvalidAPICallAsNoApiProductMatchFound"
                                .equals(fault.path("fault").path("detail").path("errorcode").asText());
                    }
                } catch (Exception ignored) { /* Preserve the HTTP status even for non-JSON errors. */ }
                throw new ApiFailure(status, form != null && !fhir, productMismatch);
            }
            try (InputStream in = c.getInputStream()) { return mapper.readTree(in); }
        } finally { c.disconnect(); }
    }

    public void simpan(Pasien patient, String ihs) throws Exception {
        try (Connection c = connect()) { simpan(c, patient, ihs); }
    }

    static void simpan(Connection c, Pasien patient, String ihs) throws Exception {
        simpan(c, patient, ihs, null);
    }

    static void simpan(Connection c, Pasien patient, String ihs, String[] bayi) throws Exception {
        if (!c.getAutoCommit()) throw new SQLException("Gunakan koneksi khusus IHS");
        if (ihs == null || ihs.trim().isEmpty() || ihs.length() > 100) throw new SQLException("ID IHS tidak valid");
        // The existing table has a manual INT primary key. Serialize our writers across PCs.
            String lock = "khanza.ihs." + c.getCatalog();
            if (lock.length() > 64) throw new SQLException("Nama database terlalu panjang");
            try (PreparedStatement q = c.prepareStatement("SELECT GET_LOCK(?,5)")) {
                q.setString(1, lock);
                try (ResultSet rs = q.executeQuery()) {
                    if (!rs.next() || rs.getInt(1) != 1) throw new SQLException("Cache IHS sedang digunakan");
                }
            }
            try {
                c.setAutoCommit(false);
                // A NIK edited while the HTTP request ran must not receive the old result.
                try (PreparedStatement q = c.prepareStatement("SELECT no_ktp" + (bayi == null ? "" : ",nm_pasien,tgl_lahir,jk")
                        + " FROM pasien WHERE no_rkm_medis=? FOR UPDATE")) {
                    q.setString(1, patient.rm);
                    try (ResultSet rs = q.executeQuery()) {
                        if (!rs.next() || !patient.nik.equals(rs.getString(1) == null ? "" : rs.getString(1).trim())) throw new SQLException("NIK sudah berubah");
                        if (bayi != null && (!bayi[0].equals(rs.getString(2)) || !bayi[1].equals(rs.getString(3))
                                || !bayi[2].equals(rs.getString(4)))) throw new SQLException("Identitas bayi sudah berubah");
                    }
                }
                if (bayi != null) {
                    try (PreparedStatement q = c.prepareStatement("SELECT no FROM satu_sehat_cek_ihs WHERE id_ihs=? AND no_rkm_medis<>? LIMIT 1 FOR UPDATE")) {
                        q.setString(1, ihs); q.setString(2, patient.rm);
                        try (ResultSet rs = q.executeQuery()) {
                            if (rs.next()) throw new SQLException("IHS sudah digunakan RM lain");
                        }
                    }
                }
                try (PreparedStatement q = c.prepareStatement("SELECT no,id_ihs FROM satu_sehat_cek_ihs WHERE no_rkm_medis=? FOR UPDATE")) {
                    q.setString(1, patient.rm);
                    try (ResultSet rs = q.executeQuery()) {
                        while (rs.next()) {
                            String existing = rs.getString(2);
                            if (existing != null && !existing.trim().isEmpty()) {
                                if (!existing.trim().equals(ihs)) throw new SQLException("Cache IHS berbeda");
                                c.commit(); return;
                            }
                        }
                    }
                }
                int updated;
                try (PreparedStatement q = c.prepareStatement("UPDATE satu_sehat_cek_ihs SET id_ihs=? WHERE no_rkm_medis=?")) {
                    q.setString(1, ihs); q.setString(2, patient.rm); updated = q.executeUpdate();
                }
                if (updated == 0) {
                    long next;
                    try (Statement q = c.createStatement(); ResultSet rs = q.executeQuery("SELECT COALESCE(MAX(no),0)+1 FROM satu_sehat_cek_ihs")) {
                        rs.next(); next = rs.getLong(1);
                    }
                    try (PreparedStatement q = c.prepareStatement("INSERT INTO satu_sehat_cek_ihs(no,no_rkm_medis,id_ihs) VALUES(?,?,?)")) {
                        q.setLong(1, next); q.setString(2, patient.rm); q.setString(3, ihs); q.executeUpdate();
                    }
                }
                c.commit();
            } catch (Exception e) { c.rollback(); throw e;
            } finally {
                try (PreparedStatement q = c.prepareStatement("SELECT RELEASE_LOCK(?)")) {
                    q.setString(1, lock); q.execute();
                } finally {
                    c.setAutoCommit(true);
                }
            }
    }
}
