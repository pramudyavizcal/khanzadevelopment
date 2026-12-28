package fungsi;

import bridging.RegistrasiIhsService;
import java.awt.event.HierarchyEvent;
import java.util.*;
import javax.swing.*;

/** All UI state belongs to the EDT. One worker performs database/HTTP work sequentially. */
public final class RegistrasiIhsController {
    public enum Status { MEMERIKSA, ADA, TIDAK_ADA, NIK_INVALID, GAGAL }
    public static final class Hasil {
        public final Status status;
        public final String pesan;
        final String rm, nik;
        final long until;
        Hasil(String rm, String nik, Status status, String pesan, long ttl) {
            this.rm = rm; this.nik = nik; this.status = status; this.pesan = pesan;
            until = System.currentTimeMillis() + ttl;
        }
    }
    private final JTable table;
    private final Map<String, Hasil> hasil = new HashMap<>();
    private final Set<String> force = new HashSet<>();
    private final Set<String> manualReview = new HashSet<>();
    private SwingWorker<Void, Hasil> worker;
    private RegistrasiIhsService service;
    private List<String> latest = Collections.emptyList();
    private volatile long generation;
    private boolean pending;
    private final javax.swing.Timer statusTimer;
    public RegistrasiIhsController(JTable table, JPopupMenu popup) {
        this.table = table;
        statusTimer = new javax.swing.Timer(30000, e -> {
            // Do not restart an in-flight batch or reload registration rows/selection.
            if (table.isShowing() && worker == null) refresh();
        });
        statusTimer.setCoalesce(true);
        JMenuItem bayi = new JMenuItem("Buat IHS Bayi melalui NIK Ibu");
        bayi.setBackground(new java.awt.Color(255, 255, 254));
        bayi.setForeground(new java.awt.Color(50, 50, 50));
        bayi.setFont(new java.awt.Font("Tahoma", java.awt.Font.PLAIN, 11));
        bayi.setIcon(new ImageIcon(getClass().getResource("/picture/category.png")));
        bayi.setHorizontalAlignment(SwingConstants.LEFT);
        bayi.setHorizontalTextPosition(SwingConstants.RIGHT);
        bayi.setPreferredSize(new java.awt.Dimension(320, 26));
        bayi.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(table, "Pilih baris pasien bayi terlebih dahulu."); return; }
            final String selectedRm = rm(table.convertRowIndexToModel(row));
            BayiIhsDialog.open(table, selectedRm, () -> {
                hasil.remove(selectedRm); force.add(selectedRm); refresh();
            });
        });
        popup.add(bayi);
        JMenuItem nik = new JMenuItem("Buat IHS dengan NIK");
        nik.setBackground(bayi.getBackground()); nik.setForeground(bayi.getForeground());
        nik.setFont(bayi.getFont()); nik.setIcon(bayi.getIcon());
        nik.setHorizontalAlignment(bayi.getHorizontalAlignment());
        nik.setHorizontalTextPosition(bayi.getHorizontalTextPosition()); nik.setPreferredSize(bayi.getPreferredSize());
        nik.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(table, "Pilih baris pasien terlebih dahulu."); return; }
            final String selectedRm = rm(table.convertRowIndexToModel(row));
            manualReview.add(selectedRm); refresh();
            NikIhsDialog.open(table, selectedRm, () -> {
                manualReview.remove(selectedRm); hasil.remove(selectedRm); force.add(selectedRm); refresh();
            });
        });
        popup.add(nik);
        table.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && !table.isShowing()) {
                statusTimer.stop();
                generation++; pending = false;
            } else if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && table.isShowing()) {
                statusTimer.start();
                refresh();
            }
        });
        if (table.isShowing()) statusTimer.start();
    }
    private String rm(int row) { return String.valueOf(table.getModel().getValueAt(row, 7)).trim(); }
    public Hasil get(String rm) { return hasil.get(rm); }

    public void refresh() {
        Set<String> rms = new LinkedHashSet<>();
        for (int row = 0; row < table.getModel().getRowCount(); row++) rms.add(rm(row));
        latest = new ArrayList<>(rms);
        hasil.keySet().retainAll(rms);
        generation++; pending = true;
        if (worker == null) start();
    }

    private void start() {
        pending = false;
        if (latest.isEmpty()) return;
        final long run = generation;
        final List<String> rms = new ArrayList<>(latest);
        final Map<String, Hasil> old = new HashMap<>(hasil);
        final Set<String> retry = new HashSet<>(force);
        final Set<String> reviewing = new HashSet<>(manualReview);
        force.clear();
        for (String rm : rms) {
            if (!hasil.containsKey(rm)) hasil.put(rm, new Hasil(rm, "", Status.MEMERIKSA, "Sedang memeriksa IHS", 0));
        }
        table.repaint();
        worker = new SwingWorker<Void, Hasil>() {
            @Override protected Void doInBackground() {
                try {
                    if (service == null) service = new RegistrasiIhsService();
                    for (String rm : retry) if (!reviewing.contains(rm)) service.clearManualReview(rm);
                    Map<String, RegistrasiIhsService.Pasien> patients = service.baca(rms);
                    Map<String, String> foundByNik = new HashMap<>();
                    boolean apiFailed = false;
                    for (String rm : rms) {
                        if (generation != run) break;
                        if (reviewing.contains(rm) || service.needsManualReview(rm)) {
                            publish(result(rm, "", Status.GAGAL, "IHS perlu ditinjau melalui Bridging > Buat IHS dengan NIK. Periksa hasil dan simpan IHS yang telah diverifikasi ke RM.", 0));
                            continue;
                        }
                        RegistrasiIhsService.Pasien p = patients.get(rm);
                        if (p == null) {
                            publish(result(rm, "", Status.GAGAL, "Data pasien tidak tersedia", 60000)); continue;
                        }
                        if (!p.ihs.isEmpty()) {
                            publish(result(rm, p.nik, Status.ADA, "ID IHS sudah tersimpan", 0)); continue;
                        }
                        if (!p.nik.matches("[0-9]{16}") || p.nik.matches("0+")) {
                            publish(result(rm, p.nik, Status.NIK_INVALID, "Pasien Bayi Silakan Daftarkan Menggunakan NIK Ibu pada menu Bridging", 0)); continue;
                        }
                        Hasil cached = old.get(rm);
                        if (!retry.contains(rm) && cached != null && cached.nik.equals(p.nik)
                                && cached.until > System.currentTimeMillis()) { publish(cached); continue; }
                        if (apiFailed) {
                            publish(result(rm, p.nik, Status.GAGAL, "Pengecekan ditunda karena gangguan SATUSEHAT; coba cek ulang", 60000)); continue;
                        }
                        String id;
                        try {
                            id = foundByNik.get(p.nik);
                            if (id == null) { id = service.cari(p.nik); foundByNik.put(p.nik, id); }
                        } catch (Exception e) {
                            // Do not log NIK, access tokens, credentials or API response bodies.
                            apiFailed = true;
                            String reason = RegistrasiIhsService.alasanGagal(e);
                            System.out.println("Pengecekan IHS: " + reason);
                            publish(result(rm, p.nik, Status.GAGAL, reason, 60000)); continue;
                        }
                        if (generation != run) break; // A manual review may have started while HTTP was running.
                        if (id.isEmpty()) {
                            publish(result(rm, p.nik, Status.TIDAK_ADA, "IHS tidak ditemukan di SATUSEHAT berdasarkan NIK", 15 * 60000));
                        } else {
                            try {
                                service.simpan(p, id);
                                publish(result(rm, p.nik, Status.ADA, "ID IHS berhasil disimpan", 0));
                            } catch (Exception e) {
                                publish(result(rm, p.nik, Status.GAGAL, "IHS ditemukan, tetapi gagal disimpan; cek ulang", 60000));
                            }
                        }
                    }
                } catch (Exception e) {
                    for (String rm : rms) publish(result(rm, "", Status.GAGAL, "Gagal membaca cache IHS; periksa tabel/koneksi database", 60000));
                }
                return null;
            }
            @Override protected void process(List<Hasil> updates) {
                if (generation != run) return;
                for (Hasil update : updates) hasil.put(update.rm, update);
                table.repaint();
            }
            @Override protected void done() {
                worker = null;
                if (pending) start();
            }
        };
        worker.execute();
    }
    private static Hasil result(String rm, String nik, Status status, String pesan, long ttl) {
        return new Hasil(rm, nik, status, pesan, ttl);
    }
}
