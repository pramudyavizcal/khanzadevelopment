import AESsecurity.EnkripsiAES;
import fungsi.PanggilanAntrian;
import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;

public class PanggilanAntrianTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        Properties config = new Properties();
        try (FileInputStream input = new FileInputStream("setting/database.xml")) { config.loadFromXML(input); }
        String host = EnkripsiAES.decrypt(config.getProperty("HOST"));
        check("localhost".equals(host) || "127.0.0.1".equals(host), "Tests require loopback database");
        String url = "jdbc:mysql://" + host + ":" + EnkripsiAES.decrypt(config.getProperty("PORT")) + "/"
                + EnkripsiAES.decrypt(config.getProperty("DATABASE")) + "?connectTimeout=5000&socketTimeout=10000";
        try (Connection connection = DriverManager.getConnection(url,
                EnkripsiAES.decrypt(config.getProperty("USER")), EnkripsiAES.decrypt(config.getProperty("PAS")));
             Statement sql = connection.createStatement()) {
            // Session-local shadow of the real table. It vanishes when this connection closes.
            sql.execute("CREATE TEMPORARY TABLE antrian_panggil (id INT PRIMARY KEY AUTO_INCREMENT,nomor VARCHAR(10),loket INT,waktu DATETIME,recall TINYINT DEFAULT 0) ENGINE=InnoDB");
            sql.execute("CREATE TEMPORARY TABLE antripendaftaran_nomor (nomor VARCHAR(10),status VARCHAR(2),jam DATETIME,keterangan VARCHAR(100),PRIMARY KEY(nomor,jam)) ENGINE=InnoDB");
            sql.executeUpdate("INSERT INTO antripendaftaran_nomor VALUES ('001','0',NOW(),NULL),('22','0',NOW(),NULL),('333','0',NOW(),NULL),('444','0',CURDATE()-INTERVAL 1 DAY,NULL),('001','0',CURDATE()-INTERVAL 1 DAY,NULL)");
            check(PanggilanAntrian.daftarNomor(connection).size() == 3, "List only today's tickets");
            check(PanggilanAntrian.daftarNomor(connection).contains("001"), "Preserve leading zeros");
            PanggilanAntrian.Hasil first = PanggilanAntrian.kirim(connection, "001", 1, false);
            check(PanggilanAntrian.daftarNomor(connection).get(0).equals("22"), "Advance to next waiting ticket after call");
            PanggilanAntrian.kirim(connection, "22", 2, false);
            PanggilanAntrian.kirim(connection, "333", 3, false);
            PanggilanAntrian.Hasil repeated = PanggilanAntrian.kirim(connection, "999", 1, true);
            check("001".equals(repeated.nomor), "Recall must use selected counter, not typed number");
            check(repeated.id > first.id, "Recall must be a new event");
            check(PanggilanAntrian.daftarNomor(connection).isEmpty(), "Called tickets must not reappear after refresh or recall");
            try (ResultSet rows = sql.executeQuery("SELECT COUNT(*),SUM(recall) FROM antrian_panggil")) {
                rows.next(); check(rows.getInt(1) == 4 && rows.getInt(2) == 1, "Insert and recall flags");
            }
            for (String invalid : new String[]{"", "0", "1000", "1 OR 1=1", "A001", "999", "444"}) {
                try { PanggilanAntrian.kirim(connection, invalid, 1, false); throw new AssertionError("Accepted invalid number"); }
                catch (IllegalArgumentException expected) { }
            }
            PanggilanAntrian.Hasil fourth = PanggilanAntrian.kirim(connection, "001", 4, false);
            PanggilanAntrian.Hasil fourthRecall = PanggilanAntrian.kirim(connection, "", 4, true);
            check(fourth.loket == 4 && fourthRecall.loket == 4 && "001".equals(fourthRecall.nomor)
                    && fourthRecall.id > fourth.id, "Counter 4 call and recall");
            try { PanggilanAntrian.kirim(connection, "001", 5, false); throw new AssertionError("Accepted invalid counter"); }
            catch (IllegalArgumentException expected) { }
            sql.executeUpdate("UPDATE antrian_panggil SET waktu=CURDATE()-INTERVAL 1 DAY WHERE loket=3");
            try { PanggilanAntrian.kirim(connection, "", 3, true); throw new AssertionError("Recalled yesterday's ticket"); }
            catch (IllegalArgumentException expected) { }
            sql.executeUpdate("DELETE FROM antrian_panggil WHERE loket=2");
            try { PanggilanAntrian.kirim(connection, "", 2, true); throw new AssertionError("Recalled absent ticket"); }
            catch (IllegalArgumentException expected) { }
            try (ResultSet rows = sql.executeQuery("SELECT COUNT(*) FROM antripendaftaran_nomor WHERE status='0'")) {
                rows.next(); check(rows.getInt(1) == 2, "Yesterday's tickets, including the same number, must stay unchanged");
            }
            try (ResultSet rows = sql.executeQuery("SELECT COUNT(*) FROM antripendaftaran_nomor WHERE status='1' AND jam>=CURDATE()")) {
                rows.next(); check(rows.getInt(1) == 3, "All three called tickets must have status 1, including recalled ticket");
            }
            sql.executeUpdate("INSERT INTO antripendaftaran_nomor VALUES ('777','0',NOW(),NULL)");
            Connection failingUpdate = (Connection) java.lang.reflect.Proxy.newProxyInstance(
                    Connection.class.getClassLoader(), new Class<?>[]{Connection.class}, (proxy, method, arguments) -> {
                        if (method.getName().equals("prepareStatement") && arguments[0].toString().startsWith("UPDATE antripendaftaran_nomor")) {
                            throw new SQLException("Simulated status update failure");
                        }
                        try { return method.invoke(connection, arguments); }
                        catch (java.lang.reflect.InvocationTargetException failure) { throw failure.getCause(); }
                    });
            try { PanggilanAntrian.kirim(failingUpdate, "777", 1, false); throw new AssertionError("Expected update failure"); }
            catch (SQLException expected) { check(expected.getMessage().contains("Simulated"), "Expected simulated failure"); }
            check(connection.getAutoCommit(), "Connection mode must be restored");
            try (ResultSet rows = sql.executeQuery("SELECT COUNT(*) FROM antrian_panggil WHERE nomor='777'")) {
                rows.next(); check(rows.getInt(1) == 0, "Failed status update must roll back the call insert");
            }
            try (ResultSet rows = sql.executeQuery("SELECT status FROM antripendaftaran_nomor WHERE nomor='777'")) {
                rows.next(); check("0".equals(rows.getString(1)), "Failed call must not update status");
            }
            connection.setAutoCommit(false);
            PanggilanAntrian.kirim(connection, "777", 1, false);
            check(!connection.getAutoCommit(), "Caller transaction must remain open");
            connection.rollback();
            connection.setAutoCommit(true);
            try (ResultSet rows = sql.executeQuery("SELECT COUNT(*) FROM antrian_panggil WHERE nomor='777'")) {
                rows.next(); check(rows.getInt(1) == 0, "Service must not commit the caller transaction");
            }
            System.out.println("PASS: status 1 after call/recall, other dates unchanged, atomic rollback on failure, caller transaction preserved, and existing queue tests. Only temporary tables were changed.");
        }
    }
}
