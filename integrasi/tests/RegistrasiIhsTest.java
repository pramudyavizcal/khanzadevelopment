import bridging.RegistrasiIhsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.RegistrasiIhsController;
import fungsi.WarnaTableReg;
import java.awt.Color;
import java.lang.reflect.*;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Offline fixtures only: no real patient data, database writes or HTTP calls. */
public class RegistrasiIhsTest {
    private static final String NIK = "1234567890123456";
    private static final ObjectMapper JSON = new ObjectMapper();
    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }
    private static String patient(String id, String nik) {
        return "{\"resource\":{\"resourceType\":\"Patient\",\"id\":\"" + id
                + "\",\"identifier\":[{\"system\":\"https://fhir.kemkes.go.id/id/nik\",\"value\":\"" + nik + "\"}]}}";
    }
    private static String bundle(int total, String entries) {
        return "{\"resourceType\":\"Bundle\",\"type\":\"searchset\",\"total\":" + total + ",\"entry\":[" + entries + "]}";
    }
    private static void rejected(String json) throws Exception {
        try { RegistrasiIhsService.parsePatient(JSON.readTree(json), NIK); }
        catch (java.io.IOException expected) { return; }
        throw new AssertionError("Malformed/ambiguous response must be an error, not missing IHS");
    }
    public static void main(String[] args) throws Exception {
        check(RegistrasiIhsService.alasanGagal(new RegistrasiIhsService.ApiFailure(401, false, true)).contains("akses produk API"), "Product mismatch diagnosis");
        check(RegistrasiIhsService.alasanGagal(new RegistrasiIhsService.ApiFailure(401, true, false)).contains("Permintaan token"), "Token error stage");
        check(!RegistrasiIhsService.alasanGagal(new java.io.IOException("SECRET_SENTINEL")).contains("SECRET_SENTINEL"), "Never expose arbitrary error text");
        check(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(0, "")), NIK).isEmpty(), "Empty valid search");
        check("IHS-TEST".equals(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(1, patient("IHS-TEST", NIK))), NIK)), "Matching patient");
        check("IHS-TEST".equals(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(1, patient("IHS-TEST", "################"))), NIK)), "SATUSEHAT masked NIK");
        check("IHS-TEST".equals(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(1, patient("IHS-TEST", "1234********3456"))), NIK)), "Matching visible NIK digits");
        rejected(bundle(1, patient("IHS-TEST", "9999********3456")));
        rejected(bundle(1, patient("IHS-TEST", "")));
        check("A".equals(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(2, patient("A", "################") + "," + patient("B", "################"))), NIK)), "First masked result wins");
        rejected("{\"resourceType\":\"OperationOutcome\"}");
        rejected("{}");
        rejected(bundle(1, ""));
        rejected(bundle(0, patient("IHS-TEST", NIK)));
        rejected("{\"resourceType\":\"Bundle\",\"type\":\"searchset\",\"total\":0,\"entry\":{}}");
        rejected(bundle(1, patient("", NIK)));
        rejected(bundle(1, patient("IHS-TEST", "9999999999999999")));
        check("B".equals(RegistrasiIhsService.parsePatient(JSON.readTree(bundle(2, patient("B", NIK) + "," + patient("A", NIK))), NIK)), "Preserve API order, not sorted ID");
        rejected(bundle(2, patient("", NIK) + "," + patient("B", NIK)));
        rejected(bundle(2, patient("A", "9999999999999999") + "," + patient("B", NIK)));
        SwingUtilities.invokeAndWait(() -> {
            try { renderTests(); timerTests(); } catch (Exception e) { throw new RuntimeException(e); }
        });
        System.out.println("PASS: IHS response validation, RM-only colors, SEP preservation, reordered columns, tooltip reset.");
    }
    private static void timerTests() throws Exception {
        final boolean[] showing = {false};
        JTable table = new JTable(new DefaultTableModel(1, 25)) {
            @Override public boolean isShowing() { return showing[0]; }
        };
        table.setValueAt("RM-TEST", 0, 7);
        table.setRowSelectionInterval(0, 0);
        RegistrasiIhsController controller = new RegistrasiIhsController(table, new JPopupMenu());
        Field timerField = RegistrasiIhsController.class.getDeclaredField("statusTimer"); timerField.setAccessible(true);
        Timer timer = (Timer) timerField.get(controller);
        check(timer.getDelay() == 30000 && !timer.isRunning(), "Hidden table does not poll");
        Field workerField = RegistrasiIhsController.class.getDeclaredField("worker"); workerField.setAccessible(true);
        // Simulate an active worker without executing any network/database operation.
        workerField.set(controller, new SwingWorker<Void, Object>() {
            @Override protected Void doInBackground() { return null; }
        });
        Field generation = RegistrasiIhsController.class.getDeclaredField("generation"); generation.setAccessible(true);
        try {
            showing[0] = true;
            for (java.awt.event.HierarchyListener listener : table.getHierarchyListeners()) listener.hierarchyChanged(
                    new java.awt.event.HierarchyEvent(table, java.awt.event.HierarchyEvent.HIERARCHY_CHANGED, table, null, java.awt.event.HierarchyEvent.SHOWING_CHANGED));
            check(timer.isRunning(), "Visible table polls");
            long before = generation.getLong(controller);
            for (java.awt.event.ActionListener listener : timer.getActionListeners()) listener.actionPerformed(
                    new java.awt.event.ActionEvent(timer, 0, "tick"));
            check(before == generation.getLong(controller), "Polling must not cancel active batch");
            check(table.getSelectedRow() == 0 && table.getRowCount() == 1, "Polling preserves selection and rows");
            showing[0] = false;
            for (java.awt.event.HierarchyListener listener : table.getHierarchyListeners()) listener.hierarchyChanged(
                    new java.awt.event.HierarchyEvent(table, java.awt.event.HierarchyEvent.HIERARCHY_CHANGED, table, null, java.awt.event.HierarchyEvent.SHOWING_CHANGED));
            check(!timer.isRunning(), "Hide stops polling");
        } finally { timer.stop(); }
    }
    @SuppressWarnings("unchecked")
    private static void renderTests() throws Exception {
        DefaultTableModel model = new DefaultTableModel(1, 25);
        model.setValueAt("RM-TEST", 0, 7); model.setValueAt("SEP-TEST", 0, 24);
        JTable table = new JTable(model);
        RegistrasiIhsController controller = new RegistrasiIhsController(table, new JPopupMenu());
        // Populate EDT state without starting the worker or loading database configuration.
        Field field = RegistrasiIhsController.class.getDeclaredField("hasil"); field.setAccessible(true);
        Map<String, Object> results = (Map<String, Object>) field.get(controller);
        Constructor<?> constructor = RegistrasiIhsController.Hasil.class.getDeclaredConstructors()[0];
        constructor.setAccessible(true);
        WarnaTableReg renderer = new WarnaTableReg(controller);
        for (RegistrasiIhsController.Status status : new RegistrasiIhsController.Status[]{
                RegistrasiIhsController.Status.TIDAK_ADA, RegistrasiIhsController.Status.NIK_INVALID,
                RegistrasiIhsController.Status.GAGAL, RegistrasiIhsController.Status.ADA}) {
            results.put("RM-TEST", constructor.newInstance("RM-TEST", NIK, status, "Keterangan IHS", 0L));
            JLabel cell = (JLabel) renderer.getTableCellRendererComponent(table, "RM-TEST", true, false, 0, 7);
            Color expected = status == RegistrasiIhsController.Status.GAGAL ? new Color(255, 230, 160)
                    : status == RegistrasiIhsController.Status.ADA ? new Color(180, 240, 180) : new Color(221, 190, 245);
            check(expected.equals(cell.getBackground()), "RM color: " + status);
            check("Keterangan IHS".equals(cell.getToolTipText()), "IHS tooltip");
            cell = (JLabel) renderer.getTableCellRendererComponent(table, "other", false, false, 0, 8);
            check(new Color(180, 240, 180).equals(cell.getBackground()), "Preserve SEP on other columns");
            check(cell.getToolTipText() == null, "Reset recycled tooltip");
        }
        table.moveColumn(7, 3);
        JLabel moved = (JLabel) renderer.getTableCellRendererComponent(table, "RM-TEST", false, false, 0, 3);
        check("Keterangan IHS".equals(moved.getToolTipText()), "Use model index after column reorder");
    }
}
