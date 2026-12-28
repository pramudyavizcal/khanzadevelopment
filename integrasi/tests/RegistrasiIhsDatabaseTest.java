package bridging;

import AESsecurity.EnkripsiAES;
import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;

/** Session-local temporary tables shadow real names; never writes real patient/cache rows. */
public class RegistrasiIhsDatabaseTest {
    private static void check(boolean value, String message) { if (!value) throw new AssertionError(message); }
    public static void main(String[] args) throws Exception {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("setting/database.xml")) { p.loadFromXML(in); }
        String host = EnkripsiAES.decrypt(p.getProperty("HOST"));
        check("localhost".equals(host) || "127.0.0.1".equals(host), "Loopback database only");
        Class.forName("com.mysql.jdbc.Driver");
        try (Connection c = DriverManager.getConnection("jdbc:mysql://" + host + ":"
                + EnkripsiAES.decrypt(p.getProperty("PORT")) + "/" + EnkripsiAES.decrypt(p.getProperty("DATABASE"))
                + "?connectTimeout=5000&socketTimeout=10000", EnkripsiAES.decrypt(p.getProperty("USER")),
                EnkripsiAES.decrypt(p.getProperty("PAS"))); Statement sql = c.createStatement()) {
            sql.execute("CREATE TEMPORARY TABLE pasien(no_rkm_medis VARCHAR(15) PRIMARY KEY,no_ktp VARCHAR(20),nm_pasien VARCHAR(50),tgl_lahir DATE,jk CHAR(1)) ENGINE=InnoDB");
            sql.execute("CREATE TEMPORARY TABLE satu_sehat_cek_ihs(no INT NOT NULL PRIMARY KEY,no_rkm_medis VARCHAR(15),id_ihs VARCHAR(100)) ENGINE=InnoDB");
            sql.executeUpdate("INSERT INTO pasien(no_rkm_medis,no_ktp) VALUES('TEST-A','1234567890123456'),('TEST-B','2345678901234567')");
            RegistrasiIhsService.Pasien a = new RegistrasiIhsService.Pasien("TEST-A", "1234567890123456", "");
            RegistrasiIhsService.Pasien b = new RegistrasiIhsService.Pasien("TEST-B", "2345678901234567", "");
            RegistrasiIhsService.simpan(c, a, "IHS-A");
            RegistrasiIhsService.simpan(c, a, "IHS-A");
            try (ResultSet rs = sql.executeQuery("SELECT COUNT(*),MIN(no),MAX(id_ihs) FROM satu_sehat_cek_ihs")) {
                rs.next(); check(rs.getInt(1) == 1 && rs.getInt(2) == 1 && "IHS-A".equals(rs.getString(3)), "Idempotent insert with manual PK");
            }
            sql.executeUpdate("INSERT INTO satu_sehat_cek_ihs VALUES(8,'TEST-B',NULL)");
            RegistrasiIhsService.simpan(c, b, "IHS-B");
            try (ResultSet rs = sql.executeQuery("SELECT id_ihs FROM satu_sehat_cek_ihs WHERE no=8")) {
                rs.next(); check("IHS-B".equals(rs.getString(1)), "Fill existing empty cache");
            }
            try { RegistrasiIhsService.simpan(c, a, "DIFFERENT"); throw new AssertionError("Must reject conflicting IHS"); }
            catch (SQLException expected) { }
            sql.executeUpdate("UPDATE pasien SET no_ktp='9999999999999999' WHERE no_rkm_medis='TEST-A'");
            try { RegistrasiIhsService.simpan(c, a, "IHS-A"); throw new AssertionError("Must reject changed NIK"); }
            catch (SQLException expected) { }
            check(c.getAutoCommit(), "Restore connection transaction state");
            try (ResultSet rs = sql.executeQuery("SELECT IS_FREE_LOCK(CONCAT('khanza.ihs.',DATABASE()))")) {
                rs.next(); check(rs.getInt(1) == 1, "Release lock after failure");
            }
            try (ResultSet rs = sql.executeQuery("SELECT id_ihs FROM satu_sehat_cek_ihs WHERE no_rkm_medis='TEST-A'")) {
                rs.next(); check("IHS-A".equals(rs.getString(1)), "Rollback preserves original IHS");
            }
            sql.executeUpdate("INSERT INTO pasien VALUES('BABY-1',NULL,'BAYI UJI 1','2026-01-01','L'),('BABY-2','-','BAYI UJI 2','2026-01-01','L')");
            RegistrasiIhsService.Pasien baby1=new RegistrasiIhsService.Pasien("BABY-1","","");
            RegistrasiIhsService.Pasien baby2=new RegistrasiIhsService.Pasien("BABY-2","-","");
            String[] identity1={"BAYI UJI 1","2026-01-01","L"},identity2={"BAYI UJI 2","2026-01-01","L"};
            RegistrasiIhsService.simpan(c,baby1,"BABY-IHS-1",identity1);
            try { RegistrasiIhsService.simpan(c,baby2,"BABY-IHS-1",identity2); throw new AssertionError("Sibling IHS must not be reused"); }
            catch(SQLException expected) { }
            sql.executeUpdate("UPDATE pasien SET nm_pasien='CHANGED' WHERE no_rkm_medis='BABY-2'");
            try { RegistrasiIhsService.simpan(c,baby2,"BABY-IHS-2",identity2); throw new AssertionError("Changed newborn identity must be rejected"); }
            catch(SQLException expected) { }
            try(ResultSet rs=sql.executeQuery("SELECT COUNT(*) FROM satu_sehat_cek_ihs WHERE no_rkm_medis='BABY-2'")) {
                rs.next(); check(rs.getInt(1)==0,"Failed newborn save must not insert a cache row");
            }
        }
        System.out.println("PASS: temporary-table IHS insert, repeat, empty cache update, conflict, changed NIK, rollback and lock release.");
    }
}
