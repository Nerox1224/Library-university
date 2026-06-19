package UI.Libros;

import Controlador.ControllerLibro;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.LibroCopia;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class CopiaPanel extends javax.swing.JDialog {
    
    private final ControllerLibro controller;
    private final TableController<LibroCopia> data;
    private final int id;
    
    public CopiaPanel(JPanel p, int id, ControllerLibro controller){
        super((JFrame) SwingUtilities.getWindowAncestor(p), true);
        initComponents();
        setResizable(false);
        setLocationRelativeTo(null);
        this.id = id;
        data = new TableController<>(new String[] {"Id","Código","Titulo","Editorial","Estado"},jTable1);
        this.controller = controller;
        data.loadData(controller.loadCopy(id),lbNumeroCopias);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnDelete = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lbNumeroCopias = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 780, 470));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar registro");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        jPanel1.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, 770, 30));

        jLabel1.setText("Número de copias : ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, -1, -1));

        lbNumeroCopias.setText("0");
        jPanel1.add(lbNumeroCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 20, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 560));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro? si elimina el último, la proxima copia recibe su código.","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
            != JOptionPane.YES_OPTION) return;

        if(!controller.deleteCopy((Integer)jTable1.getValueAt(row, 0))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        data.loadData(controller.loadCopy(id),lbNumeroCopias);
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!","Eliminado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDeleteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbNumeroCopias;
    // End of variables declaration//GEN-END:variables
}
