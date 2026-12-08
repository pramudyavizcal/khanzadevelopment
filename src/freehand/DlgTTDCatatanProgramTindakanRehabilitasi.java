/* Decompiler 513ms, total 910ms, lines 337 */
package freehand;

import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.AWTException;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.border.LineBorder;
import javax.swing.text.Highlighter;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.ByteArrayBody;
import org.apache.http.impl.client.DefaultHttpClient;
import widget.Button;
import widget.InternalFrame;
import widget.Label;
import widget.PanelBiasa;
import widget.TextBox;
import widget.panelisi;

public class DlgTTDCatatanProgramTindakanRehabilitasi extends JDialog {
   private Connection koneksi = koneksiDB.condb();
   private sekuel Sequel = new sekuel();
   private String username = "";
   private validasi Valid = new validasi();
   private PreparedStatement ps;
   private ResultSet rs;
   private int index = 0;
   private Point[] arr = new Point[100000];
   private BufferedImage img;
   private Button BtnHapus;
   private Button BtnKeluar;
   private Button BtnSimpan;
   private PanelBiasa FormInput;
   private TextBox TNoRM;
   private TextBox TNoRw;
   private InternalFrame internalFrame1;
   private Label jLabel3;
   private Label jLabel4;
   private panelisi panelGlass8;
   private panelisi panelGlass9;

   public DlgTTDCatatanProgramTindakanRehabilitasi(Frame parent, boolean modal) {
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
      this.TNoRM = new TextBox();
      this.jLabel4 = new Label();
      this.TNoRw = new TextBox();
      this.panelGlass9 = new panelisi();
      this.panelGlass8 = new panelisi();
      this.BtnSimpan = new Button();
      this.BtnHapus = new Button();
      this.BtnKeluar = new Button();
      this.setDefaultCloseOperation(2);
      this.setUndecorated(true);
      this.setResizable(false);
      this.addWindowListener(new WindowAdapter() {
         public void windowActivated(WindowEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.formWindowActivated(evt);
         }
      });
      this.internalFrame1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(240, 245, 235)), ".:[ Tanda Tangan Hak dan Kewajiban ]:.", 0, 0, new Font("Helvetica Neue", 0, 13), new Color(70, 70, 70)));
      this.internalFrame1.setName("internalFrame1");
      this.internalFrame1.setPreferredSize(new Dimension(300, 300));
      this.internalFrame1.setLayout(new BorderLayout(1, 1));
      this.FormInput.setName("FormInput");
      this.FormInput.setPreferredSize(new Dimension(865, 60));
      this.FormInput.setLayout((LayoutManager)null);
      this.jLabel3.setText("No. RM :");
      this.jLabel3.setName("jLabel3");
      this.FormInput.add(this.jLabel3);
      this.jLabel3.setBounds(0, 10, 65, 23);
      this.TNoRM.setEditable(false);
      this.TNoRM.setHighlighter((Highlighter)null);
      this.TNoRM.setName("TNoRM");
      this.FormInput.add(this.TNoRM);
      this.TNoRM.setBounds(70, 10, 130, 23);
      this.jLabel4.setText("No. Rawat :");
      this.jLabel4.setName("jLabel4");
      this.FormInput.add(this.jLabel4);
      this.jLabel4.setBounds(200, 10, 65, 23);
      this.TNoRw.setEditable(false);
      this.TNoRw.setHighlighter((Highlighter)null);
      this.TNoRw.setName("TNoRw");
      this.FormInput.add(this.TNoRw);
      this.TNoRw.setBounds(270, 10, 130, 23);
      this.internalFrame1.add(this.FormInput, "First");
      this.FormInput.getAccessibleContext().setAccessibleName("");
      this.FormInput.getAccessibleContext().setAccessibleDescription("");
      this.panelGlass9.setBorder(new LineBorder(new Color(0, 0, 0), 0, true));
      this.panelGlass9.setName("panelGlass9");
      this.panelGlass9.setPreferredSize(new Dimension(800, 500));
      this.panelGlass9.addMouseMotionListener(new MouseMotionAdapter() {
         public void mouseDragged(MouseEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.panelGlass9MouseDragged(evt);
         }
      });
      this.panelGlass9.addMouseListener(new MouseAdapter() {
         public void mouseReleased(MouseEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.panelGlass9MouseReleased(evt);
         }
      });
      this.panelGlass9.setLayout(new FlowLayout(0, 5, 9));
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
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnSimpanActionPerformed(evt);
         }
      });
      this.BtnSimpan.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnSimpanKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnSimpan);
      this.BtnHapus.setIcon(new ImageIcon(this.getClass().getResource("/picture/stop_f2.png")));
      this.BtnHapus.setMnemonic('H');
      this.BtnHapus.setText("Hapus");
      this.BtnHapus.setToolTipText("Alt+H");
      this.BtnHapus.setName("BtnHapus");
      this.BtnHapus.setPreferredSize(new Dimension(100, 30));
      this.BtnHapus.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnHapusActionPerformed(evt);
         }
      });
      this.BtnHapus.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnHapusKeyPressed(evt);
         }
      });
      this.panelGlass8.add(this.BtnHapus);
      this.BtnKeluar.setIcon(new ImageIcon(this.getClass().getResource("/picture/cross.png")));
      this.BtnKeluar.setMnemonic('T');
      this.BtnKeluar.setToolTipText("Alt+T");
      this.BtnKeluar.setName("BtnKeluar");
      this.BtnKeluar.setPreferredSize(new Dimension(50, 30));
      this.BtnKeluar.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnKeluarActionPerformed(evt);
         }
      });
      this.BtnKeluar.addKeyListener(new KeyAdapter() {
         public void keyPressed(KeyEvent evt) {
            DlgTTDCatatanProgramTindakanRehabilitasi.this.BtnKeluarKeyPressed(evt);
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
         Logger.getLogger(DlgTTDCatatanProgramTindakanRehabilitasi.class.getName()).log(Level.SEVERE, (String)null, var7);
      }

      new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
      BufferedImage Image = r.createScreenCapture(this.panelGlass9.bounds());

      try {
         ImageIO.write(Image, "png", new File("tmpImageFreehand/ttdtindakanrehab" + this.TNoRM.getText() + "" + this.TNoRw.getText().replaceAll("/", "") + ".png"));
      } catch (IOException var6) {
         Logger.getLogger(DlgTTDCatatanProgramTindakanRehabilitasi.class.getName()).log(Level.SEVERE, (String)null, var6);
      }

      this.uploadImage("ttdtindakanrehab" + this.TNoRM.getText() + "" + this.TNoRw.getText().replaceAll("/", "") + ".png", "imagefreehand/tindakanrehab");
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

   private void BtnHapusActionPerformed(ActionEvent evt) {
      System.out.println(this.index);
      this.repaint();
   }

   private void BtnHapusKeyPressed(KeyEvent evt) {
   }

   private void panelGlass9MouseDragged(MouseEvent evt) {
      this.arr[this.index] = new Point(evt.getXOnScreen(), evt.getYOnScreen());
      ++this.index;
      Graphics g = this.getGraphics();
      Graphics2D g2d = (Graphics2D)g;
      g2d.setStroke(new BasicStroke(3.0F));
      g2d.setColor(Color.black);

      for(int i = 0; i < this.index - 1; ++i) {
         g2d.drawLine(this.arr[i].x, this.arr[i].y, this.arr[i + 1].x, this.arr[i + 1].y);
      }

   }

   private void panelGlass9MouseReleased(MouseEvent evt) {
      this.arr = new Point[100000];
      this.index = 0;
   }

   public static void main(String[] args) {
      EventQueue.invokeLater(() -> {
         DlgTTDCatatanProgramTindakanRehabilitasi dialog = new DlgTTDCatatanProgramTindakanRehabilitasi(new JFrame(), true);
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

   public void setNoRm(String noRm, String norwt) {
      this.TNoRM.setText(noRm);
      this.TNoRw.setText(norwt);
      this.isPsien();
   }

   public void isCek() {
      this.BtnSimpan.setEnabled(true);
   }

   void uploadImage(String FileName, String docpath) {
      try {
         docpath = "tindakanrehab";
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
}
