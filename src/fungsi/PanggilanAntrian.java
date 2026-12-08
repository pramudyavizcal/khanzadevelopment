package fungsi;

import AESsecurity.EnkripsiAES;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Savepoint;
import java.util.Properties;
import java.util.ArrayList;
import java.util.List;

/** One row per call, with the queue ticket status updated in the same transaction. */
public final class PanggilanAntrian {
    private PanggilanAntrian() { }

    public static final class Hasil {
        public final long id;
        public final String nomor;
        public final int loket;

        private Hasil(long id, String nomor, int loket) {
            this.id = id;
            this.nomor = nomor;
            this.loket = loket;
        }
    }

    private static Connection bukaKoneksi() throws Exception {
        // The full application classpath does not reliably auto-register JDBC drivers.
        Class.forName("com.mysql.jdbc.Driver");
        Properties config = new Properties();
        try (FileInputStream input = new FileInputStream("setting/database.xml")) {
            config.loadFromXML(input);
        }
        String url = "jdbc:mysql://" + EnkripsiAES.decrypt(config.getProperty("HOST"))
                + ":" + EnkripsiAES.decrypt(config.getProperty("PORT")) + "/"
                + EnkripsiAES.decrypt(config.getProperty("DATABASE"))
                + "?zeroDateTimeBehavior=convertToNull&connectTimeout=5000&socketTimeout=10000";
        // A worker owns its connection; never close or transact on Khanza's shared connection.
        return DriverManager.getConnection(url,
                EnkripsiAES.decrypt(config.getProperty("USER")),
                EnkripsiAES.decrypt(config.getProperty("PAS")));
    }

    public static Hasil kirim(String nomor, int loket, boolean ulang) throws Exception {
        try (Connection connection = bukaKoneksi()) {
            return kirim(connection, nomor, loket, ulang);
        }
    }

    public static List<String> daftarNomor() throws Exception {
        try (Connection connection = bukaKoneksi()) {
            return daftarNomor(connection);
        }
    }

    public static List<String> daftarNomor(Connection connection) throws SQLException {
        List<String> result = new ArrayList<>();
        try (PreparedStatement query = connection.prepareStatement(
                "SELECT nomor FROM antripendaftaran_nomor WHERE status='0' AND jam>=CURDATE() "
                + "AND jam<CURDATE()+INTERVAL 1 DAY GROUP BY nomor ORDER BY MIN(jam),nomor")) {
            query.setQueryTimeout(10);
            try (ResultSet rows = query.executeQuery()) {
                while (rows.next()) result.add(rows.getString(1));
            }
        }
        return result;
    }

    /** Caller owns this connection. Also usable with a temporary table in integration tests. */
    public static Hasil kirim(Connection connection, String nomor, int loket, boolean ulang)
            throws SQLException {
        boolean autoCommit = connection.getAutoCommit();
        boolean rollbackFailed = false;
        Savepoint savepoint = null;
        if (autoCommit) connection.setAutoCommit(false);
        else savepoint = connection.setSavepoint();
        try {
            Hasil hasil = kirimDalamTransaksi(connection, nomor, loket, ulang);
            if (autoCommit) connection.commit();
            return hasil;
        } catch (SQLException | RuntimeException failure) {
            try {
                if (autoCommit) connection.rollback();
                else connection.rollback(savepoint);
            } catch (SQLException rollbackFailure) {
                rollbackFailed = true;
                failure.addSuppressed(rollbackFailure);
            }
            throw failure;
        } finally {
            // setAutoCommit(true) can commit pending work; never do that after a failed rollback.
            if (!rollbackFailed) {
                if (autoCommit) connection.setAutoCommit(true);
                else connection.releaseSavepoint(savepoint);
            }
        }
    }

    private static Hasil kirimDalamTransaksi(Connection connection, String nomor, int loket, boolean ulang)
            throws SQLException {
        if (loket < 1 || loket > 4) {
            throw new IllegalArgumentException("Pilih Loket 1, 2, 3, atau 4.");
        }
        if (ulang) {
            try (PreparedStatement query = connection.prepareStatement(
                    "SELECT nomor FROM antrian_panggil WHERE loket=? "
                    + "AND waktu>=CURDATE() AND waktu<CURDATE()+INTERVAL 1 DAY "
                    + "ORDER BY id DESC LIMIT 1")) {
                query.setInt(1, loket);
                query.setQueryTimeout(10);
                try (ResultSet row = query.executeQuery()) {
                    if (!row.next()) {
                        throw new IllegalArgumentException("Belum ada panggilan hari ini untuk Loket " + loket + ".");
                    }
                    nomor = row.getString(1);
                }
            }
        }
        nomor = validasiNomor(nomor);
        try (PreparedStatement query = connection.prepareStatement(
                "SELECT nomor FROM antripendaftaran_nomor WHERE nomor=? "
                + " AND jam>=CURDATE() AND jam<CURDATE()+INTERVAL 1 DAY LIMIT 1 FOR UPDATE")) {
            query.setString(1, nomor);
            query.setQueryTimeout(10);
            try (ResultSet rows = query.executeQuery()) {
                if (!rows.next()) throw new IllegalArgumentException("Nomor tidak tersedia pada antrian pendaftaran hari ini. Muat ulang daftar nomor.");
            }
        }
        try (PreparedStatement insert = connection.prepareStatement(
                "INSERT INTO antrian_panggil (nomor,loket,waktu,recall) VALUES (?,?,NOW(),?)",
                Statement.RETURN_GENERATED_KEYS)) {
            insert.setString(1, nomor);
            insert.setInt(2, loket);
            insert.setInt(3, ulang ? 1 : 0);
            insert.setQueryTimeout(10);
            if (insert.executeUpdate() != 1) throw new SQLException("Panggilan tidak tersimpan.");
            try (ResultSet keys = insert.getGeneratedKeys()) {
                Hasil hasil = new Hasil(keys.next() ? keys.getLong(1) : 0, nomor, loket);
                try (PreparedStatement update = connection.prepareStatement(
                        "UPDATE antripendaftaran_nomor SET status='1' WHERE nomor=? "
                        + "AND jam>=CURDATE() AND jam<CURDATE()+INTERVAL 1 DAY")) {
                    update.setString(1, nomor);
                    update.setQueryTimeout(10);
                    update.executeUpdate();
                }
                return hasil;
            }
        }
    }

    public static String validasiNomor(String nomor) {
        String value = nomor == null ? "" : nomor.trim();
        if (!value.matches("[0-9]{1,3}") || Integer.parseInt(value) < 1) {
            throw new IllegalArgumentException("Pilih nomor antrian dari daftar. Suara bawaan mendukung nomor 001 sampai 999.");
        }
        return value;
    }
}
