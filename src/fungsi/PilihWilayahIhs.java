package fungsi;

import bridging.WilayahIhsService;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.util.function.Supplier;
import javax.swing.*;
import javax.swing.event.*;

/** Searchable dropdown: typing only filters region names, never calls an API per keystroke. */
public final class PilihWilayahIhs extends JPanel {
    private final JButton button=new JButton("Pilih wilayah...  \u25be");
    private final WilayahIhsService.Level level;
    private final Supplier<String> parent;
    private final Supplier<WilayahIhsService> service;
    private final Runnable changed;
    private WilayahIhsService.Item selected;
    private JPopupMenu popup;
    private long generation;

    public PilihWilayahIhs(WilayahIhsService.Level level,Supplier<String> parent,
            Supplier<WilayahIhsService> service,Runnable changed) {
        super(new BorderLayout()); this.level=level; this.parent=parent; this.service=service; this.changed=changed;
        button.setHorizontalAlignment(SwingConstants.LEFT); add(button,BorderLayout.CENTER);
        button.addActionListener(e->open());
    }
    public String code() { return selected==null?"":selected.code; }
    public String name() { return selected==null?"":selected.name; }
    public void clear() {
        generation++; selected=null; button.setText("Pilih wilayah...  \u25be"); button.setToolTipText(null);
        if(popup!=null) popup.setVisible(false);
    }
    @Override public void setEnabled(boolean value) {
        super.setEnabled(value);
        if(button!=null) button.setEnabled(value);
        if(!value && popup!=null) popup.setVisible(false);
    }
    private void open() {
        final String parentCode=parent.get();
        if(level!=WilayahIhsService.Level.PROVINSI && parentCode.isEmpty()) return;
        final long run=++generation;
        popup=new JPopupMenu(); popup.setLayout(new BorderLayout(5,5));
        JTextField search=new JTextField(); search.setToolTipText("Ketik nama wilayah atau kode");
        JPanel top=new JPanel(new BorderLayout(5,0)); top.add(new JLabel("Cari: "),BorderLayout.WEST); top.add(search,BorderLayout.CENTER);
        DefaultListModel<WilayahIhsService.Item> model=new DefaultListModel<>();
        JList<WilayahIhsService.Item> list=new JList<>(model); list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); list.setFixedCellHeight(24);
        JScrollPane scroll=new JScrollPane(list); scroll.setPreferredSize(new Dimension(Math.max(360,getWidth()-10),220));
        JTextArea info=new JTextArea(2,35); info.setEditable(false); info.setLineWrap(true); info.setWrapStyleWord(true); info.setBackground(getBackground());
        JButton reload=new JButton("Muat ulang"),choose=new JButton("Pilih");
        JPanel actions=new JPanel(new FlowLayout(FlowLayout.RIGHT,4,0)); actions.add(reload); actions.add(choose);
        JPanel bottom=new JPanel(new BorderLayout(4,4)); bottom.add(info,BorderLayout.CENTER); bottom.add(actions,BorderLayout.SOUTH);
        popup.add(top,BorderLayout.NORTH); popup.add(scroll,BorderLayout.CENTER); popup.add(bottom,BorderLayout.SOUTH);
        final List<WilayahIhsService.Item> items=new ArrayList<>();
        Runnable filter=()->{
            model.clear();
            String query=search.getText().trim().toLowerCase(Locale.ROOT);
            for(WilayahIhsService.Item item:items) if(item.name.toLowerCase(Locale.ROOT).contains(query) || item.code.contains(query)) model.addElement(item);
            if(!model.isEmpty()) list.setSelectedIndex(0);
            choose.setEnabled(!model.isEmpty());
        };
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter.run(); }
            public void removeUpdate(DocumentEvent e) { filter.run(); }
            public void changedUpdate(DocumentEvent e) { filter.run(); }
        });
        Runnable select=()->{
            WilayahIhsService.Item item=list.getSelectedValue();
            if(item==null || run!=generation || !parentCode.equals(parent.get())) return;
            selected=item; button.setText(item.toString()+"  \u25be"); button.setToolTipText(item.toString());
            popup.setVisible(false); changed.run();
        };
        choose.addActionListener(e->select.run());
        search.addActionListener(e->select.run());
        search.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) { if(e.getKeyCode()==KeyEvent.VK_DOWN && !model.isEmpty()) { list.requestFocusInWindow(); list.setSelectedIndex(0); } }
        });
        list.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { if(e.getClickCount()==2) select.run(); } });
        list.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER,0),"choose");
        list.getActionMap().put("choose",new AbstractAction() { @Override public void actionPerformed(ActionEvent e) { select.run(); } });
        class Loader {
            void load(boolean force) {
                reload.setEnabled(false); choose.setEnabled(false); search.setEnabled(false); items.clear(); model.clear(); info.setText("Memuat daftar wilayah...");
                new SwingWorker<WilayahIhsService.Result,Void>() {
                    @Override protected WilayahIhsService.Result doInBackground() throws Exception { return service.get().list(level,parentCode,force); }
                    @Override protected void done() {
                        if(run!=generation || !parentCode.equals(parent.get())) return;
                        try {
                            WilayahIhsService.Result data=get(); items.addAll(data.items);
                            info.setText(data.items.isEmpty()?"Tidak ada wilayah pada pilihan ini.":data.note); filter.run();
                        } catch(Exception e) { info.setText(WilayahIhsService.error(e)); }
                        reload.setEnabled(true); search.setEnabled(true); search.requestFocusInWindow();
                    }
                }.execute();
            }
        }
        Loader loader=new Loader(); reload.addActionListener(e->loader.load(true));
        popup.show(button,0,button.getHeight()); loader.load(false);
    }
}
