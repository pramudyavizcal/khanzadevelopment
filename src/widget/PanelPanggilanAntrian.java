package widget;

import fungsi.PanggilanAntrian;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.HierarchyEvent;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.function.BooleanSupplier;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.Timer;

/** Side panel: selectable database tickets, with all network work outside the EDT. */
public final class PanelPanggilanAntrian extends javax.swing.JPanel {
    private final JTextField nomor = new JTextField();
    private final JComboBox<String> loket = new JComboBox<>(new String[]{"Loket 1", "Loket 2", "Loket 3", "Loket 4"});
    private final Button panggil = new Button();
    private final Button ulang = new Button();
    private final Button muat = new Button();
    private final JLabel dipanggil = new JLabel("Dipanggil: -");
    private final JLabel status = new JLabel("Nomor antrian hari ini");
    private final BooleanSupplier bolehRegistrasi;
    private final Timer refresh;
    private boolean sibuk;
    private boolean memuat;

    public PanelPanggilanAntrian(BooleanSupplier bolehRegistrasi) {
        super(new GridBagLayout());
        this.bolehRegistrasi = bolehRegistrasi;
        setOpaque(false);
        setPreferredSize(new Dimension(285, 185));
        setBorder(javax.swing.BorderFactory.createTitledBorder("Pemanggilan Antrian Loket"));
        nomor.setEditable(false);

        nomor.setToolTipText("Nomor berikutnya yang belum dipanggil hari ini.");
        panggil.setText("Panggil");
        ulang.setText("Panggil Ulang");
        muat.setText("Muat Ulang");
        ulang.setToolTipText("Panggil nomor terakhir hari ini pada loket terpilih.");
        addAt(new JLabel("No. Antrian:"), 0, 0, 1, 0);
        addAt(nomor, 1, 0, 1, 1);
        addAt(new JLabel("Loket:"), 0, 1, 1, 0);
        addAt(loket, 1, 1, 1, 1);
        addAt(panggil, 0, 2, 1, 0);
        addAt(ulang, 1, 2, 1, 1);
        addAt(muat, 0, 3, 2, 1);
        addAt(dipanggil, 0, 4, 2, 1);
        addAt(status, 0, 5, 2, 1);
        panggil.addActionListener(event -> kirim(false));
        ulang.addActionListener(event -> kirim(true));
        muat.addActionListener(event -> muatNomor());
        refresh = new Timer(10000, event -> muatNomor());
        addHierarchyListener(event -> {
            if ((event.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0) {
                if (isShowing()) { muatNomor(); refresh.start(); }
                else refresh.stop();
            }
        });
        updateControls();
    }

    private void addAt(java.awt.Component component, int x, int y, int columns, double weight) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x; c.gridy = y; c.gridwidth = columns; c.weightx = weight;
        c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(2, 4, 2, 4);
        add(component, c);
    }

    private void muatNomor() {
        if (sibuk || memuat || !bolehRegistrasi.getAsBoolean()) return;
        memuat = true;
        updateControls();

        new SwingWorker<List<String>, Void>() {
            @Override protected List<String> doInBackground() throws Exception { return PanggilanAntrian.daftarNomor(); }
            @Override protected void done() {
                try {
                    List<String> daftar = get();
                    nomor.setText(daftar.isEmpty() ? "" : daftar.get(0));
                    status.setText(daftar.isEmpty() ? "Tidak ada antrian berikutnya" : daftar.size() + " nomor menunggu");
                } catch (InterruptedException failure) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException failure) {
                    nomor.setText("");
                    status.setText("Gagal memuat. Klik Muat Ulang.");
                } finally { memuat = false; updateControls(); }
            }
        }.execute();
    }

    private void kirim(boolean recall) {
        if (sibuk || memuat) return;
        if (!bolehRegistrasi.getAsBoolean()) {
            JOptionPane.showMessageDialog(this, "Anda tidak memiliki hak akses registrasi.");
            return;
        }
        final int tujuan = loket.getSelectedIndex() + 1;
        final String tiket;
        try {
            tiket = recall ? "" : PanggilanAntrian.validasiNomor(nomor.getText());
        } catch (IllegalArgumentException invalid) {
            JOptionPane.showMessageDialog(this, invalid.getMessage());
            return;
        }
        sibuk = true;
        updateControls();
        status.setText("Mengirim...");
        new SwingWorker<PanggilanAntrian.Hasil, Void>() {
            @Override protected PanggilanAntrian.Hasil doInBackground() throws Exception {
                return PanggilanAntrian.kirim(tiket, tujuan, recall);
            }
            @Override protected void done() {
                try {
                    PanggilanAntrian.Hasil hasil = get();
                    dipanggil.setText("Dipanggil: " + hasil.nomor + " / Loket " + hasil.loket);
                    dipanggil.setToolTipText("ID " + hasil.id + ". Pastikan suara display aktif.");
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    status.setText("Pengiriman terhenti");
                } catch (ExecutionException failure) {
                    status.setText("Periksa pengiriman");
                    Throwable cause = failure.getCause();
                    String message = cause instanceof IllegalArgumentException ? cause.getMessage()
                            : "Pengiriman tidak dapat dikonfirmasi. Periksa database/display sebelum mencoba lagi untuk menghindari panggilan ganda.";
                    JOptionPane.showMessageDialog(PanelPanggilanAntrian.this, message, "Panggilan Antrian", JOptionPane.WARNING_MESSAGE);
                } finally { sibuk = false; muatNomor(); updateControls(); }
            }
        }.execute();
    }

    private void updateControls() {
        boolean aktif = !sibuk && !memuat && bolehRegistrasi.getAsBoolean();
        panggil.setEnabled(aktif && !nomor.getText().isEmpty());
        ulang.setEnabled(aktif);
        nomor.setEnabled(aktif && !nomor.getText().isEmpty());
        loket.setEnabled(aktif);
        muat.setEnabled(aktif);
    }
}
