/* Decompiler 8823ms, total 10030ms, lines 3042 */
package rekammedis;

import freehand.DlgMarkingImageAreaOperasi;
import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JTabbedPane;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.Highlighter;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import usu.widget.glass.PanelGlass;
import widget.Button;
import widget.CekBox;
import widget.ComboBox;
import widget.InternalFrame;
import widget.Label;
import widget.PanelBiasa;
import widget.ScrollPane;
import widget.Table;
import widget.Tanggal;
import widget.TextArea;
import widget.TextBox;
import widget.editorpane;
import widget.panelisi;

public final class RMPenandaanAreaOperasi extends JDialog {
   private final DefaultTableModel tabMode;
   private Connection koneksi = koneksiDB.condb();
   private sekuel Sequel = new sekuel();
   private validasi Valid = new validasi();
   private PreparedStatement ps;
   private ResultSet rs;
   private int i = 0;
   private DlgCariDokter dokter = new DlgCariDokter((Frame)null, false);
   private StringBuilder htmlContent;
   private String finger = "";
   private String urlImage;
   private String lokasifile = "";
   public DlgCariPetugas petugas = new DlgCariPetugas((Frame)null, false);
   private ComboBox Anamnesis;
   private TextBox BB;
   private ComboBox Biopsy;
   private Button BtnAll;
   private Button BtnBatal;
   private Button BtnCari;
   private Button BtnDokter;
   private Button BtnEdit;
   private Button BtnEdit2;
   private Button BtnHapus;
   private Button BtnKeluar;
   private Button BtnPerawat;
   private Button BtnPrint;
   private Button BtnPrint1;
   private Button BtnRefreshPhoto1;
   private Button BtnSimpan;
   private CekBox ChkAccor;
   private ComboBox CtScan;
   private Tanggal DTPCari1;
   private Tanggal DTPCari2;
   private TextBox DiagnosaPraBedah;
   private ComboBox Ecg;
   private PanelBiasa FormInput;
   private PanelBiasa FormPass3;
   private PanelBiasa FormPhoto;
   private TextBox GCS;
   private ComboBox GawatDarurat;
   private TextBox Hubungan;
   private ComboBox Intequment;
   private TextBox JenisTindakan;
   private TextBox Jk;
   private TextBox KdDokter;
   private TextBox KdPetugas;
   private TextArea KeluhanPasien;
   private TextBox KesimpulanAssesment;
   private TextBox KetBiopsy;
   private TextBox KetCtScan;
   private TextBox KetEcg;
   private TextBox KetIntequment;
   private TextBox KetLaboratorium;
   private TextBox KetLain;
   private TextBox KetPencernaan;
   private TextBox KetPerkemihan;
   private TextBox KetPernafasan;
   private TextBox KetRontgen;
   private TextBox KetSaraf;
   private TextBox KetSirkulasi;
   private TextBox KetUSG;
   private Label LCount;
   private ComboBox Laboratorium;
   private ComboBox Lain;
   private editorpane LoadHTML;
   private editorpane LoadHTML2;
   private JMenuItem MnCetak;
   private TextBox Nadi;
   private TextBox NmDokter;
   private TextBox NmPetugas;
   private TextBox No;
   private ComboBox Nyeri;
   private ComboBox Oleh;
   private TextBox Operasi;
   private PanelBiasa PanelAccor;
   private PanelGlass PanelWall;
   private PanelGlass PanelWall1;
   private ComboBox Pencernaan;
   private ComboBox Perkemihan;
   private ComboBox Persetujuan;
   private TextBox RR;
   private TextArea RiwayatAlergiObat;
   private TextArea RiwayatPenyakitDahulu;
   private TextArea RiwayatPenyakitSekarang;
   private ComboBox Rontgen;
   private TextBox Ruangan;
   private ComboBox Saraf;
   private ScrollPane Scroll;
   private ScrollPane Scroll5;
   private ComboBox Sirkulasi;
   private ComboBox SistemPernafasan;
   private ComboBox SkalaNyeri;
   private TextBox StatusNutrisi;
   private TextBox Suhu;
   private ComboBox SuratPenolakan;
   private TextBox TB;
   private TextBox TCari;
   private TextBox TD;
   private TextBox TNoRM;
   private TextBox TNoRw;
   private TextBox TPasien;
   private JTabbedPane TabData;
   private JTabbedPane TabRawat;
   private TextBox TempatTindakan;
   private Tanggal TglAsuhan;
   private TextBox TglLahir;
   private Tanggal TglTindakan;
   private ComboBox USG;
   private Button btnAmbil;
   private InternalFrame internalFrame1;
   private InternalFrame internalFrame2;
   private InternalFrame internalFrame3;
   private Label jLabel10;
   private Label jLabel11;
   private Label jLabel12;
   private Label jLabel13;
   private Label jLabel14;
   private Label jLabel15;
   private Label jLabel16;
   private Label jLabel17;
   private Label jLabel18;
   private Label jLabel19;
   private Label jLabel20;
   private Label jLabel21;
   private Label jLabel23;
   private Label jLabel24;
   private Label jLabel25;
   private Label jLabel26;
   private Label jLabel27;
   private Label jLabel28;
   private Label jLabel38;
   private Label jLabel53;
   private Label jLabel54;
   private Label jLabel6;
   private Label jLabel7;
   private Label jLabel8;
   private Label jLabel85;
   private JPopupMenu jPopupMenu1;
   private Label label11;
   private Label label14;
   private Label label16;
   private Label label17;
   private Label label18;
   private Label label19;
   private Label label20;
   private Label label21;
   private Label label22;
   private Label label23;
   private Label label24;
   private Label label25;
   private Label label26;
   private Label label27;
   private Label label28;
   private Label label29;
   private Label label30;
   private Label label31;
   private Label label32;
   private Label label33;
   private Label label34;
   private Label label35;
   private Label label36;
   private Label label37;
   private Label label38;
   private Label label39;
   private Label label40;
   private Label label41;
   private Label label42;
   private Label label43;
   private Label label44;
   private Label label45;
   private Label label46;
   private Label label47;
   private Label label48;
   private Label label49;
   private Label label50;
   private Label label51;
   private Label label52;
   private Label label53;
   private Label label54;
   private TextBox namaPj;
   private panelisi panelGlass8;
   private panelisi panelGlass9;
   private ScrollPane scrollInput;
   private ScrollPane scrollPane2;
   private ScrollPane scrollPane3;
   private ScrollPane scrollPane4;
   private ScrollPane scrollPane5;
   private Table tbObat;

   public RMPenandaanAreaOperasi(Frame parent, boolean modal) {
      super(parent, modal);
      this.initComponents();
      this.tabMode = new DefaultTableModel((Object[][])null, new Object[]{"No.Rawat", "No.RM", "Nama Pasien", "Tgl.Lahir", "J.K.", "Tanggal", "Kode Dokter", "Nama Dokter", "Anamnesis", "Hubungan", "Ruangan", "Operasi", "Kode Petugas", "Nama Petugas", "No Penandaan", "Keluhan", "Alergi Obat", "Riwayat Penyakit Dahulu", "Riwayat Penyakit Sekarang", "TD", "Nadi", "RR", "Suhu", "GCS", "BB", "TB", "Status Nutrisi", "Nyeri", "Skala Nyeri", "Sistem Pernafasan", "Ket Pernafasan", "Sirkulasi", "Ket Sirkulasi", "Saraf", "Ket Saraf", "Perkemihan", "Ket Perkemihan", "Pencernaan", "Ket Pencernaan", "Intequment", "Ket Intequment", "ECG", "Ket ECG", "Lab", "Ket Lab", "Biopsy", "Ket Biopsy", "Rontgen", "Ket Rontgen", "CT Scan", "Ket CT Scan", "USG", "Ket USG", "Lain", "Ket Lain", "Kesimpulan Assesment", "Diagnosa Pra Bedah", "Jenis Tindakan", "Tgl Tindakan", "Tempat Tindakan", "Gawat Darurat", "Persetujuan", "Surat Penolakan", "Oleh", "Nama PJ"}) {
         public boolean isCellEditable(int rowIndex, int colIndex) {
            return false;
         }
      };
      this.tbObat.setModel(this.tabMode);
      this.tbObat.setPreferredScrollableViewportSize(new Dimension(500, 500));
      this.tbObat.setAutoResizeMode(0);

      for(this.i = 0; this.i < 64; ++this.i) {
         TableColumn column = this.tbObat.getColumnModel().getColumn(this.i);
         if (this.i == 0) {
            column.setPreferredWidth(105);
         } else if (this.i == 1) {
            column.setPreferredWidth(70);
         } else if (this.i == 2) {
            column.setPreferredWidth(150);
         } else if (this.i == 3) {
            column.setPreferredWidth(85);
         } else if (this.i == 4) {
            column.setPreferredWidth(40);
         } else if (this.i == 5) {
            column.setPreferredWidth(115);
         } else if (this.i == 6) {
            column.setPreferredWidth(80);
         } else if (this.i == 7) {
            column.setPreferredWidth(150);
         } else if (this.i == 8) {
            column.setPreferredWidth(120);
         } else if (this.i == 9) {
            column.setPreferredWidth(90);
         } else if (this.i == 10) {
            column.setPreferredWidth(100);
         } else if (this.i == 11) {
            column.setPreferredWidth(100);
         } else if (this.i == 12) {
            column.setPreferredWidth(80);
         } else if (this.i == 13) {
            column.setPreferredWidth(150);
         } else if (this.i == 14) {
            column.setPreferredWidth(100);
         } else if (this.i == 15) {
            column.setPreferredWidth(120);
         } else if (this.i == 16) {
            column.setPreferredWidth(120);
         } else if (this.i == 17) {
            column.setPreferredWidth(150);
         } else if (this.i == 18) {
            column.setPreferredWidth(150);
         } else if (this.i == 19) {
            column.setPreferredWidth(70);
         } else if (this.i == 20) {
            column.setPreferredWidth(70);
         } else if (this.i == 21) {
            column.setPreferredWidth(70);
         } else if (this.i == 22) {
            column.setPreferredWidth(70);
         } else if (this.i == 23) {
            column.setPreferredWidth(70);
         } else if (this.i == 24) {
            column.setPreferredWidth(70);
         } else if (this.i == 25) {
            column.setPreferredWidth(70);
         } else if (this.i == 26) {
            column.setPreferredWidth(120);
         } else if (this.i == 27) {
            column.setPreferredWidth(70);
         } else if (this.i == 28) {
            column.setPreferredWidth(70);
         } else if (this.i == 29) {
            column.setPreferredWidth(120);
         } else if (this.i == 30) {
            column.setPreferredWidth(120);
         } else if (this.i == 31) {
            column.setPreferredWidth(120);
         } else if (this.i == 32) {
            column.setPreferredWidth(120);
         } else if (this.i == 33) {
            column.setPreferredWidth(120);
         } else if (this.i == 34) {
            column.setPreferredWidth(120);
         } else if (this.i == 35) {
            column.setPreferredWidth(120);
         } else if (this.i == 36) {
            column.setPreferredWidth(120);
         } else if (this.i == 37) {
            column.setPreferredWidth(120);
         } else if (this.i == 38) {
            column.setPreferredWidth(120);
         } else if (this.i == 39) {
            column.setPreferredWidth(120);
         } else if (this.i == 40) {
            column.setPreferredWidth(120);
         } else if (this.i == 41) {
            column.setPreferredWidth(80);
         } else if (this.i == 42) {
            column.setPreferredWidth(120);
         } else if (this.i == 43) {
            column.setPreferredWidth(80);
         } else if (this.i == 44) {
            column.setPreferredWidth(120);
         } else if (this.i == 45) {
            column.setPreferredWidth(80);
         } else if (this.i == 46) {
            column.setPreferredWidth(120);
         } else if (this.i == 47) {
            column.setPreferredWidth(80);
         } else if (this.i == 48) {
            column.setPreferredWidth(120);
         } else if (this.i == 49) {
            column.setPreferredWidth(80);
         } else if (this.i == 50) {
            column.setPreferredWidth(120);
         } else if (this.i == 51) {
            column.setPreferredWidth(80);
         } else if (this.i == 52) {
            column.setPreferredWidth(120);
         } else if (this.i == 53) {
            column.setPreferredWidth(120);
         } else if (this.i == 54) {
            column.setPreferredWidth(120);
         } else if (this.i == 55) {
            column.setPreferredWidth(150);
         } else if (this.i == 56) {
            column.setPreferredWidth(150);
         } else if (this.i == 57) {
            column.setPreferredWidth(120);
         } else if (this.i == 58) {
            column.setPreferredWidth(120);
         } else if (this.i == 59) {
            column.setPreferredWidth(120);
         } else if (this.i == 60) {
            column.setPreferredWidth(120);
         } else if (this.i == 61) {
            column.setPreferredWidth(120);
         } else if (this.i == 62) {
            column.setPreferredWidth(120);
         } else if (this.i == 63) {
            column.setPreferredWidth(120);
         }
      }

      this.tbObat.setDefaultRenderer(Object.class, new WarnaTable());
      this.TNoRw.setDocument((new batasInput(17)).getKata(this.TNoRw));
      this.Hubungan.setDocument((new batasInput(30)).getKata(this.Hubungan));
      this.TCari.setDocument((new batasInput(100)).getKata(this.TCari));
      if (koneksiDB.CARICEPAT().equals("aktif")) {
         this.TCari.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
               if (RMPenandaanAreaOperasi.this.TCari.getText().length() > 2) {
                  RMPenandaanAreaOperasi.this.tampil();
               }

            }

            public void removeUpdate(DocumentEvent e) {
               if (RMPenandaanAreaOperasi.this.TCari.getText().length() > 2) {
                  RMPenandaanAreaOperasi.this.tampil();
               }

            }

            public void changedUpdate(DocumentEvent e) {
               if (RMPenandaanAreaOperasi.this.TCari.getText().length() > 2) {
                  RMPenandaanAreaOperasi.this.tampil();
               }

            }
         });
      }

      this.dokter.addWindowListener(new WindowListener() {
         public void windowOpened(WindowEvent e) {
         }

         public void windowClosing(WindowEvent e) {
         }

         public void windowClosed(WindowEvent e) {
            if (RMPenandaanAreaOperasi.this.dokter.getTable().getSelectedRow() != -1) {
               RMPenandaanAreaOperasi.this.KdDokter.setText(RMPenandaanAreaOperasi.this.dokter.getTable().getValueAt(RMPenandaanAreaOperasi.this.dokter.getTable().getSelectedRow(), 0).toString());
               RMPenandaanAreaOperasi.this.NmDokter.setText(RMPenandaanAreaOperasi.this.dokter.getTable().getValueAt(RMPenandaanAreaOperasi.this.dokter.getTable().getSelectedRow(), 1).toString());
               RMPenandaanAreaOperasi.this.KdDokter.requestFocus();
            }

         }

         public void windowIconified(WindowEvent e) {
         }

         public void windowDeiconified(WindowEvent e) {
         }

         public void windowActivated(WindowEvent e) {
         }

         public void windowDeactivated(WindowEvent e) {
         }
      });
      this.petugas.addWindowListener(new WindowListener() {
         public void windowOpened(WindowEvent e) {
         }

         public void windowClosing(WindowEvent e) {
         }

         public void windowClosed(WindowEvent e) {
            RMPenandaanAreaOperasi.this.KdPetugas.setText(RMPenandaanAreaOperasi.this.petugas.getTable().getValueAt(RMPenandaanAreaOperasi.this.petugas.getTable().getSelectedRow(), 0).toString());
            RMPenandaanAreaOperasi.this.NmPetugas.setText(RMPenandaanAreaOperasi.this.petugas.getTable().getValueAt(RMPenandaanAreaOperasi.this.petugas.getTable().getSelectedRow(), 1).toString());
            RMPenandaanAreaOperasi.this.KdPetugas.requestFocus();
         }

         public void windowIconified(WindowEvent e) {
         }

         public void windowDeiconified(WindowEvent e) {
         }

         public void windowActivated(WindowEvent e) {
         }

         public void windowDeactivated(WindowEvent e) {
         }
      });
      this.ChkAccor.setSelected(false);
      this.isPhoto();
      HTMLEditorKit kit = new HTMLEditorKit();
      this.LoadHTML2.setEditable(true);
      this.LoadHTML2.setEditorKit(kit);
      this.LoadHTML.setEditable(true);
      this.LoadHTML.setEditorKit(kit);
      StyleSheet styleSheet = kit.getStyleSheet();
      styleSheet.addRule(".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}.isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}.isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}.isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}.isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}.isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}");
      Document doc = kit.createDefaultDocument();
      this.LoadHTML2.setDocument(doc);
      this.LoadHTML.setDocument(doc);
   }

   private void initComponents() {
      this.LoadHTML = new editorpane();
      this.jPopupMenu1 = new JPopupMenu();
      this.MnCetak = new JMenuItem();
      this.internalFrame1 = new InternalFrame();
      this.panelGlass8 = new panelisi();
      this.BtnSimpan = new Button();
      this.BtnBatal = new Button();
      this.BtnHapus = new Button();
      this.BtnEdit = new Button();
      this.BtnPrint = new Button();
      this.BtnAll = new Button();
      this.BtnKeluar = new Button();
      this.TabRawat = new JTabbedPane();
      this.internalFrame2 = new InternalFrame();
      this.scrollInput = new ScrollPane();
      this.FormInput = new PanelBiasa();
      this.label14 = new Label();
      this.KdDokter = new TextBox();
      this.NmDokter = new TextBox();
      this.BtnDokter = new Button();
      this.jLabel8 = new Label();
      this.TglLahir = new TextBox();
      this.Jk = new TextBox();
      this.jLabel10 = new Label();
      this.jLabel11 = new Label();
      this.Anamnesis = new ComboBox();
      this.jLabel38 = new Label();
      this.Hubungan = new TextBox();
      this.PanelWall = new PanelGlass();
      this.label11 = new Label();
      this.TglAsuhan = new Tanggal();
      this.BtnEdit2 = new Button();
      this.Ruangan = new TextBox();
      this.label17 = new Label();
      this.KdPetugas = new TextBox();
      this.NmPetugas = new TextBox();
      this.BtnPerawat = new Button();
      this.label18 = new Label();
      this.label19 = new Label();
      this.No = new TextBox();
      this.TNoRw = new TextBox();
      this.TNoRM = new TextBox();
      this.TPasien = new TextBox();
      this.label20 = new Label();
      this.scrollPane2 = new ScrollPane();
      this.RiwayatPenyakitSekarang = new TextArea();
      this.label21 = new Label();
      this.label22 = new Label();
      this.Operasi = new TextBox();
      this.scrollPane3 = new ScrollPane();
      this.KeluhanPasien = new TextArea();
      this.label23 = new Label();
      this.scrollPane4 = new ScrollPane();
      this.RiwayatAlergiObat = new TextArea();
      this.scrollPane5 = new ScrollPane();
      this.RiwayatPenyakitDahulu = new TextArea();
      this.label24 = new Label();
      this.label25 = new Label();
      this.TD = new TextBox();
      this.jLabel23 = new Label();
      this.jLabel17 = new Label();
      this.Nadi = new TextBox();
      this.jLabel16 = new Label();
      this.jLabel26 = new Label();
      this.RR = new TextBox();
      this.jLabel25 = new Label();
      this.jLabel18 = new Label();
      this.Suhu = new TextBox();
      this.jLabel20 = new Label();
      this.jLabel28 = new Label();
      this.GCS = new TextBox();
      this.PanelWall1 = new PanelGlass();
      this.SistemPernafasan = new ComboBox();
      this.jLabel24 = new Label();
      this.jLabel85 = new Label();
      this.SkalaNyeri = new ComboBox();
      this.label26 = new Label();
      this.Nyeri = new ComboBox();
      this.KetPernafasan = new TextBox();
      this.label27 = new Label();
      this.Sirkulasi = new ComboBox();
      this.KetSirkulasi = new TextBox();
      this.jLabel53 = new Label();
      this.jLabel54 = new Label();
      this.jLabel12 = new Label();
      this.BB = new TextBox();
      this.jLabel13 = new Label();
      this.jLabel15 = new Label();
      this.TB = new TextBox();
      this.jLabel27 = new Label();
      this.jLabel14 = new Label();
      this.StatusNutrisi = new TextBox();
      this.label28 = new Label();
      this.label29 = new Label();
      this.Saraf = new ComboBox();
      this.KetSaraf = new TextBox();
      this.label30 = new Label();
      this.Perkemihan = new ComboBox();
      this.KetPerkemihan = new TextBox();
      this.label31 = new Label();
      this.Pencernaan = new ComboBox();
      this.KetPencernaan = new TextBox();
      this.label32 = new Label();
      this.Intequment = new ComboBox();
      this.KetIntequment = new TextBox();
      this.label16 = new Label();
      this.label33 = new Label();
      this.label34 = new Label();
      this.Ecg = new ComboBox();
      this.KetEcg = new TextBox();
      this.label35 = new Label();
      this.Laboratorium = new ComboBox();
      this.KetLaboratorium = new TextBox();
      this.label36 = new Label();
      this.Biopsy = new ComboBox();
      this.KetBiopsy = new TextBox();
      this.label37 = new Label();
      this.Rontgen = new ComboBox();
      this.KetRontgen = new TextBox();
      this.label38 = new Label();
      this.CtScan = new ComboBox();
      this.KetCtScan = new TextBox();
      this.label39 = new Label();
      this.USG = new ComboBox();
      this.KetUSG = new TextBox();
      this.Lain = new ComboBox();
      this.KetLain = new TextBox();
      this.label41 = new Label();
      this.label42 = new Label();
      this.KesimpulanAssesment = new TextBox();
      this.label43 = new Label();
      this.label44 = new Label();
      this.DiagnosaPraBedah = new TextBox();
      this.label45 = new Label();
      this.label46 = new Label();
      this.JenisTindakan = new TextBox();
      this.label47 = new Label();
      this.TglTindakan = new Tanggal();
      this.label48 = new Label();
      this.TempatTindakan = new TextBox();
      this.label40 = new Label();
      this.label49 = new Label();
      this.GawatDarurat = new ComboBox();
      this.label50 = new Label();
      this.Persetujuan = new ComboBox();
      this.label51 = new Label();
      this.Oleh = new ComboBox();
      this.label52 = new Label();
      this.label53 = new Label();
      this.SuratPenolakan = new ComboBox();
      this.label54 = new Label();
      this.namaPj = new TextBox();
      this.internalFrame3 = new InternalFrame();
      this.Scroll = new ScrollPane();
      this.tbObat = new Table();
      this.panelGlass9 = new panelisi();
      this.jLabel19 = new Label();
      this.DTPCari1 = new Tanggal();
      this.jLabel21 = new Label();
      this.DTPCari2 = new Tanggal();
      this.jLabel6 = new Label();
      this.TCari = new TextBox();
      this.BtnCari = new Button();
      this.jLabel7 = new Label();
      this.LCount = new Label();
      this.PanelAccor = new PanelBiasa();
      this.ChkAccor = new CekBox();
      this.FormPhoto = new PanelBiasa();
      this.FormPass3 = new PanelBiasa();
      this.btnAmbil = new Button();
      this.BtnRefreshPhoto1 = new Button();
      this.BtnPrint1 = new Button();
      this.TabData = new JTabbedPane();
      this.Scroll5 = new ScrollPane();
      this.LoadHTML2 = new editorpane();
      this.LoadHTML.setBorder((Border)null);
      this.LoadHTML.setName("LoadHTML");
      this.jPopupMenu1.setName("jPopupMenu1");
      this.MnCetak.setBackground(new Color(255, 255, 254));
      this.MnCetak.setFont(new Font("Tahoma", 0, 11));
      this.MnCetak.setForeground(new Color(50, 50, 50));
      this.MnCetak.setIcon(new ImageIcon(this.getClass().getResource("/picture/category.png")));
      this.MnCetak.setText("Cetak");
      this.MnCetak.setName("MnCetak");
      this.MnCetak.setPreferredSize(new Dimension(220, 26));
      this.MnCetak.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.MnCetakActionPerformed(evt);
         }
      });
      this.jPopupMenu1.add(this.MnCetak);
      this.setDefaultCloseOperation(2);
      this.setUndecorated(true);
      this.setResizable(false);
      this.internalFrame1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(240, 245, 235)), "::[ Penandaan Area Operasi ]::", 0, 0, new Font("Tahoma", 0, 11), new Color(50, 50, 50)));
      this.internalFrame1.setFont(new Font("Tahoma", 2, 12));
      this.internalFrame1.setName("internalFrame1");
      this.internalFrame1.setLayout(new BorderLayout(1, 1));
      this.panelGlass8.setName("panelGlass8");
      this.panelGlass8.setPreferredSize(new Dimension(44, 54));
      this.panelGlass8.setLayout(new FlowLayout(0, 5, 9));
      this.BtnSimpan.setIcon(new ImageIcon(this.getClass().getResource("/picture/save-16x16.png")));
      this.BtnSimpan.setMnemonic('S');
      this.BtnSimpan.setText("Simpan");
      this.BtnSimpan.setToolTipText("Alt+S");
      this.BtnSimpan.setName("BtnSimpan");
      this.BtnSimpan.setPreferredSize(new Dimension(100, 30));
      this.BtnSimpan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnSimpanActionPerformed(evt);
         }
      });
      this.BtnSimpan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnSimpanKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnSimpan);
      this.BtnBatal.setIcon(new ImageIcon(this.getClass().getResource("/picture/Cancel-2-16x16.png")));
      this.BtnBatal.setMnemonic('B');
      this.BtnBatal.setText("Baru");
      this.BtnBatal.setToolTipText("Alt+B");
      this.BtnBatal.setName("BtnBatal");
      this.BtnBatal.setPreferredSize(new Dimension(100, 30));
      this.BtnBatal.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnBatalActionPerformed(evt);
         }
      });
      this.BtnBatal.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnBatalKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnBatal);
      this.BtnHapus.setIcon(new ImageIcon(this.getClass().getResource("/picture/stop_f2.png")));
      this.BtnHapus.setMnemonic('H');
      this.BtnHapus.setText("Hapus");
      this.BtnHapus.setToolTipText("Alt+H");
      this.BtnHapus.setName("BtnHapus");
      this.BtnHapus.setPreferredSize(new Dimension(100, 30));
      this.BtnHapus.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnHapusActionPerformed(evt);
         }
      });
      this.BtnHapus.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnHapusKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnHapus);
      this.BtnEdit.setIcon(new ImageIcon(this.getClass().getResource("/picture/inventaris.png")));
      this.BtnEdit.setMnemonic('G');
      this.BtnEdit.setText("Ganti");
      this.BtnEdit.setToolTipText("Alt+G");
      this.BtnEdit.setEnabled(false);
      this.BtnEdit.setName("BtnEdit");
      this.BtnEdit.setPreferredSize(new Dimension(100, 30));
      this.BtnEdit.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnEditActionPerformed(evt);
         }
      });
      this.BtnEdit.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnEditKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnEdit);
      this.BtnPrint.setIcon(new ImageIcon(this.getClass().getResource("/picture/b_print.png")));
      this.BtnPrint.setMnemonic('T');
      this.BtnPrint.setText("Cetak");
      this.BtnPrint.setToolTipText("Alt+T");
      this.BtnPrint.setName("BtnPrint");
      this.BtnPrint.setPreferredSize(new Dimension(100, 30));
      this.BtnPrint.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnPrintActionPerformed(evt);
         }
      });
      this.BtnPrint.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnPrintKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnPrint);
      this.BtnAll.setIcon(new ImageIcon(this.getClass().getResource("/picture/Search-16x16.png")));
      this.BtnAll.setMnemonic('M');
      this.BtnAll.setText("Semua");
      this.BtnAll.setToolTipText("Alt+M");
      this.BtnAll.setName("BtnAll");
      this.BtnAll.setPreferredSize(new Dimension(100, 30));
      this.BtnAll.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnAllActionPerformed(evt);
         }
      });
      this.BtnAll.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnAllKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnAll);
      this.BtnKeluar.setIcon(new ImageIcon(this.getClass().getResource("/picture/exit.png")));
      this.BtnKeluar.setMnemonic('K');
      this.BtnKeluar.setText("Keluar");
      this.BtnKeluar.setToolTipText("Alt+K");
      this.BtnKeluar.setName("BtnKeluar");
      this.BtnKeluar.setPreferredSize(new Dimension(100, 30));
      this.BtnKeluar.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnKeluarActionPerformed(evt);
         }
      });
      this.BtnKeluar.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnKeluarKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnKeluar);
      this.internalFrame1.add(this.panelGlass8, "Last");
      this.TabRawat.setBackground(new Color(254, 255, 254));
      this.TabRawat.setForeground(new Color(50, 50, 50));
      this.TabRawat.setFont(new Font("Tahoma", 0, 11));
      this.TabRawat.setName("TabRawat");
      this.TabRawat.addMouseListener(new MouseAdapter() {
         public void mouseClicked(MouseEvent evt) {
            RMPenandaanAreaOperasi.this.TabRawatMouseClicked(evt);
         }
      });
      this.internalFrame2.setBorder((Border)null);
      this.internalFrame2.setName("internalFrame2");
      this.internalFrame2.setLayout(new BorderLayout(1, 1));
      this.scrollInput.setName("scrollInput");
      this.scrollInput.setPreferredSize(new Dimension(102, 557));
      this.FormInput.setBackground(new Color(255, 255, 255));
      this.FormInput.setBorder((Border)null);
      this.FormInput.setEnabled(false);
      this.FormInput.setName("FormInput");
      this.FormInput.setPreferredSize(new Dimension(870, 2400));
      this.FormInput.setLayout((LayoutManager)null);
      this.label14.setText("Dokter :");
      this.label14.setName("label14");
      this.label14.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label14);
      this.label14.setBounds(0, 40, 70, 23);
      this.KdDokter.setEditable(false);
      this.KdDokter.setName("KdDokter");
      this.KdDokter.setPreferredSize(new Dimension(80, 23));
      this.KdDokter.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KdDokterKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KdDokter);
      this.KdDokter.setBounds(74, 40, 90, 23);
      this.NmDokter.setEditable(false);
      this.NmDokter.setName("NmDokter");
      this.NmDokter.setPreferredSize(new Dimension(207, 23));
      this.FormInput.add(this.NmDokter);
      this.NmDokter.setBounds(166, 40, 180, 23);
      this.BtnDokter.setIcon(new ImageIcon(this.getClass().getResource("/picture/190.png")));
      this.BtnDokter.setMnemonic('2');
      this.BtnDokter.setToolTipText("Alt+2");
      this.BtnDokter.setName("BtnDokter");
      this.BtnDokter.setPreferredSize(new Dimension(28, 23));
      this.BtnDokter.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnDokterActionPerformed(evt);
         }
      });
      this.BtnDokter.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnDokterKeyPressed(evt);
         }
      });
      this.FormInput.add(this.BtnDokter);
      this.BtnDokter.setBounds(348, 40, 28, 23);
      this.jLabel8.setText("Tgl.Lahir :");
      this.jLabel8.setName("jLabel8");
      this.FormInput.add(this.jLabel8);
      this.jLabel8.setBounds(620, 10, 60, 23);
      this.TglLahir.setEditable(false);
      this.TglLahir.setHighlighter((Highlighter)null);
      this.TglLahir.setName("TglLahir");
      this.FormInput.add(this.TglLahir);
      this.TglLahir.setBounds(680, 10, 80, 23);
      this.Jk.setEditable(false);
      this.Jk.setHighlighter((Highlighter)null);
      this.Jk.setName("Jk");
      this.FormInput.add(this.Jk);
      this.Jk.setBounds(810, 10, 80, 23);
      this.jLabel10.setText("No.Rawat :");
      this.jLabel10.setName("jLabel10");
      this.FormInput.add(this.jLabel10);
      this.jLabel10.setBounds(0, 10, 70, 23);
      this.jLabel11.setText("J.K. :");
      this.jLabel11.setName("jLabel11");
      this.FormInput.add(this.jLabel11);
      this.jLabel11.setBounds(780, 10, 30, 23);
      this.Anamnesis.setModel(new DefaultComboBoxModel(new String[]{"Autoanamnesis", "Alloanamnesis"}));
      this.Anamnesis.setName("Anamnesis");
      this.Anamnesis.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.AnamnesisKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Anamnesis);
      this.Anamnesis.setBounds(644, 40, 128, 23);
      this.jLabel38.setText("Anamnesis :");
      this.jLabel38.setName("jLabel38");
      this.FormInput.add(this.jLabel38);
      this.jLabel38.setBounds(570, 40, 70, 23);
      this.Hubungan.setName("Hubungan");
      this.Hubungan.setPreferredSize(new Dimension(207, 23));
      this.Hubungan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.HubunganKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Hubungan);
      this.Hubungan.setBounds(774, 40, 80, 23);
      this.PanelWall.setBackground(new Color(29, 29, 29));
      this.PanelWall.setBackgroundImage(new ImageIcon(this.getClass().getResource("/picture/area_operasi.png")));
      this.PanelWall.setBackgroundImageType(9);
      this.PanelWall.setPreferredSize(new Dimension(200, 200));
      this.PanelWall.setRound(false);
      this.PanelWall.setWarna(new Color(110, 110, 110));
      this.PanelWall.setLayout((LayoutManager)null);
      this.FormInput.add(this.PanelWall);
      this.PanelWall.setBounds(10, 1610, 809, 700);
      this.label11.setText("Tanggal :");
      this.label11.setName("label11");
      this.label11.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label11);
      this.label11.setBounds(380, 40, 52, 23);
      this.TglAsuhan.setForeground(new Color(50, 70, 50));
      this.TglAsuhan.setModel(new DefaultComboBoxModel(new String[]{"23-01-2025 16:08:42"}));
      this.TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
      this.TglAsuhan.setName("TglAsuhan");
      this.TglAsuhan.setOpaque(false);
      this.TglAsuhan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TglAsuhanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TglAsuhan);
      this.TglAsuhan.setBounds(436, 40, 130, 23);
      this.BtnEdit2.setIcon(new ImageIcon(this.getClass().getResource("/picture/inventaris.png")));
      this.BtnEdit2.setMnemonic('G');
      this.BtnEdit2.setText("MARKING LOKALIS");
      this.BtnEdit2.setToolTipText("Alt+G");
      this.BtnEdit2.setName("BtnEdit2");
      this.BtnEdit2.setPreferredSize(new Dimension(100, 30));
      this.BtnEdit2.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnEdit2ActionPerformed(evt);
         }
      });
      this.BtnEdit2.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnEdit2KeyPressed(evt);
         }
      });
      this.FormInput.add(this.BtnEdit2);
      this.BtnEdit2.setBounds(30, 1580, 160, 30);
      this.Ruangan.setName("Ruangan");
      this.Ruangan.setPreferredSize(new Dimension(80, 23));
      this.Ruangan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.RuanganActionPerformed(evt);
         }
      });
      this.Ruangan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RuanganKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Ruangan);
      this.Ruangan.setBounds(80, 100, 280, 23);
      this.label17.setText("Perawat:");
      this.label17.setName("label17");
      this.label17.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label17);
      this.label17.setBounds(0, 70, 70, 23);
      this.KdPetugas.setEditable(false);
      this.KdPetugas.setName("KdPetugas");
      this.KdPetugas.setPreferredSize(new Dimension(80, 23));
      this.KdPetugas.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KdPetugasKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KdPetugas);
      this.KdPetugas.setBounds(80, 70, 90, 23);
      this.NmPetugas.setEditable(false);
      this.NmPetugas.setName("NmPetugas");
      this.NmPetugas.setPreferredSize(new Dimension(207, 23));
      this.FormInput.add(this.NmPetugas);
      this.NmPetugas.setBounds(170, 70, 180, 23);
      this.BtnPerawat.setIcon(new ImageIcon(this.getClass().getResource("/picture/190.png")));
      this.BtnPerawat.setMnemonic('2');
      this.BtnPerawat.setToolTipText("Alt+2");
      this.BtnPerawat.setName("BtnPerawat");
      this.BtnPerawat.setPreferredSize(new Dimension(28, 23));
      this.BtnPerawat.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnPerawatActionPerformed(evt);
         }
      });
      this.BtnPerawat.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnPerawatKeyPressed(evt);
         }
      });
      this.FormInput.add(this.BtnPerawat);
      this.BtnPerawat.setBounds(350, 70, 28, 23);
      this.label18.setText("Jenis Operasi:");
      this.label18.setName("label18");
      this.label18.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label18);
      this.label18.setBounds(380, 100, 70, 23);
      this.label19.setText("No Penandaan:");
      this.label19.setName("label19");
      this.label19.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label19);
      this.label19.setBounds(380, 70, 100, 23);
      this.No.setName("No");
      this.No.setPreferredSize(new Dimension(80, 23));
      this.No.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.NoActionPerformed(evt);
         }
      });
      this.No.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.NoKeyPressed(evt);
         }
      });
      this.FormInput.add(this.No);
      this.No.setBounds(490, 70, 240, 23);
      this.TNoRw.setHighlighter((Highlighter)null);
      this.TNoRw.setName("TNoRw");
      this.TNoRw.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TNoRwKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TNoRw);
      this.TNoRw.setBounds(79, 10, 141, 23);
      this.TNoRM.setEditable(false);
      this.TNoRM.setHighlighter((Highlighter)null);
      this.TNoRM.setName("TNoRM");
      this.TNoRM.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TNoRMKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TNoRM);
      this.TNoRM.setBounds(222, 10, 112, 23);
      this.TPasien.setEditable(false);
      this.TPasien.setHighlighter((Highlighter)null);
      this.TPasien.setName("TPasien");
      this.TPasien.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TPasienKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TPasien);
      this.TPasien.setBounds(336, 10, 285, 23);
      this.label20.setText("Riwayat Alergi Obat :");
      this.label20.setName("label20");
      this.label20.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label20);
      this.label20.setBounds(370, 170, 130, 23);
      this.scrollPane2.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
      this.scrollPane2.setName("scrollPane2");
      this.RiwayatPenyakitSekarang.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
      this.RiwayatPenyakitSekarang.setColumns(20);
      this.RiwayatPenyakitSekarang.setRows(5);
      this.RiwayatPenyakitSekarang.setName("RiwayatPenyakitSekarang");
      this.RiwayatPenyakitSekarang.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RiwayatPenyakitSekarangKeyPressed(evt);
         }
      });
      this.scrollPane2.setViewportView(this.RiwayatPenyakitSekarang);
      this.FormInput.add(this.scrollPane2);
      this.scrollPane2.setBounds(390, 300, 320, 70);
      this.label21.setText("Ruangan:");
      this.label21.setName("label21");
      this.label21.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label21);
      this.label21.setBounds(0, 100, 70, 23);
      this.label22.setText("Riwayat Penyakit Sekarang :");
      this.label22.setName("label22");
      this.label22.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label22);
      this.label22.setBounds(390, 280, 150, 23);
      this.Operasi.setName("Operasi");
      this.Operasi.setPreferredSize(new Dimension(80, 23));
      this.Operasi.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.OperasiActionPerformed(evt);
         }
      });
      this.Operasi.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.OperasiKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Operasi);
      this.Operasi.setBounds(460, 100, 270, 23);
      this.scrollPane3.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
      this.scrollPane3.setName("scrollPane3");
      this.KeluhanPasien.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
      this.KeluhanPasien.setColumns(20);
      this.KeluhanPasien.setRows(5);
      this.KeluhanPasien.setName("KeluhanPasien");
      this.KeluhanPasien.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KeluhanPasienKeyPressed(evt);
         }
      });
      this.scrollPane3.setViewportView(this.KeluhanPasien);
      this.FormInput.add(this.scrollPane3);
      this.scrollPane3.setBounds(30, 190, 320, 70);
      this.label23.setText("Keluhan Pasien :");
      this.label23.setName("label23");
      this.label23.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label23);
      this.label23.setBounds(10, 170, 100, 23);
      this.scrollPane4.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
      this.scrollPane4.setName("scrollPane4");
      this.RiwayatAlergiObat.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
      this.RiwayatAlergiObat.setColumns(20);
      this.RiwayatAlergiObat.setRows(5);
      this.RiwayatAlergiObat.setName("RiwayatAlergiObat");
      this.RiwayatAlergiObat.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RiwayatAlergiObatKeyPressed(evt);
         }
      });
      this.scrollPane4.setViewportView(this.RiwayatAlergiObat);
      this.FormInput.add(this.scrollPane4);
      this.scrollPane4.setBounds(390, 190, 320, 70);
      this.scrollPane5.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
      this.scrollPane5.setName("scrollPane5");
      this.RiwayatPenyakitDahulu.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
      this.RiwayatPenyakitDahulu.setColumns(20);
      this.RiwayatPenyakitDahulu.setRows(5);
      this.RiwayatPenyakitDahulu.setName("RiwayatPenyakitDahulu");
      this.RiwayatPenyakitDahulu.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RiwayatPenyakitDahuluKeyPressed(evt);
         }
      });
      this.scrollPane5.setViewportView(this.RiwayatPenyakitDahulu);
      this.FormInput.add(this.scrollPane5);
      this.scrollPane5.setBounds(30, 300, 320, 70);
      this.label24.setText("Nyeri :");
      this.label24.setName("label24");
      this.label24.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label24);
      this.label24.setBounds(30, 570, 110, 23);
      this.label25.setText("Anamnesa Pasien");
      this.label25.setFont(new Font("Tahoma", 1, 14));
      this.label25.setName("label25");
      this.label25.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label25);
      this.label25.setBounds(0, 140, 160, 23);
      this.TD.setFocusTraversalPolicyProvider(true);
      this.TD.setName("TD");
      this.TD.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TDKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TD);
      this.TD.setBounds(60, 460, 60, 23);
      this.jLabel23.setHorizontalAlignment(2);
      this.jLabel23.setText("mmHg");
      this.jLabel23.setName("jLabel23");
      this.FormInput.add(this.jLabel23);
      this.jLabel23.setBounds(130, 460, 50, 23);
      this.jLabel17.setText("Nadi :");
      this.jLabel17.setName("jLabel17");
      this.FormInput.add(this.jLabel17);
      this.jLabel17.setBounds(200, 460, 40, 23);
      this.Nadi.setFocusTraversalPolicyProvider(true);
      this.Nadi.setName("Nadi");
      this.Nadi.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.NadiKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Nadi);
      this.Nadi.setBounds(240, 460, 60, 23);
      this.jLabel16.setHorizontalAlignment(2);
      this.jLabel16.setText("x/menit");
      this.jLabel16.setName("jLabel16");
      this.FormInput.add(this.jLabel16);
      this.jLabel16.setBounds(300, 460, 50, 23);
      this.jLabel26.setText("RR :");
      this.jLabel26.setName("jLabel26");
      this.FormInput.add(this.jLabel26);
      this.jLabel26.setBounds(370, 460, 40, 23);
      this.RR.setFocusTraversalPolicyProvider(true);
      this.RR.setName("RR");
      this.RR.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RRKeyPressed(evt);
         }
      });
      this.FormInput.add(this.RR);
      this.RR.setBounds(410, 460, 60, 23);
      this.jLabel25.setHorizontalAlignment(2);
      this.jLabel25.setText("x/menit");
      this.jLabel25.setName("jLabel25");
      this.FormInput.add(this.jLabel25);
      this.jLabel25.setBounds(480, 460, 50, 23);
      this.jLabel18.setText("Suhu :");
      this.jLabel18.setName("jLabel18");
      this.FormInput.add(this.jLabel18);
      this.jLabel18.setBounds(560, 460, 40, 23);
      this.Suhu.setFocusTraversalPolicyProvider(true);
      this.Suhu.setName("Suhu");
      this.Suhu.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SuhuKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Suhu);
      this.Suhu.setBounds(600, 460, 60, 23);
      this.jLabel20.setHorizontalAlignment(2);
      this.jLabel20.setText("°C");
      this.jLabel20.setName("jLabel20");
      this.FormInput.add(this.jLabel20);
      this.jLabel20.setBounds(660, 460, 30, 23);
      this.jLabel28.setText("GCS(E,V,M) :");
      this.jLabel28.setName("jLabel28");
      this.FormInput.add(this.jLabel28);
      this.jLabel28.setBounds(690, 460, 90, 23);
      this.GCS.setFocusTraversalPolicyProvider(true);
      this.GCS.setName("GCS");
      this.GCS.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.GCSKeyPressed(evt);
         }
      });
      this.FormInput.add(this.GCS);
      this.GCS.setBounds(780, 460, 60, 23);
      this.PanelWall1.setBackground(new Color(29, 29, 29));
      this.PanelWall1.setBackgroundImage(new ImageIcon(this.getClass().getResource("/picture/nyeri.png")));
      this.PanelWall1.setBackgroundImageType(9);
      this.PanelWall1.setPreferredSize(new Dimension(200, 200));
      this.PanelWall1.setRound(false);
      this.PanelWall1.setWarna(new Color(110, 110, 110));
      this.PanelWall1.setLayout((LayoutManager)null);
      this.FormInput.add(this.PanelWall1);
      this.PanelWall1.setBounds(150, 580, 320, 130);
      this.SistemPernafasan.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.SistemPernafasan.setName("SistemPernafasan");
      this.SistemPernafasan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SistemPernafasanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.SistemPernafasan);
      this.SistemPernafasan.setBounds(150, 720, 110, 23);
      this.jLabel24.setText("TD :");
      this.jLabel24.setName("jLabel24");
      this.FormInput.add(this.jLabel24);
      this.jLabel24.setBounds(40, 460, 20, 23);
      this.jLabel85.setHorizontalAlignment(0);
      this.jLabel85.setText("Skala Nyeri");
      this.jLabel85.setName("jLabel85");
      this.FormInput.add(this.jLabel85);
      this.jLabel85.setBounds(480, 610, 60, 23);
      this.SkalaNyeri.setModel(new DefaultComboBoxModel(new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}));
      this.SkalaNyeri.setName("SkalaNyeri");
      this.SkalaNyeri.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SkalaNyeriKeyPressed(evt);
         }
      });
      this.FormInput.add(this.SkalaNyeri);
      this.SkalaNyeri.setBounds(540, 610, 70, 23);
      this.label26.setText("Riwayat Penyakit Terdahulu :");
      this.label26.setName("label26");
      this.label26.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label26);
      this.label26.setBounds(20, 280, 150, 23);
      this.Nyeri.setModel(new DefaultComboBoxModel(new String[]{"Tidak Ada Nyeri", "Nyeri Akut", "Nyeri Kronis"}));
      this.Nyeri.setName("Nyeri");
      this.Nyeri.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.NyeriKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Nyeri);
      this.Nyeri.setBounds(480, 580, 130, 23);
      this.KetPernafasan.setName("KetPernafasan");
      this.KetPernafasan.setPreferredSize(new Dimension(80, 23));
      this.KetPernafasan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetPernafasanActionPerformed(evt);
         }
      });
      this.KetPernafasan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetPernafasanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetPernafasan);
      this.KetPernafasan.setBounds(270, 720, 240, 23);
      this.label27.setText("Sistem Sirkulasi :");
      this.label27.setName("label27");
      this.label27.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label27);
      this.label27.setBounds(30, 750, 110, 23);
      this.Sirkulasi.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Sirkulasi.setName("Sirkulasi");
      this.Sirkulasi.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SirkulasiKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Sirkulasi);
      this.Sirkulasi.setBounds(150, 750, 110, 23);
      this.KetSirkulasi.setName("KetSirkulasi");
      this.KetSirkulasi.setPreferredSize(new Dimension(80, 23));
      this.KetSirkulasi.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetSirkulasiActionPerformed(evt);
         }
      });
      this.KetSirkulasi.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetSirkulasiKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetSirkulasi);
      this.KetSirkulasi.setBounds(270, 750, 240, 23);
      this.jLabel53.setHorizontalAlignment(2);
      this.jLabel53.setText("II. Gizi :");
      this.jLabel53.setName("jLabel53");
      this.FormInput.add(this.jLabel53);
      this.jLabel53.setBounds(40, 500, 180, 23);
      this.jLabel54.setHorizontalAlignment(2);
      this.jLabel54.setText("I. Tanda Tanda Vital :");
      this.jLabel54.setName("jLabel54");
      this.FormInput.add(this.jLabel54);
      this.jLabel54.setBounds(40, 430, 180, 23);
      this.jLabel12.setText("BB :");
      this.jLabel12.setName("jLabel12");
      this.FormInput.add(this.jLabel12);
      this.jLabel12.setBounds(40, 530, 20, 23);
      this.BB.setFocusTraversalPolicyProvider(true);
      this.BB.setName("BB");
      this.BB.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BBKeyPressed(evt);
         }
      });
      this.FormInput.add(this.BB);
      this.BB.setBounds(70, 530, 60, 23);
      this.jLabel13.setHorizontalAlignment(2);
      this.jLabel13.setText("Kg");
      this.jLabel13.setName("jLabel13");
      this.FormInput.add(this.jLabel13);
      this.jLabel13.setBounds(130, 530, 30, 23);
      this.jLabel15.setText("TB :");
      this.jLabel15.setName("jLabel15");
      this.FormInput.add(this.jLabel15);
      this.jLabel15.setBounds(200, 530, 40, 23);
      this.TB.setFocusTraversalPolicyProvider(true);
      this.TB.setName("TB");
      this.TB.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TBKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TB);
      this.TB.setBounds(240, 530, 60, 23);
      this.jLabel27.setHorizontalAlignment(2);
      this.jLabel27.setText(" cm");
      this.jLabel27.setName("jLabel27");
      this.FormInput.add(this.jLabel27);
      this.jLabel27.setBounds(310, 530, 30, 23);
      this.jLabel14.setText("Status Nutrisi :");
      this.jLabel14.setName("jLabel14");
      this.FormInput.add(this.jLabel14);
      this.jLabel14.setBounds(350, 530, 80, 23);
      this.StatusNutrisi.setName("StatusNutrisi");
      this.StatusNutrisi.setPreferredSize(new Dimension(80, 23));
      this.StatusNutrisi.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.StatusNutrisiActionPerformed(evt);
         }
      });
      this.StatusNutrisi.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.StatusNutrisiKeyPressed(evt);
         }
      });
      this.FormInput.add(this.StatusNutrisi);
      this.StatusNutrisi.setBounds(430, 530, 230, 23);
      this.label28.setText("Sistem Pernafasan :");
      this.label28.setName("label28");
      this.label28.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label28);
      this.label28.setBounds(30, 720, 110, 23);
      this.label29.setText("Sistem Saraf :");
      this.label29.setName("label29");
      this.label29.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label29);
      this.label29.setBounds(30, 780, 110, 23);
      this.Saraf.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Saraf.setName("Saraf");
      this.Saraf.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SarafKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Saraf);
      this.Saraf.setBounds(150, 780, 110, 23);
      this.KetSaraf.setName("KetSaraf");
      this.KetSaraf.setPreferredSize(new Dimension(80, 23));
      this.KetSaraf.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetSarafActionPerformed(evt);
         }
      });
      this.KetSaraf.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetSarafKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetSaraf);
      this.KetSaraf.setBounds(270, 780, 240, 23);
      this.label30.setText("Sistem Perkemihan :");
      this.label30.setName("label30");
      this.label30.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label30);
      this.label30.setBounds(30, 810, 110, 23);
      this.Perkemihan.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Perkemihan.setName("Perkemihan");
      this.Perkemihan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.PerkemihanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Perkemihan);
      this.Perkemihan.setBounds(150, 810, 110, 23);
      this.KetPerkemihan.setName("KetPerkemihan");
      this.KetPerkemihan.setPreferredSize(new Dimension(80, 23));
      this.KetPerkemihan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetPerkemihanActionPerformed(evt);
         }
      });
      this.KetPerkemihan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetPerkemihanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetPerkemihan);
      this.KetPerkemihan.setBounds(270, 810, 240, 23);
      this.label31.setText("Sistem Pencernaan :");
      this.label31.setName("label31");
      this.label31.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label31);
      this.label31.setBounds(30, 840, 110, 23);
      this.Pencernaan.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Pencernaan.setName("Pencernaan");
      this.Pencernaan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.PencernaanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Pencernaan);
      this.Pencernaan.setBounds(150, 840, 110, 23);
      this.KetPencernaan.setName("KetPencernaan");
      this.KetPencernaan.setPreferredSize(new Dimension(80, 23));
      this.KetPencernaan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetPencernaanActionPerformed(evt);
         }
      });
      this.KetPencernaan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetPencernaanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetPencernaan);
      this.KetPencernaan.setBounds(270, 840, 240, 23);
      this.label32.setText("Sistem Intequment :");
      this.label32.setName("label32");
      this.label32.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label32);
      this.label32.setBounds(30, 870, 110, 23);
      this.Intequment.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Intequment.setName("Intequment");
      this.Intequment.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.IntequmentKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Intequment);
      this.Intequment.setBounds(150, 870, 110, 23);
      this.KetIntequment.setName("KetIntequment");
      this.KetIntequment.setPreferredSize(new Dimension(80, 23));
      this.KetIntequment.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetIntequmentActionPerformed(evt);
         }
      });
      this.KetIntequment.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetIntequmentKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetIntequment);
      this.KetIntequment.setBounds(270, 870, 240, 23);
      this.label16.setText("FORMULIR PENANDAAN LOKASI OPERASI");
      this.label16.setFont(new Font("Tahoma", 1, 14));
      this.label16.setName("label16");
      this.label16.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label16);
      this.label16.setBounds(10, 1540, 320, 23);
      this.label33.setText("Pemeriksaan Fisik");
      this.label33.setFont(new Font("Tahoma", 1, 14));
      this.label33.setName("label33");
      this.label33.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label33);
      this.label33.setBounds(0, 400, 160, 23);
      this.label34.setText("ECG :");
      this.label34.setName("label34");
      this.label34.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label34);
      this.label34.setBounds(30, 940, 110, 23);
      this.Ecg.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Ecg.setName("Ecg");
      this.Ecg.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.EcgKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Ecg);
      this.Ecg.setBounds(150, 940, 110, 23);
      this.KetEcg.setName("KetEcg");
      this.KetEcg.setPreferredSize(new Dimension(80, 23));
      this.KetEcg.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetEcgActionPerformed(evt);
         }
      });
      this.KetEcg.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetEcgKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetEcg);
      this.KetEcg.setBounds(270, 940, 240, 23);
      this.label35.setText("Laboratorium :");
      this.label35.setName("label35");
      this.label35.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label35);
      this.label35.setBounds(30, 970, 110, 23);
      this.Laboratorium.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Laboratorium.setName("Laboratorium");
      this.Laboratorium.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.LaboratoriumKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Laboratorium);
      this.Laboratorium.setBounds(150, 970, 110, 23);
      this.KetLaboratorium.setName("KetLaboratorium");
      this.KetLaboratorium.setPreferredSize(new Dimension(80, 23));
      this.KetLaboratorium.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetLaboratoriumActionPerformed(evt);
         }
      });
      this.KetLaboratorium.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetLaboratoriumKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetLaboratorium);
      this.KetLaboratorium.setBounds(270, 970, 240, 23);
      this.label36.setText("Biopsy :");
      this.label36.setName("label36");
      this.label36.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label36);
      this.label36.setBounds(30, 1000, 110, 23);
      this.Biopsy.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Biopsy.setName("Biopsy");
      this.Biopsy.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BiopsyKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Biopsy);
      this.Biopsy.setBounds(150, 1000, 110, 23);
      this.KetBiopsy.setName("KetBiopsy");
      this.KetBiopsy.setPreferredSize(new Dimension(80, 23));
      this.KetBiopsy.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetBiopsyActionPerformed(evt);
         }
      });
      this.KetBiopsy.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetBiopsyKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetBiopsy);
      this.KetBiopsy.setBounds(270, 1000, 240, 23);
      this.label37.setText("Rontgen :");
      this.label37.setName("label37");
      this.label37.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label37);
      this.label37.setBounds(30, 1030, 110, 23);
      this.Rontgen.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Rontgen.setName("Rontgen");
      this.Rontgen.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.RontgenKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Rontgen);
      this.Rontgen.setBounds(150, 1030, 110, 23);
      this.KetRontgen.setName("KetRontgen");
      this.KetRontgen.setPreferredSize(new Dimension(80, 23));
      this.KetRontgen.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetRontgenActionPerformed(evt);
         }
      });
      this.KetRontgen.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetRontgenKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetRontgen);
      this.KetRontgen.setBounds(270, 1030, 240, 23);
      this.label38.setText("CT-Sc :");
      this.label38.setName("label38");
      this.label38.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label38);
      this.label38.setBounds(30, 1060, 110, 23);
      this.CtScan.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.CtScan.setName("CtScan");
      this.CtScan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.CtScanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.CtScan);
      this.CtScan.setBounds(150, 1060, 110, 23);
      this.KetCtScan.setName("KetCtScan");
      this.KetCtScan.setPreferredSize(new Dimension(80, 23));
      this.KetCtScan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetCtScanActionPerformed(evt);
         }
      });
      this.KetCtScan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetCtScanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetCtScan);
      this.KetCtScan.setBounds(270, 1060, 240, 23);
      this.label39.setText("USG :");
      this.label39.setName("label39");
      this.label39.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label39);
      this.label39.setBounds(30, 1090, 110, 23);
      this.USG.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.USG.setName("USG");
      this.USG.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.USGKeyPressed(evt);
         }
      });
      this.FormInput.add(this.USG);
      this.USG.setBounds(150, 1090, 110, 23);
      this.KetUSG.setName("KetUSG");
      this.KetUSG.setPreferredSize(new Dimension(80, 23));
      this.KetUSG.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetUSGActionPerformed(evt);
         }
      });
      this.KetUSG.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetUSGKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetUSG);
      this.KetUSG.setBounds(270, 1090, 240, 23);
      this.Lain.setModel(new DefaultComboBoxModel(new String[]{"Normal", "Ada Kelainan"}));
      this.Lain.setName("Lain");
      this.Lain.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.LainKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Lain);
      this.Lain.setBounds(150, 1120, 110, 23);
      this.KetLain.setName("KetLain");
      this.KetLain.setPreferredSize(new Dimension(80, 23));
      this.KetLain.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KetLainActionPerformed(evt);
         }
      });
      this.KetLain.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KetLainKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KetLain);
      this.KetLain.setBounds(270, 1120, 240, 23);
      this.label41.setText("Pemeriksaan Penunjang");
      this.label41.setFont(new Font("Tahoma", 1, 14));
      this.label41.setName("label41");
      this.label41.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label41);
      this.label41.setBounds(0, 910, 190, 23);
      this.label42.setText("Lain-lain :");
      this.label42.setName("label42");
      this.label42.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label42);
      this.label42.setBounds(30, 1120, 110, 23);
      this.KesimpulanAssesment.setName("KesimpulanAssesment");
      this.KesimpulanAssesment.setPreferredSize(new Dimension(80, 23));
      this.KesimpulanAssesment.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.KesimpulanAssesmentActionPerformed(evt);
         }
      });
      this.KesimpulanAssesment.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.KesimpulanAssesmentKeyPressed(evt);
         }
      });
      this.FormInput.add(this.KesimpulanAssesment);
      this.KesimpulanAssesment.setBounds(170, 1200, 400, 23);
      this.label43.setText("Kesimpulan hasil assessment :");
      this.label43.setName("label43");
      this.label43.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label43);
      this.label43.setBounds(0, 1200, 160, 23);
      this.label44.setText("Diagnosa medis pra bedah :");
      this.label44.setName("label44");
      this.label44.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label44);
      this.label44.setBounds(0, 1230, 160, 23);
      this.DiagnosaPraBedah.setName("DiagnosaPraBedah");
      this.DiagnosaPraBedah.setPreferredSize(new Dimension(80, 23));
      this.DiagnosaPraBedah.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.DiagnosaPraBedahActionPerformed(evt);
         }
      });
      this.DiagnosaPraBedah.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.DiagnosaPraBedahKeyPressed(evt);
         }
      });
      this.FormInput.add(this.DiagnosaPraBedah);
      this.DiagnosaPraBedah.setBounds(170, 1230, 400, 23);
      this.label45.setText("Anallsa Data");
      this.label45.setFont(new Font("Tahoma", 1, 14));
      this.label45.setName("label45");
      this.label45.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label45);
      this.label45.setBounds(0, 1160, 190, 23);
      this.label46.setText("Jenis tindakan :");
      this.label46.setName("label46");
      this.label46.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label46);
      this.label46.setBounds(0, 1310, 190, 23);
      this.JenisTindakan.setName("JenisTindakan");
      this.JenisTindakan.setPreferredSize(new Dimension(80, 23));
      this.JenisTindakan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.JenisTindakanActionPerformed(evt);
         }
      });
      this.JenisTindakan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.JenisTindakanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.JenisTindakan);
      this.JenisTindakan.setBounds(200, 1310, 400, 23);
      this.label47.setText("Tanggal tindakan :");
      this.label47.setName("label47");
      this.label47.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label47);
      this.label47.setBounds(0, 1340, 190, 23);
      this.TglTindakan.setModel(new DefaultComboBoxModel(new String[]{"23-01-2025"}));
      this.TglTindakan.setDisplayFormat("dd-MM-yyyy");
      this.TglTindakan.setName("TglTindakan");
      this.TglTindakan.setOpaque(false);
      this.TglTindakan.addItemListener(new ItemListener() {
         public void itemStateChanged(ItemEvent evt) {
            RMPenandaanAreaOperasi.this.TglTindakanItemStateChanged(evt);
         }
      });
      this.TglTindakan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TglTindakanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TglTindakan);
      this.TglTindakan.setBounds(200, 1340, 110, 23);
      this.label48.setText("Tempat dilaksanakannya tindakan :");
      this.label48.setName("label48");
      this.label48.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label48);
      this.label48.setBounds(0, 1370, 190, 23);
      this.TempatTindakan.setName("TempatTindakan");
      this.TempatTindakan.setPreferredSize(new Dimension(80, 23));
      this.TempatTindakan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.TempatTindakanActionPerformed(evt);
         }
      });
      this.TempatTindakan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TempatTindakanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.TempatTindakan);
      this.TempatTindakan.setBounds(200, 1370, 400, 23);
      this.label40.setText("Rencana Tindak Lanjut");
      this.label40.setFont(new Font("Tahoma", 1, 14));
      this.label40.setName("label40");
      this.label40.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label40);
      this.label40.setBounds(0, 1280, 190, 23);
      this.label49.setText("Kasus Gawat Darurat :");
      this.label49.setName("label49");
      this.label49.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label49);
      this.label49.setBounds(20, 1440, 110, 23);
      this.GawatDarurat.setModel(new DefaultComboBoxModel(new String[]{"Tidak", "Ya"}));
      this.GawatDarurat.setName("GawatDarurat");
      this.GawatDarurat.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.GawatDaruratKeyPressed(evt);
         }
      });
      this.FormInput.add(this.GawatDarurat);
      this.GawatDarurat.setBounds(140, 1440, 110, 23);
      this.label50.setText("Persetujuan :");
      this.label50.setName("label50");
      this.label50.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label50);
      this.label50.setBounds(20, 1470, 110, 23);
      this.Persetujuan.setModel(new DefaultComboBoxModel(new String[]{"Setuju", "Menolak"}));
      this.Persetujuan.setName("Persetujuan");
      this.Persetujuan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.PersetujuanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Persetujuan);
      this.Persetujuan.setBounds(140, 1470, 110, 23);
      this.label51.setText("Oleh :");
      this.label51.setName("label51");
      this.label51.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label51);
      this.label51.setBounds(290, 1470, 50, 23);
      this.Oleh.setModel(new DefaultComboBoxModel(new String[]{"Pasien", "Keluarga PJ"}));
      this.Oleh.setName("Oleh");
      this.Oleh.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.OlehActionPerformed(evt);
         }
      });
      this.Oleh.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.OlehKeyPressed(evt);
         }
      });
      this.FormInput.add(this.Oleh);
      this.Oleh.setBounds(350, 1470, 110, 23);
      this.label52.setText("Surat Penolakan :");
      this.label52.setName("label52");
      this.label52.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label52);
      this.label52.setBounds(20, 1500, 110, 23);
      this.label53.setText("Persiapan Pelaksanaan Pra Bedah");
      this.label53.setFont(new Font("Tahoma", 1, 14));
      this.label53.setName("label53");
      this.label53.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label53);
      this.label53.setBounds(0, 1410, 260, 23);
      this.SuratPenolakan.setModel(new DefaultComboBoxModel(new String[]{"-", "Ada", "Belum"}));
      this.SuratPenolakan.setName("SuratPenolakan");
      this.SuratPenolakan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.SuratPenolakanKeyPressed(evt);
         }
      });
      this.FormInput.add(this.SuratPenolakan);
      this.SuratPenolakan.setBounds(140, 1500, 110, 23);
      this.label54.setText("Nama PJ :");
      this.label54.setName("label54");
      this.label54.setPreferredSize(new Dimension(70, 23));
      this.FormInput.add(this.label54);
      this.label54.setBounds(260, 1500, 80, 23);
      this.namaPj.setName("namaPj");
      this.namaPj.setPreferredSize(new Dimension(80, 23));
      this.namaPj.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.namaPjActionPerformed(evt);
         }
      });
      this.namaPj.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.namaPjKeyPressed(evt);
         }
      });
      this.FormInput.add(this.namaPj);
      this.namaPj.setBounds(350, 1500, 290, 23);
      this.scrollInput.setViewportView(this.FormInput);
      this.internalFrame2.add(this.scrollInput, "Center");
      this.TabRawat.addTab("Input Penilaian", this.internalFrame2);
      this.internalFrame3.setBorder((Border)null);
      this.internalFrame3.setName("internalFrame3");
      this.internalFrame3.setLayout(new BorderLayout(1, 1));
      this.Scroll.setName("Scroll");
      this.Scroll.setOpaque(true);
      this.Scroll.setPreferredSize(new Dimension(452, 200));
      this.tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
      this.tbObat.setComponentPopupMenu(this.jPopupMenu1);
      this.tbObat.setName("tbObat");
      this.tbObat.addMouseListener(new MouseAdapter() {
         public void mouseClicked(MouseEvent evt) {
            RMPenandaanAreaOperasi.this.tbObatMouseClicked(evt);
         }
      });
      this.tbObat.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.tbObatKeyPressed(evt);
         }
      });
      this.Scroll.setViewportView(this.tbObat);
      this.internalFrame3.add(this.Scroll, "Center");
      this.panelGlass9.setName("panelGlass9");
      this.panelGlass9.setPreferredSize(new Dimension(44, 44));
      this.panelGlass9.setLayout(new FlowLayout(0, 5, 9));
      this.jLabel19.setText("Tgl.Asuhan :");
      this.jLabel19.setName("jLabel19");
      this.jLabel19.setPreferredSize(new Dimension(70, 23));
      this.panelGlass9.add(this.jLabel19);
      this.DTPCari1.setForeground(new Color(50, 70, 50));
      this.DTPCari1.setModel(new DefaultComboBoxModel(new String[]{"23-01-2025"}));
      this.DTPCari1.setDisplayFormat("dd-MM-yyyy");
      this.DTPCari1.setName("DTPCari1");
      this.DTPCari1.setOpaque(false);
      this.DTPCari1.setPreferredSize(new Dimension(90, 23));
      this.panelGlass9.add(this.DTPCari1);
      this.jLabel21.setHorizontalAlignment(0);
      this.jLabel21.setText("s.d.");
      this.jLabel21.setName("jLabel21");
      this.jLabel21.setPreferredSize(new Dimension(23, 23));
      this.panelGlass9.add(this.jLabel21);
      this.DTPCari2.setForeground(new Color(50, 70, 50));
      this.DTPCari2.setModel(new DefaultComboBoxModel(new String[]{"23-01-2025"}));
      this.DTPCari2.setDisplayFormat("dd-MM-yyyy");
      this.DTPCari2.setName("DTPCari2");
      this.DTPCari2.setOpaque(false);
      this.DTPCari2.setPreferredSize(new Dimension(90, 23));
      this.panelGlass9.add(this.DTPCari2);
      this.jLabel6.setText("Key Word :");
      this.jLabel6.setName("jLabel6");
      this.jLabel6.setPreferredSize(new Dimension(80, 23));
      this.panelGlass9.add(this.jLabel6);
      this.TCari.setName("TCari");
      this.TCari.setPreferredSize(new Dimension(195, 23));
      this.TCari.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.TCariKeyPressed(evt);
         }
      });
      this.panelGlass9.add(this.TCari);
      this.BtnCari.setIcon(new ImageIcon(this.getClass().getResource("/picture/accept.png")));
      this.BtnCari.setMnemonic('3');
      this.BtnCari.setToolTipText("Alt+3");
      this.BtnCari.setName("BtnCari");
      this.BtnCari.setPreferredSize(new Dimension(28, 23));
      this.BtnCari.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnCariActionPerformed(evt);
         }
      });
      this.BtnCari.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            RMPenandaanAreaOperasi.this.BtnCariKeyPressed(evt);
         }
      });
      this.panelGlass9.add(this.BtnCari);
      this.jLabel7.setText("Record :");
      this.jLabel7.setName("jLabel7");
      this.jLabel7.setPreferredSize(new Dimension(60, 23));
      this.panelGlass9.add(this.jLabel7);
      this.LCount.setHorizontalAlignment(2);
      this.LCount.setText("0");
      this.LCount.setName("LCount");
      this.LCount.setPreferredSize(new Dimension(70, 23));
      this.panelGlass9.add(this.LCount);
      this.internalFrame3.add(this.panelGlass9, "Last");
      this.PanelAccor.setBackground(new Color(255, 255, 255));
      this.PanelAccor.setName("PanelAccor");
      this.PanelAccor.setPreferredSize(new Dimension(430, 43));
      this.PanelAccor.setLayout(new BorderLayout(1, 1));
      this.ChkAccor.setBackground(new Color(255, 250, 250));
      this.ChkAccor.setIcon(new ImageIcon(this.getClass().getResource("/picture/kiri.png")));
      this.ChkAccor.setSelected(true);
      this.ChkAccor.setFocusable(false);
      this.ChkAccor.setHorizontalAlignment(0);
      this.ChkAccor.setHorizontalTextPosition(0);
      this.ChkAccor.setName("ChkAccor");
      this.ChkAccor.setPreferredSize(new Dimension(15, 20));
      this.ChkAccor.setRolloverIcon(new ImageIcon(this.getClass().getResource("/picture/kiri.png")));
      this.ChkAccor.setRolloverSelectedIcon(new ImageIcon(this.getClass().getResource("/picture/kanan.png")));
      this.ChkAccor.setSelectedIcon(new ImageIcon(this.getClass().getResource("/picture/kanan.png")));
      this.ChkAccor.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.ChkAccorActionPerformed(evt);
         }
      });
      this.PanelAccor.add(this.ChkAccor, "West");
      this.FormPhoto.setBackground(new Color(255, 255, 255));
      this.FormPhoto.setBorder((Border)null);
      this.FormPhoto.setName("FormPhoto");
      this.FormPhoto.setPreferredSize(new Dimension(115, 73));
      this.FormPhoto.setLayout(new BorderLayout());
      this.FormPass3.setBackground(new Color(255, 255, 255));
      this.FormPass3.setBorder((Border)null);
      this.FormPass3.setName("FormPass3");
      this.FormPass3.setPreferredSize(new Dimension(115, 40));
      this.btnAmbil.setIcon(new ImageIcon(this.getClass().getResource("/picture/plus_16.png")));
      this.btnAmbil.setMnemonic('U');
      this.btnAmbil.setText("Ambil");
      this.btnAmbil.setToolTipText("Alt+U");
      this.btnAmbil.setName("btnAmbil");
      this.btnAmbil.setPreferredSize(new Dimension(100, 30));
      this.btnAmbil.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.btnAmbilActionPerformed(evt);
         }
      });
      this.FormPass3.add(this.btnAmbil);
      this.BtnRefreshPhoto1.setIcon(new ImageIcon(this.getClass().getResource("/picture/refresh.png")));
      this.BtnRefreshPhoto1.setMnemonic('U');
      this.BtnRefreshPhoto1.setText("Refresh");
      this.BtnRefreshPhoto1.setToolTipText("Alt+U");
      this.BtnRefreshPhoto1.setName("BtnRefreshPhoto1");
      this.BtnRefreshPhoto1.setPreferredSize(new Dimension(100, 30));
      this.BtnRefreshPhoto1.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnRefreshPhoto1ActionPerformed(evt);
         }
      });
      this.FormPass3.add(this.BtnRefreshPhoto1);
      this.BtnPrint1.setIcon(new ImageIcon(this.getClass().getResource("/picture/item (copy).png")));
      this.BtnPrint1.setMnemonic('T');
      this.BtnPrint1.setText("Surat");
      this.BtnPrint1.setToolTipText("Alt+T");
      this.BtnPrint1.setName("BtnPrint1");
      this.BtnPrint1.setPreferredSize(new Dimension(100, 30));
      this.BtnPrint1.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            RMPenandaanAreaOperasi.this.BtnPrint1ActionPerformed(evt);
         }
      });
      this.FormPass3.add(this.BtnPrint1);
      this.FormPhoto.add(this.FormPass3, "Last");
      this.TabData.setBackground(new Color(254, 255, 254));
      this.TabData.setForeground(new Color(50, 50, 50));
      this.TabData.setFont(new Font("Tahoma", 0, 11));
      this.TabData.setName("TabData");
      this.TabData.addMouseListener(new MouseAdapter() {
         public void mouseClicked(MouseEvent evt) {
            RMPenandaanAreaOperasi.this.TabDataMouseClicked(evt);
         }
      });
      this.Scroll5.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255)));
      this.Scroll5.setName("Scroll5");
      this.Scroll5.setOpaque(true);
      this.Scroll5.setPreferredSize(new Dimension(200, 200));
      this.LoadHTML2.setBorder((Border)null);
      this.LoadHTML2.setName("LoadHTML2");
      this.Scroll5.setViewportView(this.LoadHTML2);
      this.TabData.addTab("Tanda Tangan Pembuat Pernyataan", this.Scroll5);
      this.FormPhoto.add(this.TabData, "Center");
      this.PanelAccor.add(this.FormPhoto, "Center");
      this.internalFrame3.add(this.PanelAccor, "East");
      this.TabRawat.addTab("Data Penilaian", this.internalFrame3);
      this.internalFrame1.add(this.TabRawat, "Center");
      this.getContentPane().add(this.internalFrame1, "Center");
      this.pack();
   }

   private void BtnSimpanActionPerformed(ActionEvent evt) {
      if (this.TNoRM.getText().trim().equals("")) {
         this.Valid.textKosong(this.TNoRw, "Nama Pasien");
      } else if (this.NmDokter.getText().trim().equals("")) {
         this.Valid.textKosong(this.BtnDokter, "Dokter");
      } else if (this.Ruangan.getText().trim().equals("")) {
         this.Valid.textKosong(this.Ruangan, "Ruangan");
      } else if (this.Operasi.getText().trim().equals("")) {
         this.Valid.textKosong(this.Operasi, "Operasi");
      } else if (this.Sequel.menyimpantf("penandaan_area_operasi", "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?", "No.Rawat", 59, new String[]{this.TNoRw.getText(), this.Valid.SetTgl(this.TglAsuhan.getSelectedItem() + "") + " " + this.TglAsuhan.getSelectedItem().toString().substring(11, 19), this.KdDokter.getText(), this.Anamnesis.getSelectedItem().toString(), this.Hubungan.getText(), this.Ruangan.getText(), this.Operasi.getText(), this.KdPetugas.getText(), this.No.getText(), this.KeluhanPasien.getText(), this.RiwayatAlergiObat.getText(), this.RiwayatPenyakitDahulu.getText(), this.RiwayatPenyakitSekarang.getText(), this.TD.getText(), this.Nadi.getText(), this.RR.getText(), this.Suhu.getText(), this.GCS.getText(), this.BB.getText(), this.TB.getText(), this.StatusNutrisi.getText(), this.Nyeri.getSelectedItem().toString(), this.SkalaNyeri.getSelectedItem().toString(), this.SistemPernafasan.getSelectedItem().toString(), this.KetPernafasan.getText(), this.Sirkulasi.getSelectedItem().toString(), this.KetSirkulasi.getText(), this.Saraf.getSelectedItem().toString(), this.KetSaraf.getText(), this.Perkemihan.getSelectedItem().toString(), this.KetPerkemihan.getText(), this.Pencernaan.getSelectedItem().toString(), this.KetPencernaan.getText(), this.Intequment.getSelectedItem().toString(), this.KetIntequment.getText(), this.Ecg.getSelectedItem().toString(), this.KetEcg.getText(), this.Laboratorium.getSelectedItem().toString(), this.KetLaboratorium.getText(), this.Biopsy.getSelectedItem().toString(), this.KetBiopsy.getText(), this.Rontgen.getSelectedItem().toString(), this.KetRontgen.getText(), this.CtScan.getSelectedItem().toString(), this.KetCtScan.getText(), this.USG.getSelectedItem().toString(), this.KetUSG.getText(), this.Lain.getSelectedItem().toString(), this.KetLain.getText(), this.KesimpulanAssesment.getText(), this.DiagnosaPraBedah.getText(), this.JenisTindakan.getText(), this.Valid.SetTgl(this.TglTindakan.getSelectedItem() + ""), this.TempatTindakan.getText(), this.GawatDarurat.getSelectedItem().toString(), this.Persetujuan.getSelectedItem().toString(), this.SuratPenolakan.getSelectedItem().toString(), this.Oleh.getSelectedItem().toString(), this.namaPj.getText()})) {
         JOptionPane.showMessageDialog((Component)null, "Proses Simpan Berhasil!");
         this.emptTeks();
      }

   }

   private void BtnSimpanKeyPressed(KeyEvent evt) {
   }

   private void BtnBatalActionPerformed(ActionEvent evt) {
      this.emptTeks();
   }

   private void BtnBatalKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.emptTeks();
      } else {
         this.Valid.pindah(evt, this.BtnSimpan, this.BtnHapus);
      }

   }

   private void BtnHapusActionPerformed(ActionEvent evt) {
      if (this.tbObat.getSelectedRow() > -1) {
         if (akses.getkode().equals("Admin Utama")) {
            this.hapus();
         } else if (this.KdDokter.getText().equals(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 5).toString())) {
            this.hapus();
         } else {
            JOptionPane.showMessageDialog((Component)null, "Hanya bisa dihapus oleh dokter yang bersangkutan..!!");
         }
      } else {
         JOptionPane.showMessageDialog(this.rootPane, "Silahkan anda pilih data terlebih dahulu..!!");
      }

   }

   private void BtnHapusKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.BtnHapusActionPerformed((ActionEvent)null);
      } else {
         this.Valid.pindah(evt, this.BtnBatal, this.BtnEdit);
      }

   }

   private void BtnEditActionPerformed(ActionEvent evt) {
      if (this.TNoRM.getText().trim().equals("")) {
         this.Valid.textKosong(this.TNoRw, "Nama Pasien");
      } else if (this.NmDokter.getText().trim().equals("")) {
         this.Valid.textKosong(this.BtnDokter, "Dokter");
      } else if (this.Ruangan.getText().trim().equals("")) {
         this.Valid.textKosong(this.Ruangan, "Ruangan");
      } else if (this.Operasi.getText().trim().equals("")) {
         this.Valid.textKosong(this.Operasi, "Operasi");
      } else if (this.tbObat.getSelectedRow() > -1) {
         if (akses.getkode().equals("Admin Utama")) {
            this.ganti();
         } else if (this.KdDokter.getText().equals(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 5).toString())) {
            this.ganti();
         } else {
            JOptionPane.showMessageDialog((Component)null, "Hanya bisa diganti oleh dokter yang bersangkutan..!!");
         }
      } else {
         JOptionPane.showMessageDialog(this.rootPane, "Silahkan anda pilih data terlebih dahulu..!!");
      }

   }

   private void BtnEditKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.BtnEditActionPerformed((ActionEvent)null);
      } else {
         this.Valid.pindah(evt, this.BtnHapus, this.BtnPrint);
      }

   }

   private void BtnKeluarActionPerformed(ActionEvent evt) {
      this.dispose();
   }

   private void BtnKeluarKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.BtnKeluarActionPerformed((ActionEvent)null);
      } else {
         this.Valid.pindah(evt, this.BtnEdit, this.TCari);
      }

   }

   private void BtnPrintActionPerformed(ActionEvent evt) {
   }

   private void BtnPrintKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.BtnPrintActionPerformed((ActionEvent)null);
      } else {
         this.Valid.pindah(evt, this.BtnEdit, this.BtnKeluar);
      }

   }

   private void TCariKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 10) {
         this.BtnCariActionPerformed((ActionEvent)null);
      } else if (evt.getKeyCode() == 34) {
         this.BtnCari.requestFocus();
      } else if (evt.getKeyCode() == 33) {
         this.BtnKeluar.requestFocus();
      }

   }

   private void BtnCariActionPerformed(ActionEvent evt) {
      this.tampil();
   }

   private void BtnCariKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.BtnCariActionPerformed((ActionEvent)null);
      } else {
         this.Valid.pindah(evt, this.TCari, this.BtnAll);
      }

   }

   private void BtnAllActionPerformed(ActionEvent evt) {
      this.TCari.setText("");
      this.tampil();
   }

   private void BtnAllKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.TCari.setText("");
         this.tampil();
      } else {
         this.Valid.pindah(evt, this.BtnCari, this.TPasien);
      }

   }

   private void tbObatMouseClicked(MouseEvent evt) {
      if (this.tabMode.getRowCount() != 0) {
         try {
            this.getData();
         } catch (NullPointerException var3) {
         }

         if (evt.getClickCount() == 2 && this.tbObat.getSelectedColumn() == 0) {
            this.TabRawat.setSelectedIndex(0);
         }
      }

   }

   private void tbObatKeyPressed(KeyEvent evt) {
      if (this.tabMode.getRowCount() != 0) {
         if (evt.getKeyCode() != 10 && evt.getKeyCode() != 38 && evt.getKeyCode() != 40) {
            if (evt.getKeyCode() == 32) {
               try {
                  this.getData();
                  this.TabRawat.setSelectedIndex(0);
               } catch (NullPointerException var3) {
               }
            }
         } else {
            try {
               this.getData();
            } catch (NullPointerException var4) {
            }
         }
      }

   }

   private void KdDokterKeyPressed(KeyEvent evt) {
   }

   private void BtnDokterActionPerformed(ActionEvent evt) {
      this.dokter.isCek();
      this.dokter.setSize(this.internalFrame1.getWidth() - 20, this.internalFrame1.getHeight() - 20);
      this.dokter.setLocationRelativeTo(this.internalFrame1);
      this.dokter.setAlwaysOnTop(false);
      this.dokter.setVisible(true);
   }

   private void BtnDokterKeyPressed(KeyEvent evt) {
   }

   private void AnamnesisKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.TglAsuhan, this.Hubungan);
   }

   private void TabRawatMouseClicked(MouseEvent evt) {
      if (this.TabRawat.getSelectedIndex() == 1) {
         this.tampil();
      }

   }

   private void TglAsuhanKeyPressed(KeyEvent evt) {
   }

   private void HubunganKeyPressed(KeyEvent evt) {
   }

   private void MnCetakActionPerformed(ActionEvent evt) {
      if (this.tbObat.getSelectedRow() > -1) {
         Map<String, Object> param = new HashMap();
         param.put("namars", akses.getnamars());
         param.put("alamatrs", akses.getalamatrs());
         param.put("kotars", akses.getkabupatenrs());
         param.put("propinsirs", akses.getpropinsirs());
         param.put("kontakrs", akses.getkontakrs());
         param.put("emailrs", akses.getemailrs());
         param.put("logo", this.Sequel.cariGambar("select setting.logo from setting"));
         param.put("url", this.Sequel.cariIsi("select url_image from penandaan_area_operasi_image_marking where no_rawat=?", this.TNoRw.getText()));
         param.put("lokalis", "http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/");
         this.finger = this.Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?", this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 5).toString());
         param.put("finger", "Dikeluarkan di " + akses.getnamars() + ", Kabupaten/Kota " + akses.getkabupatenrs() + "\nDitandatangani secara elektronik oleh " + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 6).toString() + "\nID " + (this.finger.equals("") ? this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 5).toString() : this.finger) + "\n" + this.Valid.SetTgl3(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 7).toString()));
         this.Valid.MyReportqry("rptCetakPenandaanOperasi.jasper", "report", "::[ Laporan Penilaian Awal Medis IGD ]::", "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penandaan_area_operasi.tanggal,penandaan_area_operasi.kd_dokter,penandaan_area_operasi.anamnesis,penandaan_area_operasi.hubungan,penandaan_area_operasi.ruangan,penandaan_area_operasi.operasi,dokter.nm_dokter from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join penandaan_area_operasi on reg_periksa.no_rawat=penandaan_area_operasi.no_rawat inner join dokter on penandaan_area_operasi.kd_dokter=dokter.kd_dokter where penandaan_area_operasi.no_rawat='" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString() + "'", param);
      }

   }

   private void BtnEdit2ActionPerformed(ActionEvent evt) {
      final DlgMarkingImageAreaOperasi form = new DlgMarkingImageAreaOperasi((Frame)null, false);
      form.setNoRw(this.TNoRw.getText());
      form.setVisible(true);
      form.addWindowListener(new WindowAdapter() {
         public void windowClosed(WindowEvent e) {
            try {
               RMPenandaanAreaOperasi.this.urlImage = RMPenandaanAreaOperasi.this.Sequel.cariIsi("select url_image from penandaan_area_operasi_image_marking where no_rawat='" + RMPenandaanAreaOperasi.this.TNoRw.getText() + "'");
               if (RMPenandaanAreaOperasi.this.urlImage != null && !RMPenandaanAreaOperasi.this.urlImage.isEmpty()) {
                  String imageUrl = "http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/" + RMPenandaanAreaOperasi.this.urlImage;
                  RMPenandaanAreaOperasi.this.imageAssesment(imageUrl);
               } else {
                  JOptionPane.showMessageDialog(form, "Data gambar tidak ditemukan!", "Peringatan", 2);
               }
            } catch (Exception var3) {
               Logger.getLogger(DlgMarkingImageAreaOperasi.class.getName()).log(Level.SEVERE, (String)null, var3);
               JOptionPane.showMessageDialog(form, "Terjadi kesalahan saat memuat data gambar.", "Error", 0);
            }

         }
      });
   }

   private void BtnEdit2KeyPressed(KeyEvent evt) {
   }

   private void RuanganKeyPressed(KeyEvent evt) {
   }

   private void RuanganActionPerformed(ActionEvent evt) {
   }

   private void KdPetugasKeyPressed(KeyEvent evt) {
   }

   private void BtnPerawatActionPerformed(ActionEvent evt) {
      akses.setform("RMPenandaanAreaOperasi");
      this.petugas.emptTeks();
      this.petugas.isCek();
      this.petugas.setSize(this.internalFrame1.getWidth() - 20, this.internalFrame1.getHeight() - 20);
      this.petugas.setLocationRelativeTo(this.internalFrame1);
      this.petugas.setVisible(true);
   }

   private void BtnPerawatKeyPressed(KeyEvent evt) {
   }

   private void ChkAccorActionPerformed(ActionEvent evt) {
      if (this.tbObat.getSelectedRow() != -1) {
         this.isPhoto();
         this.panggilPhoto();
      } else {
         this.ChkAccor.setSelected(false);
         JOptionPane.showMessageDialog((Component)null, "Silahkan pilih No.Pernyataan..!!!");
      }

   }

   private void btnAmbilActionPerformed(ActionEvent evt) {
      if (this.tabMode.getRowCount() == 0) {
         JOptionPane.showMessageDialog((Component)null, "Maaf, data sudah habis...!!!!");
         this.TCari.requestFocus();
      } else if (this.tbObat.getSelectedRow() > -1) {
         this.Sequel.queryu("delete from antri_penandaan_operasi");
         this.Sequel.queryu("insert into antri_penandaan_operasi values('" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 14).toString() + "','" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString() + "')");
         this.Sequel.queryu("delete from bukti_persetujuan_penandaan_operasi where no_penandaan='" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 14).toString() + "'");
      } else {
         JOptionPane.showMessageDialog(this.rootPane, "Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
      }

   }

   private void BtnRefreshPhoto1ActionPerformed(ActionEvent evt) {
      if (this.tbObat.getSelectedRow() > -1) {
         this.panggilPhoto();
      } else {
         JOptionPane.showMessageDialog(this.rootPane, "Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
      }

   }

   private void BtnPrint1ActionPerformed(ActionEvent evt) {
      if (this.tbObat.getSelectedRow() > -1) {
         if (this.lokasifile.equals("")) {
            JOptionPane.showMessageDialog((Component)null, "Maaf, Silahkan ambil photo bukti persetujuan ..!!!!");
         } else {
            Map<String, Object> param = new HashMap();
            param.put("namars", akses.getnamars());
            param.put("alamatrs", akses.getalamatrs());
            param.put("kotars", akses.getkabupatenrs());
            param.put("propinsirs", akses.getpropinsirs());
            param.put("kontakrs", akses.getkontakrs());
            param.put("emailrs", akses.getemailrs());
            param.put("logo", this.Sequel.cariGambar("select setting.logo from setting"));
            String PTs = this.Sequel.cariIsi("select url_image from penandaan_area_operasi_image_marking where no_rawat='" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString() + "'");
            param.put("foto_lokais", "http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/" + PTs);
            param.put("photo_penerima", "http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/persetujuanpenandaanoperasi/" + this.lokasifile);
            this.finger = this.Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?", this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 6).toString());
            param.put("finger", "Dikeluarkan di " + akses.getnamars() + ", Kabupaten/Kota " + akses.getkabupatenrs() + "\nDitandatangani secara elektronik oleh " + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 7).toString() + "\nID " + (this.finger.equals("") ? this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 29).toString() : this.finger) + "\n" + this.Valid.SetTgl3(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 6).toString()));
            this.Valid.MyReportqry("rptSuratPenandaanOperasi.jasper", "report", "::[ Surat Persetujuan Penandaan Operasi ]::", "SELECT pao.no_rawat, ps.no_rkm_medis, ps.nm_pasien, ps.tgl_lahir,ps.umur,ps.alamat, ps.jk, pao.tanggal, pao.kd_dokter, d.nm_dokter, pao.anamnesis, pao.hubungan, pao.ruangan, pao.operasi, pao.nip, p.nama AS nama_petugas, pao.no_penandaan, pao.keluhan, pao.alergi_obat, pao.riwayat_penyakit_dahulu, pao.riwayat_penyakit_sekarang, pao.td, pao.nadi, pao.rr, pao.suhu, pao.gcs, pao.bb, pao.tb, pao.status_nutrisi, pao.nyeri, pao.skala_nyeri, pao.sistem_pernafasan, pao.sistem_pernafasan_ket, pao.sirkulasi, pao.sirkulasi_ket, pao.saraf, pao.saraf_ket, pao.perkemihan, pao.perkemihan_ket, pao.pencernaan, pao.pencernaan_ket, pao.intequment, pao.intequment_ket, pao.ecg, pao.ecg_ket, pao.lab, pao.lab_ket, pao.biopsy, pao.biopsy_ket, pao.rontgen, pao.rontgen_ket, pao.ct_scan, pao.ct_scan_ket, pao.usg, pao.usg_ket, pao.lain, pao.lain_ket, pao.kesimpulan_assesment, pao.diagnosa_pra_bedah, pao.jenis_tindakan, pao.tgl_tindakan, pao.tempat_tindakan, pao.gawat_darurat, pao.persetujuan, pao.surat_penolakan, pao.oleh, pao.namapj FROM penandaan_area_operasi pao INNER JOIN dokter d ON pao.kd_dokter = d.kd_dokter INNER JOIN petugas p ON pao.nip = p.nip INNER JOIN reg_periksa r ON pao.no_rawat = r.no_rawat INNER JOIN pasien ps ON ps.no_rkm_medis = r.no_rkm_medis where pao.no_penandaan='" + this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 14).toString() + "'", param);
         }
      } else {
         JOptionPane.showMessageDialog((Component)null, "Maaf, silahkan pilih data terlebih dahulu..!!!!");
      }

   }

   private void TabDataMouseClicked(MouseEvent evt) {
   }

   private void NoActionPerformed(ActionEvent evt) {
   }

   private void NoKeyPressed(KeyEvent evt) {
   }

   private void TNoRwKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 34) {
         this.isRawat();
         this.isPsien();
      }

   }

   private void TNoRMKeyPressed(KeyEvent evt) {
   }

   private void TPasienKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.TCari, this.BtnSimpan);
   }

   private void RiwayatPenyakitSekarangKeyPressed(KeyEvent evt) {
   }

   private void OperasiActionPerformed(ActionEvent evt) {
   }

   private void OperasiKeyPressed(KeyEvent evt) {
   }

   private void KeluhanPasienKeyPressed(KeyEvent evt) {
   }

   private void RiwayatAlergiObatKeyPressed(KeyEvent evt) {
   }

   private void RiwayatPenyakitDahuluKeyPressed(KeyEvent evt) {
   }

   private void TDKeyPressed(KeyEvent evt) {
   }

   private void NadiKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.TD, this.RR);
   }

   private void RRKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.Nadi, this.Suhu);
   }

   private void SuhuKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.RR, this.GCS);
   }

   private void GCSKeyPressed(KeyEvent evt) {
   }

   private void SistemPernafasanKeyPressed(KeyEvent evt) {
   }

   private void SkalaNyeriKeyPressed(KeyEvent evt) {
   }

   private void NyeriKeyPressed(KeyEvent evt) {
   }

   private void KetPernafasanActionPerformed(ActionEvent evt) {
   }

   private void KetPernafasanKeyPressed(KeyEvent evt) {
   }

   private void SirkulasiKeyPressed(KeyEvent evt) {
   }

   private void KetSirkulasiActionPerformed(ActionEvent evt) {
   }

   private void KetSirkulasiKeyPressed(KeyEvent evt) {
   }

   private void BBKeyPressed(KeyEvent evt) {
      this.Valid.pindah(evt, this.GCS, this.TB);
   }

   private void TBKeyPressed(KeyEvent evt) {
   }

   private void StatusNutrisiActionPerformed(ActionEvent evt) {
   }

   private void StatusNutrisiKeyPressed(KeyEvent evt) {
   }

   private void SarafKeyPressed(KeyEvent evt) {
   }

   private void KetSarafActionPerformed(ActionEvent evt) {
   }

   private void KetSarafKeyPressed(KeyEvent evt) {
   }

   private void PerkemihanKeyPressed(KeyEvent evt) {
   }

   private void KetPerkemihanActionPerformed(ActionEvent evt) {
   }

   private void KetPerkemihanKeyPressed(KeyEvent evt) {
   }

   private void PencernaanKeyPressed(KeyEvent evt) {
   }

   private void KetPencernaanActionPerformed(ActionEvent evt) {
   }

   private void KetPencernaanKeyPressed(KeyEvent evt) {
   }

   private void IntequmentKeyPressed(KeyEvent evt) {
   }

   private void KetIntequmentActionPerformed(ActionEvent evt) {
   }

   private void KetIntequmentKeyPressed(KeyEvent evt) {
   }

   private void EcgKeyPressed(KeyEvent evt) {
   }

   private void KetEcgActionPerformed(ActionEvent evt) {
   }

   private void KetEcgKeyPressed(KeyEvent evt) {
   }

   private void LaboratoriumKeyPressed(KeyEvent evt) {
   }

   private void KetLaboratoriumActionPerformed(ActionEvent evt) {
   }

   private void KetLaboratoriumKeyPressed(KeyEvent evt) {
   }

   private void BiopsyKeyPressed(KeyEvent evt) {
   }

   private void KetBiopsyActionPerformed(ActionEvent evt) {
   }

   private void KetBiopsyKeyPressed(KeyEvent evt) {
   }

   private void RontgenKeyPressed(KeyEvent evt) {
   }

   private void KetRontgenActionPerformed(ActionEvent evt) {
   }

   private void KetRontgenKeyPressed(KeyEvent evt) {
   }

   private void CtScanKeyPressed(KeyEvent evt) {
   }

   private void KetCtScanActionPerformed(ActionEvent evt) {
   }

   private void KetCtScanKeyPressed(KeyEvent evt) {
   }

   private void USGKeyPressed(KeyEvent evt) {
   }

   private void KetUSGActionPerformed(ActionEvent evt) {
   }

   private void KetUSGKeyPressed(KeyEvent evt) {
   }

   private void LainKeyPressed(KeyEvent evt) {
   }

   private void KetLainActionPerformed(ActionEvent evt) {
   }

   private void KetLainKeyPressed(KeyEvent evt) {
   }

   private void KesimpulanAssesmentActionPerformed(ActionEvent evt) {
   }

   private void KesimpulanAssesmentKeyPressed(KeyEvent evt) {
   }

   private void DiagnosaPraBedahActionPerformed(ActionEvent evt) {
   }

   private void DiagnosaPraBedahKeyPressed(KeyEvent evt) {
   }

   private void JenisTindakanActionPerformed(ActionEvent evt) {
   }

   private void JenisTindakanKeyPressed(KeyEvent evt) {
   }

   private void TglTindakanItemStateChanged(ItemEvent evt) {
   }

   private void TglTindakanKeyPressed(KeyEvent evt) {
   }

   private void TempatTindakanActionPerformed(ActionEvent evt) {
   }

   private void TempatTindakanKeyPressed(KeyEvent evt) {
   }

   private void GawatDaruratKeyPressed(KeyEvent evt) {
   }

   private void PersetujuanKeyPressed(KeyEvent evt) {
   }

   private void OlehKeyPressed(KeyEvent evt) {
   }

   private void OlehActionPerformed(ActionEvent evt) {
   }

   private void SuratPenolakanKeyPressed(KeyEvent evt) {
   }

   private void namaPjActionPerformed(ActionEvent evt) {
   }

   private void namaPjKeyPressed(KeyEvent evt) {
   }

   public static void main(String[] args) {
      EventQueue.invokeLater(() -> {
         RMPenandaanAreaOperasi dialog = new RMPenandaanAreaOperasi(new JFrame(), true);
         dialog.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
               System.exit(0);
            }
         });
         dialog.setVisible(true);
      });
   }

   public void tampil() {
      this.Valid.tabelKosong(this.tabMode);

      try {
         if (this.TCari.getText().trim().equals("")) {
            this.ps = this.koneksi.prepareStatement("SELECT pao.no_rawat, ps.no_rkm_medis, ps.nm_pasien, ps.tgl_lahir, ps.jk, pao.tanggal, pao.kd_dokter, d.nm_dokter, pao.anamnesis, pao.hubungan, pao.ruangan, pao.operasi, pao.nip, p.nama AS nama_petugas, pao.no_penandaan, pao.keluhan, pao.alergi_obat, pao.riwayat_penyakit_dahulu, pao.riwayat_penyakit_sekarang, pao.td, pao.nadi, pao.rr, pao.suhu, pao.gcs, pao.bb, pao.tb, pao.status_nutrisi, pao.nyeri, pao.skala_nyeri, pao.sistem_pernafasan, pao.sistem_pernafasan_ket, pao.sirkulasi, pao.sirkulasi_ket, pao.saraf, pao.saraf_ket, pao.perkemihan, pao.perkemihan_ket, pao.pencernaan, pao.pencernaan_ket, pao.intequment, pao.intequment_ket, pao.ecg, pao.ecg_ket, pao.lab, pao.lab_ket, pao.biopsy, pao.biopsy_ket, pao.rontgen, pao.rontgen_ket, pao.ct_scan, pao.ct_scan_ket, pao.usg, pao.usg_ket, pao.lain, pao.lain_ket, pao.kesimpulan_assesment, pao.diagnosa_pra_bedah, pao.jenis_tindakan, pao.tgl_tindakan, pao.tempat_tindakan, pao.gawat_darurat, pao.persetujuan, pao.surat_penolakan, pao.oleh, pao.namapj FROM penandaan_area_operasi pao INNER JOIN dokter d ON pao.kd_dokter = d.kd_dokter INNER JOIN petugas p ON pao.nip = p.nip INNER JOIN reg_periksa r ON pao.no_rawat = r.no_rawat INNER JOIN pasien ps ON ps.no_rkm_medis = r.no_rkm_medis where pao.tanggal between ? and ? order by pao.tanggal");
         } else {
            this.ps = this.koneksi.prepareStatement("SELECT pao.no_rawat, ps.no_rkm_medis, ps.nm_pasien, ps.tgl_lahir, ps.jk, pao.tanggal, pao.kd_dokter, d.nm_dokter, pao.anamnesis, pao.hubungan, pao.ruangan, pao.operasi, pao.nip, p.nama AS nama_petugas, pao.no_penandaan, pao.keluhan, pao.alergi_obat, pao.riwayat_penyakit_dahulu, pao.riwayat_penyakit_sekarang, pao.td, pao.nadi, pao.rr, pao.suhu, pao.gcs, pao.bb, pao.tb, pao.status_nutrisi, pao.nyeri, pao.skala_nyeri, pao.sistem_pernafasan, pao.sistem_pernafasan_ket, pao.sirkulasi, pao.sirkulasi_ket, pao.saraf, pao.saraf_ket, pao.perkemihan, pao.perkemihan_ket, pao.pencernaan, pao.pencernaan_ket, pao.intequment, pao.intequment_ket, pao.ecg, pao.ecg_ket, pao.lab, pao.lab_ket, pao.biopsy, pao.biopsy_ket, pao.rontgen, pao.rontgen_ket, pao.ct_scan, pao.ct_scan_ket, pao.usg, pao.usg_ket, pao.lain, pao.lain_ket, pao.kesimpulan_assesment, pao.diagnosa_pra_bedah, pao.jenis_tindakan, pao.tgl_tindakan, pao.tempat_tindakan, pao.gawat_darurat, pao.persetujuan, pao.surat_penolakan, pao.oleh, pao.namapj FROM penandaan_area_operasi pao INNER JOIN dokter d ON pao.kd_dokter = d.kd_dokter INNER JOIN petugas p ON pao.nip = p.nip INNER JOIN reg_periksa r ON pao.no_rawat = r.no_rawat INNER JOIN pasien ps ON ps.no_rkm_medis = r.no_rkm_medis  where pao.tanggal between ? and ? and (r.no_rawat like ? or ps.no_rkm_medis like ? or ps.nm_pasien like ? or pao.kd_dokter like ? or d.nm_dokter like ?) order by pao.tanggal");
         }

         try {
            if (this.TCari.getText().trim().equals("")) {
               this.ps.setString(1, this.Valid.SetTgl(this.DTPCari1.getSelectedItem() + "") + " 00:00:00");
               this.ps.setString(2, this.Valid.SetTgl(this.DTPCari2.getSelectedItem() + "") + " 23:59:59");
            } else {
               this.ps.setString(1, this.Valid.SetTgl(this.DTPCari1.getSelectedItem() + "") + " 00:00:00");
               this.ps.setString(2, this.Valid.SetTgl(this.DTPCari2.getSelectedItem() + "") + " 23:59:59");
               this.ps.setString(3, "%" + this.TCari.getText() + "%");
               this.ps.setString(4, "%" + this.TCari.getText() + "%");
               this.ps.setString(5, "%" + this.TCari.getText() + "%");
               this.ps.setString(6, "%" + this.TCari.getText() + "%");
               this.ps.setString(7, "%" + this.TCari.getText() + "%");
            }

            this.rs = this.ps.executeQuery();

            while(this.rs.next()) {
               this.tabMode.addRow(new String[]{this.rs.getString("no_rawat"), this.rs.getString("no_rkm_medis"), this.rs.getString("nm_pasien"), this.rs.getString("tgl_lahir"), this.rs.getString("jk"), this.rs.getString("tanggal"), this.rs.getString("kd_dokter"), this.rs.getString("nm_dokter"), this.rs.getString("anamnesis"), this.rs.getString("hubungan"), this.rs.getString("ruangan"), this.rs.getString("operasi"), this.rs.getString("nip"), this.rs.getString("nama_petugas"), this.rs.getString("no_penandaan"), this.rs.getString("keluhan"), this.rs.getString("alergi_obat"), this.rs.getString("riwayat_penyakit_dahulu"), this.rs.getString("riwayat_penyakit_sekarang"), this.rs.getString("td"), this.rs.getString("nadi"), this.rs.getString("rr"), this.rs.getString("suhu"), this.rs.getString("gcs"), this.rs.getString("bb"), this.rs.getString("tb"), this.rs.getString("status_nutrisi"), this.rs.getString("nyeri"), this.rs.getString("skala_nyeri"), this.rs.getString("sistem_pernafasan"), this.rs.getString("sistem_pernafasan_ket"), this.rs.getString("sirkulasi"), this.rs.getString("sirkulasi_ket"), this.rs.getString("saraf"), this.rs.getString("saraf_ket"), this.rs.getString("perkemihan"), this.rs.getString("perkemihan_ket"), this.rs.getString("pencernaan"), this.rs.getString("pencernaan_ket"), this.rs.getString("intequment"), this.rs.getString("intequment_ket"), this.rs.getString("ecg"), this.rs.getString("ecg_ket"), this.rs.getString("lab"), this.rs.getString("lab_ket"), this.rs.getString("biopsy"), this.rs.getString("biopsy_ket"), this.rs.getString("rontgen"), this.rs.getString("rontgen_ket"), this.rs.getString("ct_scan"), this.rs.getString("ct_scan_ket"), this.rs.getString("usg"), this.rs.getString("usg_ket"), this.rs.getString("lain"), this.rs.getString("lain_ket"), this.rs.getString("kesimpulan_assesment"), this.rs.getString("diagnosa_pra_bedah"), this.rs.getString("jenis_tindakan"), this.rs.getString("tgl_tindakan"), this.rs.getString("tempat_tindakan"), this.rs.getString("gawat_darurat"), this.rs.getString("persetujuan"), this.rs.getString("surat_penolakan"), this.rs.getString("oleh"), this.rs.getString("namapj")});
            }
         } catch (Exception var6) {
            System.out.println("Notif : " + var6);
         } finally {
            if (this.rs != null) {
               this.rs.close();
            }

            if (this.ps != null) {
               this.ps.close();
            }

         }
      } catch (Exception var8) {
         System.out.println("Notifikasi : " + var8);
      }

      this.LCount.setText("" + this.tabMode.getRowCount());
   }

   public void emptTeks() {
      this.KdDokter.setText("");
      this.NmDokter.setText("");
      this.TglAsuhan.setDate(new Date());
      this.Anamnesis.setSelectedIndex(0);
      this.Hubungan.setText("");
      this.KdPetugas.setText("");
      this.NmPetugas.setText("");
      this.Operasi.setText("");
      this.KdDokter.setText("");
      this.Hubungan.setText("");
      this.Operasi.setText("");
      this.KdPetugas.setText("");
      this.No.setText("");
      this.KeluhanPasien.setText("");
      this.RiwayatAlergiObat.setText("");
      this.RiwayatPenyakitDahulu.setText("");
      this.RiwayatPenyakitSekarang.setText("");
      this.TD.setText("");
      this.Nadi.setText("");
      this.RR.setText("");
      this.Suhu.setText("");
      this.GCS.setText("");
      this.BB.setText("");
      this.TB.setText("");
      this.StatusNutrisi.setText("");
      this.KetPernafasan.setText("");
      this.KetSirkulasi.setText("");
      this.KetSaraf.setText("");
      this.KetPerkemihan.setText("");
      this.KetPencernaan.setText("");
      this.KetIntequment.setText("");
      this.KetEcg.setText("");
      this.KetLaboratorium.setText("");
      this.KetBiopsy.setText("");
      this.KetRontgen.setText("");
      this.KetCtScan.setText("");
      this.KetUSG.setText("");
      this.KetLain.setText("");
      this.KesimpulanAssesment.setText("");
      this.DiagnosaPraBedah.setText("");
      this.JenisTindakan.setText("");
      this.TempatTindakan.setText("");
      this.namaPj.setText("");
   }

   private void getData() {
      if (this.tbObat.getSelectedRow() != -1) {
         this.TNoRw.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString());
         this.TNoRM.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 1).toString());
         this.TPasien.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 2).toString());
         this.TglLahir.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 3).toString());
         this.Jk.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 4).toString());
         this.TglAsuhan.setSelectedItem(this.Valid.SetTgl(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 5).toString()));
         this.KdDokter.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 6).toString());
         this.NmDokter.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 7).toString());
         this.Anamnesis.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 8).toString());
         this.Hubungan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 9).toString());
         this.Ruangan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 10).toString());
         this.Operasi.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 11).toString());
         this.KdPetugas.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 12).toString());
         this.NmPetugas.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 13).toString());
         this.No.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 14).toString());
         this.KeluhanPasien.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 15).toString());
         this.RiwayatAlergiObat.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 16).toString());
         this.RiwayatPenyakitDahulu.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 17).toString());
         this.RiwayatPenyakitSekarang.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 18).toString());
         this.TD.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 19).toString());
         this.Nadi.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 20).toString());
         this.RR.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 21).toString());
         this.Suhu.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 22).toString());
         this.GCS.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 23).toString());
         this.BB.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 24).toString());
         this.TB.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 25).toString());
         this.StatusNutrisi.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 26).toString());
         this.Nyeri.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 27).toString());
         this.SkalaNyeri.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 28).toString());
         this.SistemPernafasan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 29).toString());
         this.KetPernafasan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 30).toString());
         this.Sirkulasi.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 31).toString());
         this.KetSirkulasi.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 32).toString());
         this.Saraf.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 33).toString());
         this.KetSaraf.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 34).toString());
         this.Perkemihan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 35).toString());
         this.KetPerkemihan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 36).toString());
         this.Pencernaan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 37).toString());
         this.KetPencernaan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 38).toString());
         this.Intequment.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 39).toString());
         this.KetIntequment.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 40).toString());
         this.Ecg.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 41).toString());
         this.KetEcg.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 42).toString());
         this.Laboratorium.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 43).toString());
         this.KetLaboratorium.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 44).toString());
         this.Biopsy.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 45).toString());
         this.KetBiopsy.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 46).toString());
         this.Rontgen.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 47).toString());
         this.KetRontgen.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 48).toString());
         this.CtScan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 49).toString());
         this.KetCtScan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 50).toString());
         this.USG.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 51).toString());
         this.KetUSG.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 52).toString());
         this.Lain.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 53).toString());
         this.KetLain.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 54).toString());
         this.KesimpulanAssesment.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 55).toString());
         this.DiagnosaPraBedah.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 56).toString());
         this.JenisTindakan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 57).toString());
         this.TglTindakan.setSelectedItem(this.Valid.SetTgl(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 58).toString()));
         this.TempatTindakan.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 59).toString());
         this.GawatDarurat.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 60).toString());
         this.Persetujuan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 61).toString());
         this.SuratPenolakan.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 62).toString());
         this.Oleh.setSelectedItem(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 63).toString());
         this.namaPj.setText(this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 64).toString());
      }

   }

   private void isRawat() {
      try {
         this.ps = this.koneksi.prepareStatement("select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','Laki-Laki','Perempuan') as jk,DATE_FORMAT(pasien.tgl_lahir,'%d-%m-%Y')as tgl_lahir,reg_periksa.tgl_registrasi from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat=?");

         try {
            this.ps.setString(1, this.TNoRw.getText());
            this.rs = this.ps.executeQuery();
            if (this.rs.next()) {
               this.TNoRM.setText(this.rs.getString("no_rkm_medis"));
               this.DTPCari1.setDate(this.rs.getDate("tgl_registrasi"));
               this.TPasien.setText(this.rs.getString("nm_pasien"));
               this.Jk.setText(this.rs.getString("jk"));
               this.TglLahir.setText(this.rs.getString("tgl_lahir"));
            }
         } catch (Exception var6) {
            System.out.println("Notif : " + var6);
         } finally {
            if (this.rs != null) {
               this.rs.close();
            }

            if (this.ps != null) {
               this.ps.close();
            }

         }
      } catch (Exception var8) {
         System.out.println("Notif : " + var8);
      }

   }

   private void isPsien() {
      this.Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='" + this.TNoRM.getText() + "' ", this.TPasien);
      this.Sequel.cariIsi("select DATE_FORMAT(pasien.tgl_lahir,'%d-%m-%Y') from pasien where pasien.no_rkm_medis=? ", this.TglLahir, this.TNoRM.getText());
   }

   public void setNoRm(String norwt, Date tgl2) {
      this.TNoRw.setText(norwt);
      this.TCari.setText(norwt);
      this.DTPCari2.setDate(tgl2);
      this.Ruangan.setText(this.Sequel.cariIsi("select bangsal.nm_bangsal from kamar_inap INNER JOIN kamar INNER JOIN bangsal on kamar.kd_kamar = kamar_inap.kd_kamar and bangsal.kd_bangsal = kamar.kd_bangsal where kamar_inap.no_rawat='" + norwt + "'"));
      this.isRawat();
   }

   public void isCek() {
      this.BtnSimpan.setEnabled(akses.getchecklist_pre_operasi());
      this.BtnHapus.setEnabled(akses.getchecklist_pre_operasi());
      this.BtnEdit.setEnabled(akses.getchecklist_pre_operasi());
      this.BtnEdit.setEnabled(akses.getchecklist_pre_operasi());
   }

   public void setTampil() {
      this.TabRawat.setSelectedIndex(1);
      this.tampil();
   }

   private void hapus() {
      if (this.Sequel.queryu2tf("delete from penandaan_area_operasi where no_rawat=?", 1, new String[]{this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString()})) {
         if (this.Sequel.queryu2tf("delete from penandaan_area_operasi_image_marking where no_rawat=?", 1, new String[]{this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString()})) {
            this.tampil();
            this.TabRawat.setSelectedIndex(1);
         }
      } else {
         JOptionPane.showMessageDialog((Component)null, "Gagal menghapus..!!");
      }

   }

   private void ganti() {
      if (this.tbObat.getSelectedRow() == -1) {
         JOptionPane.showMessageDialog((Component)null, "Pilih data yang akan diubah terlebih dahulu!");
      } else {
         if (this.Sequel.mengedittf("penandaan_area_operasi", "no_rawat=?", "no_rawat=?,tanggal=?,kd_dokter=?,anamnesis=?,hubungan=?,ruangan=?,operasi=?,nip=?,no_penandaan=?,keluhan=?,alergi_obat=?,riwayat_penyakit_dahulu=?,riwayat_penyakit_sekarang=?,td=?,nadi=?,rr=?,suhu=?,gcs=?,bb=?,tb=?,status_nutrisi=?,nyeri=?,skala_nyeri=?,sistem_pernafasan=?,sistem_pernafasan_ket=?,sirkulasi=?,sirkulasi_ket=?,saraf=?,saraf_ket=?,perkemihan=?,perkemihan_ket=?,pencernaan=?,pencernaan_ket=?,intequment=?,intequment_ket=?,ecg=?,ecg_ket=?,lab=?,lab_ket=?,biopsy=?,biopsy_ket=?,rontgen=?,rontgen_ket=?,ct_scan=?,ct_scan_ket=?,usg=?,usg_ket=?,lain=?,lain_ket=?,kesimpulan_assesment=?,diagnosa_pra_bedah=?,jenis_tindakan=?,tgl_tindakan=?,tempat_tindakan=?,gawat_darurat=?,persetujuan=?,surat_penolakan=?,oleh=?,namapj=?", 59, new String[]{this.TNoRw.getText(), this.Valid.SetTgl(this.TglAsuhan.getSelectedItem() + "") + " " + this.TglAsuhan.getSelectedItem().toString().substring(11, 19), this.KdDokter.getText(), this.Anamnesis.getSelectedItem().toString(), this.Hubungan.getText(), this.Ruangan.getText(), this.Operasi.getText(), this.KdPetugas.getText(), this.No.getText(), this.KeluhanPasien.getText(), this.RiwayatAlergiObat.getText(), this.RiwayatPenyakitDahulu.getText(), this.RiwayatPenyakitSekarang.getText(), this.TD.getText(), this.Nadi.getText(), this.RR.getText(), this.Suhu.getText(), this.GCS.getText(), this.BB.getText(), this.TB.getText(), this.StatusNutrisi.getText(), this.Nyeri.getSelectedItem().toString(), this.SkalaNyeri.getSelectedItem().toString(), this.SistemPernafasan.getSelectedItem().toString(), this.KetPernafasan.getText(), this.Sirkulasi.getSelectedItem().toString(), this.KetSirkulasi.getText(), this.Saraf.getSelectedItem().toString(), this.KetSaraf.getText(), this.Perkemihan.getSelectedItem().toString(), this.KetPerkemihan.getText(), this.Pencernaan.getSelectedItem().toString(), this.KetPencernaan.getText(), this.Intequment.getSelectedItem().toString(), this.KetIntequment.getText(), this.Ecg.getSelectedItem().toString(), this.KetEcg.getText(), this.Laboratorium.getSelectedItem().toString(), this.KetLaboratorium.getText(), this.Biopsy.getSelectedItem().toString(), this.KetBiopsy.getText(), this.Rontgen.getSelectedItem().toString(), this.KetRontgen.getText(), this.CtScan.getSelectedItem().toString(), this.KetCtScan.getText(), this.USG.getSelectedItem().toString(), this.KetUSG.getText(), this.Lain.getSelectedItem().toString(), this.KetLain.getText(), this.KesimpulanAssesment.getText(), this.DiagnosaPraBedah.getText(), this.JenisTindakan.getText(), this.Valid.SetTgl(this.TglTindakan.getSelectedItem() + ""), this.TempatTindakan.getText(), this.GawatDarurat.getSelectedItem().toString(), this.Persetujuan.getSelectedItem().toString(), this.SuratPenolakan.getSelectedItem().toString(), this.Oleh.getSelectedItem().toString(), this.namaPj.getText(), this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 0).toString()})) {
            this.tampil();
            this.emptTeks();
            this.TabRawat.setSelectedIndex(1);
         } else {
            JOptionPane.showMessageDialog((Component)null, "Gagal mengubah data. Periksa kembali inputan!");
         }

      }
   }

   void imageAssesment(String url) {
      try {
         BufferedImage img = ImageIO.read(new URL(url.trim()));
         this.PanelWall.setBackgroundImage(new ImageIcon(img));
      } catch (IOException var3) {
      }

   }

   private void isPhoto() {
      if (this.ChkAccor.isSelected()) {
         this.ChkAccor.setVisible(false);
         this.PanelAccor.setPreferredSize(new Dimension(480, 2));
         this.FormPhoto.setVisible(true);
         this.ChkAccor.setVisible(true);
      } else if (!this.ChkAccor.isSelected()) {
         this.ChkAccor.setVisible(false);
         this.PanelAccor.setPreferredSize(new Dimension(15, 2));
         this.FormPhoto.setVisible(false);
         this.ChkAccor.setVisible(true);
      }

   }

   private void panggilPhoto() {
      if (this.FormPhoto.isVisible()) {
         this.lokasifile = "";

         try {
            this.ps = this.koneksi.prepareStatement("select bukti_persetujuan_penandaan_operasi.photo from bukti_persetujuan_penandaan_operasi where bukti_persetujuan_penandaan_operasi.no_penandaan=?");

            try {
               this.ps.setString(1, this.tbObat.getValueAt(this.tbObat.getSelectedRow(), 14).toString());
               this.rs = this.ps.executeQuery();
               if (this.rs.next()) {
                  if (!this.rs.getString("photo").equals("") && !this.rs.getString("photo").equals("-")) {
                     this.lokasifile = this.rs.getString("photo");
                     this.LoadHTML2.setText("<html><body><center><img src='http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/persetujuanpenandaanoperasi/" + this.rs.getString("photo") + "' alt='photo' width='500' height='500'/></center></body></html>");
                  } else {
                     this.lokasifile = "";
                     this.LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
                  }
               } else {
                  this.lokasifile = "";
                  this.LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
               }
            } catch (Exception var6) {
               this.lokasifile = "";
               System.out.println("Notif : " + var6);
            } finally {
               if (this.rs != null) {
                  this.rs.close();
               }

               if (this.ps != null) {
                  this.ps.close();
               }

            }
         } catch (Exception var8) {
            System.out.println("Notif : " + var8);
         }
      }

   }
}
