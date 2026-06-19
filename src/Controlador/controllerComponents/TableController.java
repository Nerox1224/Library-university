package Controlador.controllerComponents;

import Modelo.ClasesInterfases.I_TableRow;
import javax.swing.JLabel;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class TableController <T extends I_TableRow>{
    
    private final JTable tabla;
    private final DefaultTableModel model;
    
    public TableController(String[] titulos,JTable tabla){
        model = new DefaultTableModel(null,titulos);
        this.tabla = tabla;
        tabla.setModel(model);
        hideColumnZero();
    }
    
    public void loadData(List<T> data){
        model.setRowCount(0);
        for(T item : data)
            model.addRow(item.row());
    }
    public void loadData(List<T> data, JLabel lbNumeroCopias){
        model.setRowCount(0);
        int numCopias = 0;
        numCopias = 0;
        for(var i : data){
            model.addRow(i.row());
            numCopias++;
        }
        lbNumeroCopias.setText("" + numCopias);
    }
    
    public void add(Object[] row){
        model.addRow(row);
    } 
    public void remove(int i){
        model.removeRow(i);
    }
    public void removeAll(){
        model.setRowCount(0);
    }
    
    private void hideColumnZero(){
        TableColumn columna = tabla.getColumnModel().getColumn(0);
        columna.setMinWidth(0);
        columna.setMaxWidth(0);
        columna.setWidth(0);
        columna.setPreferredWidth(0);
    }
    
    public void hideColumn(int column){
        
        TableColumn columna = tabla.getColumnModel().getColumn(column);
        columna.setMinWidth(0);
        columna.setMaxWidth(0);
        columna.setWidth(0);
        columna.setPreferredWidth(0);
    }
}
