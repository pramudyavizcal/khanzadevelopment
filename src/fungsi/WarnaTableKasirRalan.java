/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Owner
 */
public class WarnaTableKasirRalan extends DefaultTableCellRenderer {
    private static final Color ROW_ODD_BG = new Color(255, 244, 244);
    private static final Color ROW_EVEN_BG = new Color(255, 255, 255);
    private static final Color DEFAULT_FG = new Color(50, 50, 50);
    private static final Color SEP_BG = new Color(180, 240, 180);
    private final boolean aktifkanWarnaRalan;

    /**
     * Membuat renderer tabel kasir ralan dengan pewarnaan status dan SEP aktif.
     */
    public WarnaTableKasirRalan() {
        this(true);
    }

    /**
     * Membuat renderer tabel kasir ralan.
     * @param aktifkanWarnaRalan true untuk mengaktifkan pewarnaan status layanan/bayar
     */
    public WarnaTableKasirRalan(boolean aktifkanWarnaRalan) {
        this.aktifkanWarnaRalan = aktifkanWarnaRalan;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (row % 2 == 1){
            component.setBackground(ROW_ODD_BG);
        }else{
            component.setBackground(ROW_EVEN_BG);
        }
        if (!isSelected) {
            component.setForeground(DEFAULT_FG);
        }
        if (!getModelCellText(table, row, 20).isEmpty()) {
            component.setBackground(SEP_BG);
            if (!isSelected) {
                component.setForeground(DEFAULT_FG);
            }
        }
        if (aktifkanWarnaRalan) {
            String status = getModelCellText(table, row, 10);
            if(status.equals("Sudah")){
                component.setBackground(new Color(200,0,0));
                component.setForeground(new Color(255,230,230));
            }else if(status.equals("Batal")){
                component.setBackground(new Color(255,243,109));
                component.setForeground(new Color(120,110,50));
            }else if(status.equals("Dirujuk")||status.equals("Meninggal")||status.equals("Pulang Paksa")){
                component.setBackground(new Color(152,152,156));
                component.setForeground(new Color(245,245,255));
            }else if(status.equals("Dirawat")){
                component.setBackground(new Color(119,221,119));
                component.setForeground(new Color(245,255,245));
            }
            if(getModelCellText(table, row, 15).equals("Sudah Bayar")){
                component.setBackground(new Color(50,50,50));
                component.setForeground(new Color(255,255,255));
            }
        }
        return component;
    }

    private String getModelCellText(JTable table, int viewRow, int modelCol) {
        int modelRow = table.convertRowIndexToModel(viewRow);
        if (modelRow < 0 || modelRow >= table.getModel().getRowCount() || modelCol >= table.getModel().getColumnCount()) {
            return "";
        }
        Object cellValue = table.getModel().getValueAt(modelRow, modelCol);
        return cellValue == null ? "" : cellValue.toString().trim();
    }

}
