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
 * Renderer tabel registrasi periksa dengan highlight hijau untuk baris yang sudah memiliki SEP BPJS.
 */
public class WarnaTableReg extends DefaultTableCellRenderer {
    private static final Color ROW_ODD_BG = new Color(255, 244, 244);
    private static final Color ROW_EVEN_BG = new Color(255, 255, 255);
    private static final Color DEFAULT_FG = new Color(50, 50, 50);
    private static final Color SEP_BG = new Color(180, 240, 180);
    private final int sepColumn;

    public WarnaTableReg() {
        this(24);
    }

    public WarnaTableReg(int sepColumn) {
        this.sepColumn = sepColumn;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (row % 2 == 1) {
            component.setBackground(ROW_ODD_BG);
        } else {
            component.setBackground(ROW_EVEN_BG);
        }
        if (!isSelected) {
            component.setForeground(DEFAULT_FG);
        }
        if (!getModelCellText(table, row, sepColumn).isEmpty()) {
            component.setBackground(SEP_BG);
            if (!isSelected) {
                component.setForeground(DEFAULT_FG);
            }
        }
        return component;
    }

    private String getModelCellText(JTable table, int viewRow, int modelCol) {
        int modelRow = table.convertRowIndexToModel(viewRow);
        if (modelRow < 0 || modelRow >= table.getModel().getRowCount() || modelCol < 0 || modelCol >= table.getModel().getColumnCount()) {
            return "";
        }
        Object cellValue = table.getModel().getValueAt(modelRow, modelCol);
        return cellValue == null ? "" : cellValue.toString().trim();
    }
}
