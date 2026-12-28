package fungsi;

import bridging.NikIhsService;
import bridging.WilayahIhsService;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Separate explicit POST workflow; neither opening the dialog nor checking IHS sends a POST. */
public final class NikIhsDialog extends JDialog {
    private final Map<String,JTextField> fields=new LinkedHashMap<>();
    private final JComboBox<NikIhsService.Nikah> nikah=new JComboBox<>(NikIhsService.Nikah.values());
    private final JCheckBox deceased=new JCheckBox("Pasien meninggal"), verified=new JCheckBox("Data pasien dan alamat sudah diperiksa sesuai identitas pasien.");
    private final JSpinner urutan=new JSpinner(new SpinnerNumberModel(0,0,20,1));
    private final JButton check=new JButton("Periksa IHS"),create=new JButton("Buat IHS dengan NIK"),save=new JButton("Simpan IHS ke RM"),edit=new JButton("Ubah data"),close=new JButton("Tutup");
    private final JTextArea status=new JTextArea(4,65);
    private final DefaultTableModel results=new DefaultTableModel(new String[]{"Sumber","Nama","Tanggal lahir","Jenis kelamin","ID IHS"},0) {
        @Override public boolean isCellEditable(int row,int col) { return false; }
    };
    private final Runnable updated;
    private NikIhsService service;
    private WilayahIhsService wilayahService;
    private NikIhsService.Pasien patient;
    private NikIhsService.Hasil response;
    private PilihWilayahIhs provinsi,kabupaten,kecamatan,desa;
    private boolean busy,checked,saveFailed;

    public static void open(Component parent,String rm,Runnable updated) {
        NikIhsDialog d=new NikIhsDialog(SwingUtilities.getWindowAncestor(parent),updated);
        d.load(rm); d.setLocationRelativeTo(parent); d.setVisible(true);
    }
    private NikIhsDialog(Window owner,Runnable updated) {
        super(owner,"Buat IHS dengan NIK",ModalityType.APPLICATION_MODAL); this.updated=updated;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { if(!busy) dispose(); } });
        provinsi=new PilihWilayahIhs(WilayahIhsService.Level.PROVINSI,()->"",()->wilayahService,()->regionChanged(0));
        kabupaten=new PilihWilayahIhs(WilayahIhsService.Level.KABUPATEN,()->provinsi.code(),()->wilayahService,()->regionChanged(1));
        kecamatan=new PilihWilayahIhs(WilayahIhsService.Level.KECAMATAN,()->kabupaten.code(),()->wilayahService,()->regionChanged(2));
        desa=new PilihWilayahIhs(WilayahIhsService.Level.DESA,()->kecamatan.code(),()->wilayahService,()->regionChanged(3));
        JPanel input=new JPanel(new GridBagLayout()); int row=0;
        String[] labels={"No. RM","NIK pasien","Nama pasien","Tanggal lahir","Jenis kelamin","Alamat sesuai KTP","Kode pos","RT","RW","Nama kontak (opsional)","Telepon kontak (opsional)"};
        for(int i=0;i<labels.length;i++) {
            JTextField field=new JTextField(35); fields.put(labels[i],field); field.setEditable(i>=5); addRow(input,row++,labels[i],field);
            if(i==5) {
                addRow(input,row++,"Provinsi",provinsi); addRow(input,row++,"Kabupaten / kota",kabupaten);
                addRow(input,row++,"Kecamatan",kecamatan); addRow(input,row++,"Desa / kelurahan",desa);
            }
        }
        nikah.setSelectedIndex(-1); addRow(input,row++,"Status perkawinan",nikah);
        JPanel birth=new JPanel(new FlowLayout(FlowLayout.LEFT,0,0)); birth.add(urutan); birth.add(new JLabel("  0 = tunggal; 1, 2, ... = urutan dalam kelahiran kembar"));
        addRow(input,row++,"Urutan kelahiran",birth); addRow(input,row++,"Status kematian",deceased);
        JPanel form=new JPanel(new BorderLayout(5,5)); form.add(input,BorderLayout.CENTER); form.add(verified,BorderLayout.SOUTH);
        JScrollPane scroll=new JScrollPane(form); scroll.getVerticalScrollBar().setUnitIncrement(20);
        JTable table=new JTable(results); table.setRowHeight(25); JScrollPane resultScroll=new JScrollPane(table); resultScroll.setPreferredSize(new Dimension(780,100));
        resultScroll.setBorder(BorderFactory.createTitledBorder("Perbandingan identitas sebelum menyimpan ID IHS"));
        status.setEditable(false); status.setLineWrap(true); status.setWrapStyleWord(true); status.setBackground(getBackground());
        JPanel buttons=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        for(JButton b:new JButton[]{check,create,save,edit,close}) buttons.add(b);
        JPanel bottom=new JPanel(new BorderLayout(5,5)); bottom.add(resultScroll,BorderLayout.NORTH); bottom.add(status,BorderLayout.CENTER); bottom.add(buttons,BorderLayout.SOUTH);
        JPanel content=new JPanel(new BorderLayout(8,8)); content.setBorder(BorderFactory.createEmptyBorder(10,10,10,10)); content.add(scroll,BorderLayout.CENTER); content.add(bottom,BorderLayout.SOUTH);
        setContentPane(content); font(content,new Font("Tahoma",Font.PLAIN,11));
        check.addActionListener(e->inspect()); create.addActionListener(e->create()); save.addActionListener(e->save());
        edit.addActionListener(e->{ checked=false; response=null; results.setRowCount(0); setBusy(false); status.setText("Periksa IHS kembali sebelum membuat Patient."); });
        close.addActionListener(e->{ if(!busy) dispose(); });
        Dimension screen=Toolkit.getDefaultToolkit().getScreenSize(); setSize(Math.min(1000,screen.width-60),Math.min(920,screen.height-80)); setBusy(true);
    }
    private static void font(Container c,Font f) { c.setFont(f); for(Component child:c.getComponents()) { child.setFont(f); if(child instanceof Container) font((Container)child,f); } }
    private static void addRow(JPanel p,int row,String name,Component field) {
        GridBagConstraints c=new GridBagConstraints(); c.gridx=0; c.gridy=row; c.anchor=GridBagConstraints.WEST; c.insets=new Insets(3,5,3,8);
        p.add(new JLabel(name),c); c.gridx=1; c.weightx=1; c.fill=GridBagConstraints.HORIZONTAL; p.add(field,c);
    }
    private static String clean(String s) { return s==null || "-".equals(s.trim())?"":s; }
    private String text(String key) { return fields.get(key).getText().trim(); }
    private void put(String key,String value) { fields.get(key).setText(value); }
    private void load(String rm) {
        status.setText("Memuat identitas pasien...");
        new SwingWorker<NikIhsService.Pasien,Void>() {
            @Override protected NikIhsService.Pasien doInBackground() throws Exception { service=new NikIhsService(); wilayahService=new WilayahIhsService(); return service.baca(rm); }
            @Override protected void done() {
                try {
                    patient=get(); put("No. RM",patient.rm); put("NIK pasien",patient.nik); put("Nama pasien",patient.nama); put("Tanggal lahir",patient.lahir);
                    put("Jenis kelamin",patient.gender()); put("Alamat sesuai KTP",clean(patient.alamat)); put("Nama kontak (opsional)",clean(patient.kontak));
                    if("MENIKAH".equals(patient.nikah)) nikah.setSelectedItem(NikIhsService.Nikah.M);
                    else if("BELUM MENIKAH".equals(patient.nikah)) nikah.setSelectedItem(NikIhsService.Nikah.S);
                    status.setText("Klik Periksa IHS terlebih dahulu. Jika belum ada, lengkapi alamat dan status sebelum membuat Patient. "
                            +"Jika NIK/nama/tanggal lahir/jenis kelamin salah, perbaiki master pasien lalu buka ulang form ini.");
                } catch(Exception e) { status.setText(NikIhsService.error(e)); }
                setBusy(false);
            }
        }.execute();
    }
    private void regionChanged(int level) { if(level<1) kabupaten.clear(); if(level<2) kecamatan.clear(); if(level<3) desa.clear(); setBusy(busy); }
    private void setBusy(boolean value) {
        busy=value; boolean enabled=!busy && patient!=null, editable=enabled && response==null;
        int i=0; for(JTextField field:fields.values()) field.setEditable(i++>=5 && editable);
        nikah.setEnabled(editable); urutan.setEnabled(editable); deceased.setEnabled(editable); verified.setEnabled(editable);
        provinsi.setEnabled(editable && wilayahService!=null); kabupaten.setEnabled(editable && !provinsi.code().isEmpty());
        kecamatan.setEnabled(editable && !kabupaten.code().isEmpty()); desa.setEnabled(editable && !kecamatan.code().isEmpty());
        check.setEnabled(enabled && !saveFailed); create.setEnabled(enabled && checked && response==null);
        save.setVisible(response!=null); save.setEnabled(enabled && response!=null);
        save.setText(saveFailed?"Coba Simpan IHS Lagi":"Simpan IHS ke RM");
        edit.setEnabled(enabled && checked && !saveFailed); close.setEnabled(!busy);
    }
    private NikIhsService.Form form() throws Exception {
        if(!verified.isSelected()) throw new NikIhsService.Problem("Periksa data sesuai identitas pasien lalu centang pernyataan pemeriksaan.");
        NikIhsService.Form f=new NikIhsService.Form(patient);
        f.alamat=text("Alamat sesuai KTP"); f.kota=kabupaten.name(); f.pos=text("Kode pos"); f.rt=text("RT"); f.rw=text("RW");
        f.provinsi=provinsi.code(); f.kabupaten=kabupaten.code(); f.kecamatan=kecamatan.code(); f.desa=desa.code();
        f.kontak=text("Nama kontak (opsional)"); f.telepon=text("Telepon kontak (opsional)"); f.nikah=(NikIhsService.Nikah)nikah.getSelectedItem();
        urutan.commitEdit(); f.urutan=((Number)urutan.getValue()).intValue(); f.deceased=deceased.isSelected(); f.validate(); return f;
    }
    private void display(NikIhsService.Hasil result) {
        response=result; checked=true; results.setRowCount(0);
        results.addRow(new Object[]{"Master pasien",patient.nama,patient.lahir,patient.gender(),""});
        if(result!=null) results.addRow(new Object[]{"SATUSEHAT",result.nama,result.lahir,result.gender,result.id});
        status.setText(result==null?"IHS belum ditemukan. Lengkapi form, lalu klik Buat IHS dengan NIK.":result.berbeda(patient)?
                "Ada perbedaan/kelengkapan identitas pada respons. ID belum disimpan. Periksa tabel di atas; jangan mengaitkan IHS jika belum memastikan identitas pasien.":
                "IHS ditemukan: "+result.id+". Periksa hasil lalu klik Simpan IHS ke RM. Tidak perlu membuat Patient lagi.");
    }
    private void inspect() {
        setBusy(true); response=null; checked=false; results.setRowCount(0); status.setText("Mencari IHS berdasarkan NIK pasien...");
        new SwingWorker<NikIhsService.Hasil,Void>() {
            @Override protected NikIhsService.Hasil doInBackground() throws Exception { return service.periksa(patient); }
            @Override protected void done() { try { display(get()); } catch(Exception e) { status.setText(NikIhsService.error(e)); } setBusy(false); }
        }.execute();
    }
    private boolean confirm(String message,String title) {
        JTextArea text=new JTextArea(message); text.setEditable(false); text.setFont(getFont()); text.setBackground(getBackground());
        Object[] options={"Lanjutkan","Batal"};
        return JOptionPane.showOptionDialog(this,text,title,JOptionPane.OK_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[1])==0;
    }
    private void create() {
        final NikIhsService.Form f;
        try {
            f=form();
            if(!confirm("Kirim POST Patient ke SATUSEHAT?\nRM: "+patient.rm+"\nNIK: "+patient.nik+"\nNama: "+patient.nama
                    +"\nTanggal lahir: "+patient.lahir+"\nJenis kelamin: "+patient.gender()+"\nTujuan: "+service.endpoint(),"Konfirmasi pembuatan IHS")) return;
        } catch(Exception e) { status.setText(NikIhsService.error(e)); return; }
        setBusy(true); status.setText("Memeriksa kembali dan memproses Patient. Tunggu hasil pengiriman...");
        new SwingWorker<NikIhsService.Hasil,Void>() {
            @Override protected NikIhsService.Hasil doInBackground() throws Exception { return service.siapkan(f); }
            @Override protected void done() {
                try {
                    display(get());
                    if(response!=null && !response.berbeda(patient)) {
                        persist(response);
                        return;
                    }
                } catch(Exception e) { checked=false; response=null; status.setText(NikIhsService.error(e)); }
                setBusy(false);
            }
        }.execute();
    }
    private void save() {
        final NikIhsService.Hasil result=response;
        if(result==null) return;
        if(saveFailed && !result.berbeda(patient)) { persist(result); return; }
        String difference=result.berbeda(patient)?"IDENTITAS BERBEDA / TIDAK LENGKAP.\nLanjutkan hanya setelah identitas pasien benar-benar diverifikasi.\n\n":"";
        if(!confirm(difference+"Simpan ID "+result.id+" ke RM "+patient.rm+"?\n"
                +"Master: "+patient.nama+" | "+patient.lahir+" | "+patient.gender()+"\n"
                +"SATUSEHAT: "+result.nama+" | "+result.lahir+" | "+result.gender,"Konfirmasi pengaitan IHS")) return;
        persist(result);
    }
    private void persist(final NikIhsService.Hasil result) {
        setBusy(true); status.setText("Identitas telah diperiksa. Menyimpan IHS ke RM pasien...");
        new SwingWorker<Void,Void>() {
            @Override protected Void doInBackground() throws Exception { service.simpan(patient,result); return null; }
            @Override protected void done() {
                try { get(); updated.run(); JOptionPane.showMessageDialog(NikIhsDialog.this,"IHS "+result.id+" tersimpan pada RM "+patient.rm+"."); dispose(); }
                catch(Exception e) {
                    saveFailed=true;
                    status.setText(NikIhsService.error(e)+"\nID IHS yang diterima tetap tersedia. Klik Coba Simpan IHS Lagi untuk menyimpan ID ini tanpa mengirim POST ulang.");
                    setBusy(false);
                }
            }
        }.execute();
    }
}
