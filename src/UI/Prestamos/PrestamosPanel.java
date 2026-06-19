package UI.Prestamos;

import Controlador.ControllerPrestamo;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Prestamo;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestamosPanel extends javax.swing.JPanel {
    private final ControllerPrestamo controller = new ControllerPrestamo();
    private final TableController<Prestamo> controlTable;
    
    public PrestamosPanel() {
        initComponents();
        controlTable = new TableController<>(new String[] {"IdPrestamo","IdCliente","DNI","Cliente","FechaPrestamo","FechaLimite","FechaDevuelto","Mora","EstadoMora"},jTable1);
        controlTable.hideColumn(1);
    }
    
    public void loadData(){
        controlTable.loadData(controller.loadData());
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        btnDeleteLoan = new javax.swing.JButton();
        btnViewDetails = new javax.swing.JButton();
        btnReturnLoan = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDNIBusq = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();
        btnViewAll = new javax.swing.JButton();
        btnPayLoan = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, 780, 660));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDeleteLoan.setBackground(new java.awt.Color(204, 204, 204));
        btnDeleteLoan.setText("Eliminar prestamo");
        btnDeleteLoan.setBorderPainted(false);
        btnDeleteLoan.setFocusPainted(false);
        btnDeleteLoan.addActionListener(this::btnDeleteLoanActionPerformed);
        jPanel1.add(btnDeleteLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 590, 230, 30));

        btnViewDetails.setBackground(new java.awt.Color(204, 204, 204));
        btnViewDetails.setText("Detalles del prestamo");
        btnViewDetails.setBorderPainted(false);
        btnViewDetails.setFocusPainted(false);
        btnViewDetails.addActionListener(this::btnViewDetailsActionPerformed);
        jPanel1.add(btnViewDetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 230, 30));

        btnReturnLoan.setBackground(new java.awt.Color(204, 204, 204));
        btnReturnLoan.setText("Devolver prestamo");
        btnReturnLoan.setBorderPainted(false);
        btnReturnLoan.setFocusPainted(false);
        btnReturnLoan.addActionListener(this::btnReturnLoanActionPerformed);
        jPanel1.add(btnReturnLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, 230, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconLoan_1.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 210, 250));

        jLabel2.setText("DNI");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, -1, -1));

        txtDNIBusq.setBackground(new java.awt.Color(244, 244, 244));
        txtDNIBusq.setBorder(null);
        jPanel1.add(txtDNIBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 170, 30));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Buscar.png"))); // NOI18N
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 330, 50, 30));

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 170, 10));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Visualizar todos los prestamos");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel1.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 230, 30));

        btnPayLoan.setBackground(new java.awt.Color(204, 204, 204));
        btnPayLoan.setText("Pagar Mora");
        btnPayLoan.setBorderPainted(false);
        btnPayLoan.setFocusPainted(false);
        btnPayLoan.addActionListener(this::btnPayLoanActionPerformed);
        jPanel1.add(btnPayLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, 230, 30));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 290, 660));
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteLoanActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        int id = (Integer)jTable1.getValueAt(row, 0);
        if(!controller.deleteLoan(id,controller.loanDetail(id))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!","Eliminado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDeleteLoanActionPerformed

    private void btnViewDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewDetailsActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una prestamo para cer su información detallada.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        DetallePrestamo dt = new DetallePrestamo(this, controller, (Integer)jTable1.getValueAt(row, 0));
        dt.setVisible(true);
    }//GEN-LAST:event_btnViewDetailsActionPerformed

    private void btnReturnLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnLoanActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar el prestamo a devolver.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Todo listo para la devolución?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        int id_prestamo = (Integer)jTable1.getValueAt(row, 0);
        int id_cliente = (Integer)jTable1.getValueAt(row, 1);
        Object rs = controller.returnLoan(id_prestamo,id_cliente,controller.loanDetail(id_prestamo),jTable1.getValueAt(row, 6));
        
        if(rs instanceof Boolean){
            loadData();
            JOptionPane.showMessageDialog(this,"Prestamo devuelto con exito","Devolución",JOptionPane.INFORMATION_MESSAGE);
        }
        else
            JOptionPane.showMessageDialog(this,rs,"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnReturnLoanActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Prestamo> list = controller.findByDNI(txtDNIBusq.getText());
        controlTable.loadData(list);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        loadData();
    }//GEN-LAST:event_btnViewAllActionPerformed

    private void btnPayLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayLoanActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar el prestamo a devolver.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Desea saldar la mora del prestamo?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(controller.Pay((Integer)jTable1.getValueAt(row, 0),(Integer)jTable1.getValueAt(row, 1))){
            JOptionPane.showMessageDialog(this, "Mora pagada","Pago",JOptionPane.INFORMATION_MESSAGE);
            loadData();
        }
        else
            JOptionPane.showMessageDialog(this, "Error al pagar la mora.","Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnPayLoanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeleteLoan;
    private javax.swing.JButton btnPayLoan;
    private javax.swing.JButton btnReturnLoan;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JButton btnViewDetails;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtDNIBusq;
    // End of variables declaration//GEN-END:variables
}
