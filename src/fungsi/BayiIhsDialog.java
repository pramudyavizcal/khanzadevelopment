package fungsi;

import bridging.BayiIhsService;
import bridging.WilayahIhsService;
import com.fasterxml.jackson.databind.JsonNode;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** The selected RM is captured before asynchronous work and cannot change in this dialog. */
public final class BayiIhsDialog extends JDialog {
    private final Map<String,JTextField> fields=new LinkedHashMap<>();
    private final JComboBox<String> jenis=new JComboBox<>(new String[]{"Tunggal", "Kembar / lebih dari satu"});
    private final JSpinner urutan=new JSpinner(new SpinnerNumberModel(1,1,20,1));
    private final JCheckBox verified=new JCheckBox("Saya memastikan ini pasien bayi baru lahir dan data ibu/urutan kelahiran benar.");
    private final JButton check=new JButton("Periksa IHS"), save=new JButton("Buat IHS Bayi"), edit=new JButton("Ubah data"), close=new JButton("Tutup");
    private final JTextArea status=new JTextArea(3,60);
    private final DefaultTableModel results=new DefaultTableModel(new String[]{"Nama bayi","Tanggal lahir","Kelamin","Urutan","ID IHS"},0) {
        @Override public boolean isCellEditable(int r,int c) { return false; }
    };
    private final Runnable updated;
    private BayiIhsService service;
    private WilayahIhsService wilayahService;
    private PilihWilayahIhs provinsi,kabupaten,kecamatan,desa;
    private BayiIhsService.Bayi bayi;
    private BayiIhsService.Form checked;
    private BayiIhsService.Search search;
    private boolean busy;

    public static void open(Component parent,String rm,Runnable updated) {
        BayiIhsDialog dialog=new BayiIhsDialog(SwingUtilities.getWindowAncestor(parent),updated);
        dialog.load(rm);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }
    private BayiIhsDialog(Window owner,Runnable updated) {
        super(owner,"Buat IHS Bayi melalui NIK Ibu",ModalityType.APPLICATION_MODAL);
        this.updated=updated;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { if (!busy) dispose(); } });
        JPanel input=new JPanel(new GridBagLayout());
        provinsi=new PilihWilayahIhs(WilayahIhsService.Level.PROVINSI,()->"",()->wilayahService,()->wilayahChanged(0));
        kabupaten=new PilihWilayahIhs(WilayahIhsService.Level.KABUPATEN,()->provinsi.code(),()->wilayahService,()->wilayahChanged(1));
        kecamatan=new PilihWilayahIhs(WilayahIhsService.Level.KECAMATAN,()->kabupaten.code(),()->wilayahService,()->wilayahChanged(2));
        desa=new PilihWilayahIhs(WilayahIhsService.Level.DESA,()->kecamatan.code(),()->wilayahService,()->wilayahChanged(3));
        String[] labels={"No. RM bayi","Nama bayi","Tanggal lahir bayi","Jenis kelamin bayi","NIK ibu",
            "Nama ibu / kontak","Telepon (opsional)","Alamat sesuai KTP ibu","Kode pos","RT","RW"};
        int row=0;
        for (int i=0;i<labels.length;i++) {
            JTextField field=new JTextField(35); fields.put(labels[i],field);
            field.setEditable(i>=4);
            addRow(input,row++,labels[i],field);
            if(i==7) {
                addRow(input,row++,"Provinsi",provinsi); addRow(input,row++,"Kabupaten / kota",kabupaten);
                addRow(input,row++,"Kecamatan",kecamatan); addRow(input,row++,"Desa / kelurahan",desa);
            }
        }
        JPanel birth=new JPanel(new FlowLayout(FlowLayout.LEFT,0,0));
        birth.add(jenis); birth.add(new JLabel("  Urutan bayi: ")); birth.add(urutan);
        urutan.setEnabled(false);
        jenis.addActionListener(e->urutan.setEnabled(jenis.isEnabled() && jenis.getSelectedIndex()==1));
        addRow(input,row,"Kelahiran",birth);
        JPanel form=new JPanel(new BorderLayout(5,5));
        form.add(input,BorderLayout.CENTER); form.add(verified,BorderLayout.SOUTH);
        JScrollPane formScroll=new JScrollPane(form); formScroll.setBorder(BorderFactory.createEmptyBorder());
        formScroll.getVerticalScrollBar().setUnitIncrement(20);
        JTable candidates=new JTable(results); candidates.setRowHeight(24);
        JScrollPane candidatesScroll=new JScrollPane(candidates); candidatesScroll.setPreferredSize(new Dimension(750,120));
        candidatesScroll.setBorder(BorderFactory.createTitledBorder("Hasil pencarian berdasarkan NIK ibu (termasuk saudara kembar)"));
        status.setEditable(false); status.setLineWrap(true); status.setWrapStyleWord(true);
        status.setBackground(getBackground());
        JPanel buttons=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        for (JButton button:new JButton[]{check,save,edit,close}) buttons.add(button);
        JPanel bottom=new JPanel(new BorderLayout(5,5));
        bottom.add(candidatesScroll,BorderLayout.NORTH); bottom.add(status,BorderLayout.CENTER); bottom.add(buttons,BorderLayout.SOUTH);
        JPanel content=new JPanel(new BorderLayout(8,8)); content.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        content.add(formScroll,BorderLayout.CENTER); content.add(bottom,BorderLayout.SOUTH); setContentPane(content);
        applyFont(content,new Font("Tahoma",Font.PLAIN,11));
        check.addActionListener(e->inspect()); save.addActionListener(e->submit());
        edit.addActionListener(e->{ checked=null; search=null; results.setRowCount(0); setBusy(false); status.setText("Periksa kembali setelah mengubah data."); });
        close.addActionListener(e->{ if (!busy) dispose(); });
        Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();
        setSize(Math.min(850,screen.width-60),Math.min(840,screen.height-80));
        setBusy(true);
    }
    private static void applyFont(Container c,Font font) {
        c.setFont(font);
        for (Component child:c.getComponents()) { child.setFont(font); if(child instanceof Container) applyFont((Container)child,font); }
    }
    private static void addRow(JPanel p,int row,String label,Component field) {
        GridBagConstraints c=new GridBagConstraints(); c.gridy=row; c.gridx=0; c.anchor=GridBagConstraints.WEST; c.insets=new Insets(3,5,3,8);
        p.add(new JLabel(label),c); c.gridx=1; c.weightx=1; c.fill=GridBagConstraints.HORIZONTAL; p.add(field,c);
    }
    private void load(String rm) {
        status.setText("Memuat data bayi...");
        new SwingWorker<BayiIhsService.Bayi,Void>() {
            @Override protected BayiIhsService.Bayi doInBackground() throws Exception {
                service=new BayiIhsService(); wilayahService=new WilayahIhsService(); return service.baca(rm);
            }
            @Override protected void done() {
                try {
                    bayi=get();
                    put("No. RM bayi",bayi.rm); put("Nama bayi",bayi.nama); put("Tanggal lahir bayi",bayi.lahir);
                    put("Jenis kelamin bayi","L".equals(bayi.jk)?"Laki-laki":"P".equals(bayi.jk)?"Perempuan":"Belum tersedia");
                    put("Nama ibu / kontak",clean(bayi.ibu)); put("Alamat sesuai KTP ibu",clean(bayi.alamat));
                    put("Telepon (opsional)",clean(bayi.telepon));
                    status.setText("Lengkapi NIK dan alamat ibu. Pilih wilayah berurutan; ketik nama untuk mencari. Kode wilayah terisi otomatis. "
                            +"Untuk kelahiran tunggal dikirim urutan 0; bayi kembar memakai urutan 1, 2, dan seterusnya.");
                } catch (Exception ex) { status.setText(BayiIhsService.error(ex)); }
                setBusy(false);
            }
        }.execute();
    }
    private static String clean(String s) { return s==null || "-".equals(s.trim()) ? "" : s; }
    private void put(String name,String value) { fields.get(name).setText(value); }
    private String text(String name) { return fields.get(name).getText().trim(); }
    private BayiIhsService.Form form() throws BayiIhsService.Problem {
        if (!verified.isSelected()) throw new BayiIhsService.Problem("Pastikan data bayi baru lahir dan ibu benar, lalu centang pernyataan pemeriksaan.");
        BayiIhsService.Form f=new BayiIhsService.Form(bayi);
        f.nikIbu=text("NIK ibu"); f.namaIbu=text("Nama ibu / kontak"); f.telepon=text("Telepon (opsional)");
        if(desa.code().isEmpty()) throw new BayiIhsService.Problem("Pilih provinsi, kabupaten/kota, kecamatan, dan desa/kelurahan terlebih dahulu.");
        f.alamat=text("Alamat sesuai KTP ibu"); f.kota=kabupaten.name(); f.pos=text("Kode pos");
        f.provinsi=provinsi.code(); f.kabupaten=kabupaten.code();
        f.kecamatan=kecamatan.code(); f.kelurahan=desa.code(); f.rt=text("RT"); f.rw=text("RW");
        f.urutan=jenis.getSelectedIndex()==0?0:((Number)urutan.getValue()).intValue(); f.validate(); return f;
    }
    private void setBusy(boolean value) {
        busy=value;
        boolean editable=!busy && checked==null && bayi!=null;
        int i=0; for (JTextField field:fields.values()) field.setEditable(i++>=4 && editable);
        jenis.setEnabled(editable); urutan.setEnabled(editable && jenis.getSelectedIndex()==1); verified.setEnabled(editable);
        check.setEnabled(!busy && bayi!=null && checked==null); save.setEnabled(!busy && checked!=null);
        edit.setEnabled(!busy && checked!=null); close.setEnabled(!busy);
        updateWilayahEnabled();
    }
    private void wilayahChanged(int level) {
        if(level<1) kabupaten.clear();
        if(level<2) kecamatan.clear();
        if(level<3) desa.clear();
        updateWilayahEnabled();
    }
    private void updateWilayahEnabled() {
        boolean enabled=!busy && checked==null && bayi!=null && wilayahService!=null;
        provinsi.setEnabled(enabled);
        kabupaten.setEnabled(enabled && !provinsi.code().isEmpty());
        kecamatan.setEnabled(enabled && !kabupaten.code().isEmpty());
        desa.setEnabled(enabled && !kecamatan.code().isEmpty());
    }
    private void inspect() {
        final BayiIhsService.Form f;
        try { f=form(); } catch (Exception ex) { status.setText(BayiIhsService.error(ex)); return; }
        setBusy(true); results.setRowCount(0); status.setText("Memeriksa IHS ibu dan mencari bayi di SATUSEHAT...");
        new SwingWorker<BayiIhsService.Search,Void>() {
            @Override protected BayiIhsService.Search doInBackground() throws Exception { return service.periksa(f); }
            @Override protected void done() {
                try {
                    search=get(); checked=f;
                    for (JsonNode p:search.candidates) results.addRow(new Object[]{BayiIhsService.name(p),p.path("birthDate").asText(),
                        p.path("gender").asText(),p.path("multipleBirthInteger").asInt(),p.path("id").asText()});
                    save.setText(search.id.isEmpty()?"Buat IHS Bayi":"Simpan IHS yang cocok");
                    status.setText(search.id.isEmpty()?"IHS ibu ditemukan. Belum ada bayi yang cocok; periksa kembali sebelum membuat IHS baru.":
                            "Bayi yang cocok sudah memiliki IHS: "+search.id+". ID ini akan disimpan ke RM bayi tanpa POST baru.");
                } catch (Exception ex) { status.setText(BayiIhsService.error(ex)); }
                setBusy(false);
            }
        }.execute();
    }
    private void submit() {
        final BayiIhsService.Form f=checked;
        final boolean create=search.id.isEmpty();
        try {
            JTextArea review=new JTextArea((create?"Kirim pembuatan IHS bayi?":"Simpan IHS bayi yang sudah ditemukan?")
                    +"\nRM: "+f.bayi.rm+"\nNama bayi: "+f.bayi.nama+"\nTanggal lahir: "+f.bayi.lahir
                    +"\nKelamin: "+f.bayi.gender()+"\nUrutan: "+f.urutan+"\nNIK ibu: "+f.nikIbu
                    +"\nTujuan: "+service.endpoint());
            review.setEditable(false); review.setBackground(getBackground()); review.setFont(getFont());
            if (JOptionPane.showConfirmDialog(this,review,"Konfirmasi data bayi",JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION) return;
        } catch (Exception ex) { status.setText(BayiIhsService.error(ex)); return; }
        setBusy(true); status.setText("Memproses IHS bayi. Tunggu sampai hasil diterima...");
        new SwingWorker<String,Void>() {
            @Override protected String doInBackground() throws Exception { return service.simpan(f,create); }
            @Override protected void done() {
                try {
                    String id=get(); updated.run();
                    JOptionPane.showMessageDialog(BayiIhsDialog.this,"IHS "+id+" tersimpan pada RM bayi "+f.bayi.rm+".");
                    dispose();
                } catch (Exception ex) {
                    checked=null; search=null; results.setRowCount(0);
                    status.setText(BayiIhsService.error(ex)); setBusy(false);
                }
            }
        }.execute();
    }
}
