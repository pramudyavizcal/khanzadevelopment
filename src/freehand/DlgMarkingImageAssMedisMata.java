/* Decompiler 781ms, total 1193ms, lines 394 */
package freehand;

import fungsi.koneksiDB;
import fungsi.sekuel;
import java.awt.AWTException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.border.Border;
import javax.swing.text.Highlighter;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.ByteArrayBody;
import org.apache.http.impl.client.DefaultHttpClient;
import usu.widget.glass.PanelGlass;
import widget.Button;
import widget.ComboBox;
import widget.InternalFrame;
import widget.Label;
import widget.PanelBiasa;
import widget.TextBox;
import widget.panelisi;

public class DlgMarkingImageAssMedisMata extends JDialog {
   private final sekuel Sequel = new sekuel();
   private String urlImage = "";
   private int index = 0;
   private Point[] arr = new Point[100000];
   private final SimpleDateFormat tanggalNow = new SimpleDateFormat("yyyy-MM-dd");
   private final SimpleDateFormat jamNow = new SimpleDateFormat("HH:mm:ss");
   private Button BtnHapus;
   private Button BtnHapus1;
   private Button BtnKeluar;
   private Button BtnSimpan;
   private PanelBiasa FormInput;
   private PanelGlass PanelWall;
   private ComboBox PilihWarna;
   private TextBox TNoRawat;
   private InternalFrame internalFrame1;
   private Label jLabel3;
   private Label jLabel4;
   private panelisi panelGlass8;
   private panelisi panelGlass9;

   public DlgMarkingImageAssMedisMata(Frame parent, boolean modal) {
      super(parent, modal);
      this.initComponents();
      Toolkit toolkit = Toolkit.getDefaultToolkit();
      Dimension screenSize = toolkit.getScreenSize();
      this.setSize(screenSize.width, screenSize.height);
      this.setResizable(false);
      this.setLocation(0, 0);
   }

   private void initComponents() {
      this.internalFrame1 = new InternalFrame();
      this.FormInput = new PanelBiasa();
      this.jLabel3 = new Label();
      this.TNoRawat = new TextBox();
      this.jLabel4 = new Label();
      this.PilihWarna = new ComboBox();
      this.panelGlass9 = new panelisi();
      this.PanelWall = new PanelGlass();
      this.panelGlass8 = new panelisi();
      this.BtnSimpan = new Button();
      this.BtnHapus = new Button();
      this.BtnHapus1 = new Button();
      this.BtnKeluar = new Button();
      this.setDefaultCloseOperation(2);
      this.setUndecorated(true);
      this.setResizable(false);
      this.addWindowListener(new WindowAdapter() {
         public void windowActivated(WindowEvent evt) {
            DlgMarkingImageAssMedisMata.this.formWindowActivated(evt);
         }
      });
      this.internalFrame1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(240, 245, 235)), "::[ Marking Lokalis Asesmen Awal Medis Mata ]::", 0, 0, new Font("Fira Sans", 0, 13), new Color(70, 70, 70)));
      this.internalFrame1.setName("internalFrame1");
      this.internalFrame1.setLayout(new BorderLayout(1, 1));
      this.FormInput.setName("FormInput");
      this.FormInput.setPreferredSize(new Dimension(865, 60));
      this.FormInput.setLayout((LayoutManager)null);
      this.jLabel3.setText("Warna Penanda:");
      this.jLabel3.setName("jLabel3");
      this.FormInput.add(this.jLabel3);
      this.jLabel3.setBounds(550, 10, 100, 23);
      this.TNoRawat.setEditable(false);
      this.TNoRawat.setHighlighter((Highlighter)null);
      this.TNoRawat.setName("TNoRawat");
      this.FormInput.add(this.TNoRawat);
      this.TNoRawat.setBounds(70, 10, 470, 23);
      this.jLabel4.setText("No. Rawat");
      this.jLabel4.setName("jLabel4");
      this.FormInput.add(this.jLabel4);
      this.jLabel4.setBounds(0, 10, 65, 23);
      this.PilihWarna.setModel(new DefaultComboBoxModel(new String[]{"Biru", "Merah", "Hitam"}));
      this.PilihWarna.setName("PilihWarna");
      this.FormInput.add(this.PilihWarna);
      this.PilihWarna.setBounds(650, 10, 72, 20);
      this.internalFrame1.add(this.FormInput, "First");
      this.FormInput.getAccessibleContext().setAccessibleName("");
      this.FormInput.getAccessibleContext().setAccessibleDescription("");
      this.panelGlass9.setBorder((Border)null);
      this.panelGlass9.setAlignmentX(0.0F);
      this.panelGlass9.setAlignmentY(0.0F);
      this.panelGlass9.setMinimumSize(new Dimension(0, 0));
      this.panelGlass9.setName("panelGlass9");
      this.panelGlass9.setPreferredSize(new Dimension(800, 500));
      this.panelGlass9.setLayout(new FlowLayout(0, 0, 0));
      this.PanelWall.setBackground(new Color(29, 29, 29));
      this.PanelWall.setBackgroundImage(new ImageIcon(this.getClass().getResource("/picture/matadua.png")));
      this.PanelWall.setBackgroundImageType(9);
      this.PanelWall.setPreferredSize(new Dimension(878, 556));
      this.PanelWall.setRound(false);
      this.PanelWall.setWarna(new Color(110, 110, 110));
      this.PanelWall.addMouseMotionListener(new MouseMotionAdapter() {
         public void mouseDragged(MouseEvent evt) {
            DlgMarkingImageAssMedisMata.this.PanelWallMouseDragged(evt);
         }
      });
      this.PanelWall.addMouseListener(new MouseAdapter() {
         public void mouseReleased(MouseEvent evt) {
            DlgMarkingImageAssMedisMata.this.PanelWallMouseReleased(evt);
         }
      });
      this.PanelWall.setLayout((LayoutManager)null);
      this.panelGlass9.add(this.PanelWall);
      this.internalFrame1.add(this.panelGlass9, "Center");
      this.panelGlass8.setName("panelGlass8");
      this.panelGlass8.setPreferredSize(new Dimension(100, 56));
      this.panelGlass8.setLayout(new FlowLayout(0, 5, 9));
      this.BtnSimpan.setIcon(new ImageIcon(this.getClass().getResource("/picture/save-16x16.png")));
      this.BtnSimpan.setMnemonic('S');
      this.BtnSimpan.setText("Simpan");
      this.BtnSimpan.setToolTipText("Alt+S");
      this.BtnSimpan.setName("BtnSimpan");
      this.BtnSimpan.setPreferredSize(new Dimension(100, 30));
      this.BtnSimpan.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnSimpanActionPerformed(evt);
         }
      });
      this.BtnSimpan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnSimpanKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnSimpan);
      this.BtnHapus.setIcon(new ImageIcon(this.getClass().getResource("/picture/stop_f2.png")));
      this.BtnHapus.setMnemonic('H');
      this.BtnHapus.setText("Hapus Marking");
      this.BtnHapus.setToolTipText("Alt+H");
      this.BtnHapus.setName("BtnHapus");
      this.BtnHapus.setPreferredSize(new Dimension(150, 30));
      this.BtnHapus.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnHapusActionPerformed(evt);
         }
      });
      this.BtnHapus.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnHapusKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnHapus);
      this.BtnHapus1.setIcon(new ImageIcon(this.getClass().getResource("/picture/42a.png")));
      this.BtnHapus1.setMnemonic('H');
      this.BtnHapus1.setText("Gambar Baru");
      this.BtnHapus1.setToolTipText("Alt+H");
      this.BtnHapus1.setName("BtnHapus1");
      this.BtnHapus1.setPreferredSize(new Dimension(150, 30));
      this.BtnHapus1.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnHapus1ActionPerformed(evt);
         }
      });
      this.BtnHapus1.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnHapus1KeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnHapus1);
      this.BtnKeluar.setIcon(new ImageIcon(this.getClass().getResource("/picture/cross.png")));
      this.BtnKeluar.setMnemonic('T');
      this.BtnKeluar.setText("Keluar");
      this.BtnKeluar.setToolTipText("Alt+T");
      this.BtnKeluar.setName("BtnKeluar");
      this.BtnKeluar.setPreferredSize(new Dimension(100, 30));
      this.BtnKeluar.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnKeluarActionPerformed(evt);
         }
      });
      this.BtnKeluar.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgMarkingImageAssMedisMata.this.BtnKeluarKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnKeluar);
      this.internalFrame1.add(this.panelGlass8, "Last");
      this.getContentPane().add(this.internalFrame1, "Center");
      this.pack();
   }

   private void BtnSimpanActionPerformed(ActionEvent evt) {
      Robot r = null;

      try {
         r = new Robot();
      } catch (AWTException var7) {
         Logger.getLogger(DlgMarkingImageAssMedisMata.class.getName()).log(Level.SEVERE, (String)null, var7);
      }

      new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
      BufferedImage Image = r.createScreenCapture(this.panelGlass9.bounds());

      try {
         ImageIO.write(Image, "png", new File("tmpImageFreehand/assMdsMata" + this.TNoRawat.getText().replaceAll("/", "") + ".png"));
      } catch (IOException var6) {
         Logger.getLogger(DlgMarkingImageAssMedisMata.class.getName()).log(Level.SEVERE, (String)null, var6);
      }

      this.uploadImage("assMdsMata" + this.TNoRawat.getText().replaceAll("/", "") + ".png", "assesmentmedismata/imagemarking");
      if (this.Sequel.cariInteger("select count(no_rawat) as jumlah from asesmen_medis_mata_image_marking where no_rawat='" + this.TNoRawat.getText() + "'") > 0) {
         if (this.Sequel.mengedittf("asesmen_medis_mata_image_marking", "no_rawat=?", "tanggal=?,jam=?,url_image=?", 4, new String[]{this.tanggalNow.format(new Date()), this.jamNow.format(new Date()), "assesmentmedismata/imagemarking/assMdsMata" + this.TNoRawat.getText().replaceAll("/", "") + ".png", this.TNoRawat.getText()})) {
         }
      } else if (this.Sequel.menyimpantf("asesmen_medis_mata_image_marking", "?,?,?,?", "No.Rawat", 4, new String[]{this.TNoRawat.getText(), this.tanggalNow.format(new Date()), this.jamNow.format(new Date()), "assesmentmedismata/imagemarking/assMdsMata" + this.TNoRawat.getText().replaceAll("/", "") + ".png"})) {
      }

      this.dispose();
   }

   private void BtnSimpanKeyPressed(KeyEvent evt) {
   }

   private void BtnKeluarActionPerformed(ActionEvent evt) {
      this.dispose();
   }

   private void BtnKeluarKeyPressed(KeyEvent evt) {
      if (evt.getKeyCode() == 32) {
         this.dispose();
      }

   }

   private void formWindowActivated(WindowEvent evt) {
   }

   private void PanelWallMouseDragged(MouseEvent evt) {
      this.arr[this.index] = new Point(evt.getXOnScreen(), evt.getYOnScreen());
      ++this.index;
      Graphics g = this.getGraphics();
      if (this.PilihWarna.getSelectedItem().toString().equals("Hitam")) {
         g.setColor(Color.black);
      } else if (this.PilihWarna.getSelectedItem().toString().equals("Biru")) {
         g.setColor(Color.blue);
      } else if (this.PilihWarna.getSelectedItem().toString().equals("Merah")) {
         g.setColor(Color.red);
      }

      for(int i = 0; i < this.index - 1; ++i) {
         g.drawLine(this.arr[i].x, this.arr[i].y, this.arr[i + 1].x, this.arr[i + 1].y);
      }

   }

   private void PanelWallMouseReleased(MouseEvent evt) {
      this.arr = new Point[100000];
      this.index = 0;
   }

   private void BtnHapusActionPerformed(ActionEvent evt) {
      this.repaint();
   }

   private void BtnHapusKeyPressed(KeyEvent evt) {
   }

   private void BtnHapus1ActionPerformed(ActionEvent evt) {
      this.imageAssesment("http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/masterimage/asesmen_medis_mata.png");
   }

   private void BtnHapus1KeyPressed(KeyEvent evt) {
   }

   public static void main(String[] args) {
      EventQueue.invokeLater(() -> {
         DlgMarkingImageAssMedisMata dialog = new DlgMarkingImageAssMedisMata(new JFrame(), true);
         dialog.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
               System.exit(0);
            }
         });
         dialog.setVisible(true);
      });
   }

   private void isPsien() {
   }

   public void setNoRw(String norw) {
      this.TNoRawat.setText(norw);
      this.urlImage = this.Sequel.cariIsi("select url_image from asesmen_medis_mata_image_marking where no_rawat='" + norw + "' ");
      if (!this.urlImage.toString().equals((Object)null) && !this.urlImage.toString().equals("")) {
         this.imageAssesment("http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/" + this.urlImage.trim() + "");
      } else {
         this.imageAssesment("http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/masterimage/asesmen_medis_mata.png");
      }

   }

   public void isCek() {
      this.BtnSimpan.setEnabled(true);
   }

   void uploadImage(String FileName, String docpath) {
      try {
         File file = new File("tmpImageFreehand/" + FileName);
         byte[] data = new byte[(int)file.length()];
         data = FileUtils.readFileToByteArray(file);
         HttpClient httpClient = new DefaultHttpClient();
         HttpPost postRequest = new HttpPost("http://" + koneksiDB.HOSTHYBRIDWEB() + ":" + koneksiDB.PORTWEB() + "/" + koneksiDB.HYBRIDWEB() + "/imagefreehand/upload.php?doc=" + docpath);
         ByteArrayBody fileData = new ByteArrayBody(data, FileName);
         MultipartEntity reqEntity = new MultipartEntity(HttpMultipartMode.BROWSER_COMPATIBLE);
         reqEntity.addPart("file", fileData);
         postRequest.setEntity(reqEntity);
         httpClient.execute(postRequest);
         this.deleteFile();
      } catch (Exception var9) {
         System.out.println("Upload error" + var9);
      }

   }

   void deleteFile() {
      File file = new File("tmpImageFreehand");
      if (file.isDirectory()) {
         String[] myFiles = file.list();

         for(int i = 0; i < myFiles.length; ++i) {
            File myFile = new File(file, myFiles[i]);
            myFile.delete();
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
}
