package com.partials;
import javax.swing.JTable;
import javax.swing.table.TableModel;


public class cTable extends JTable {

  public cTable(TableModel dm)
  {
    super(dm);
    setFont( cFont.fontteksisi );
    getTableHeader().setFont(cFont.fonttabeljudul);
    getTableHeader().setBackground( cColor.BLUE );
    getTableHeader().setForeground( cColor.WHITE );
    getTableHeader().setBorder(null);
    setBorder(null);
    setRowHeight(30);
    getTableHeader().setReorderingAllowed(false);
    setShowVerticalLines(false);
    setShowHorizontalLines(false);
    setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    setDragEnabled(true);
    setSelectionBackground(cColor.RED);
    setSelectionForeground(cColor.WHITE);
  }

  @Override
  public boolean isCellEditable(int row, int column){
    return false;
  }
  

  /** Menyembunyikan kolom (misalnya kolom ID) tanpa menghapus datanya. */
  public void sembunyikanKolom(int... indeksKolom)
  {
    for (int i : indeksKolom) {
      if (i < getColumnModel().getColumnCount()) {
        getColumnModel().getColumn(i).setMinWidth(0);
        getColumnModel().getColumn(i).setMaxWidth(0);
        getColumnModel().getColumn(i).setWidth(0);
      }
    }
  }

  /** Nilai kolom tertentu dari baris yang dipilih, atau null jika belum ada baris dipilih. */
  public Object nilaiTerpilih(int kolom)
  {
    int baris = getSelectedRow();
    if (baris < 0) {
      return null;
    }
    return getModel().getValueAt(convertRowIndexToModel(baris), kolom);
  }
}
