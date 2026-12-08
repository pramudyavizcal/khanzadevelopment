import fungsi.PanggilanAntrian;

/** Read-only smoke test. Run with the full application classpath to test driver loading. */
public class PanggilanAntrianLoadTest {
    public static void main(String[] args) throws Exception {
        System.out.println("PASS: loaded " + PanggilanAntrian.daftarNomor().size()
                + " queue numbers using the production connection. No data changed.");
    }
}
