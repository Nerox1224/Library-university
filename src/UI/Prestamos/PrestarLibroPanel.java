package UI.Prestamos;

import Controlador.ControllerCliente;
import Controlador.ControllerLibro;
import Controlador.ControllerPrestamo;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Cliente;
import Modelo.Clases.LibroCopia;
import Principal.UserLogin;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestarLibroPanel extends javax.swing.JPanel {

    private final ControllerPrestamo controller = new ControllerPrestamo();
    private final ControllerCliente client = new ControllerCliente();
    private final ControllerLibro lib = new ControllerLibro();
    private final TableController<LibroCopia> controlTable;
    private final List<LibroCopia> librosPrestados = new ArrayList<>();
    
    public PrestarLibroPanel() {
        initComponents();
        txtIdPrestamo.setVisible(false);
        controlTable = new TableController<>(new String[] {"Id","Código","Titulo"},jTable1);
    }

    public final void loadData(){
        cbCliente.removeAllItems();
        cbLibro.removeAllItems();
        for (var i : client.loadData())
            cbCliente.addItem(i);
        for (var i: lib.loadCopy())
            cbLibro.addItem(i);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbLibro = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        cbCliente = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtCodeBusq = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        txtDNIBusq = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txtIdPrestamo = new javax.swing.JTextField();
        txtDNI = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        txtName = new javax.swing.JTextField();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        regiterLib = new javax.swing.JButton();
        btnSearchL = new javax.swing.JButton();
        btnRemove = new javax.swing.JButton();
        btnSearchC = new javax.swing.JButton();
        RegisterClient = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        btnLoan = new javax.swing.JButton();
        btnRemoveAll = new javax.swing.JButton();
        btnSearchC1 = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cbLibro.setBackground(new java.awt.Color(244, 244, 244));
        cbLibro.setBorder(null);
        cbLibro.setLightWeightPopupEnabled(false);
        add(cbLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 410, 340, 40));

        jLabel1.setText("DNI");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, -1, -1));

        cbCliente.setBackground(new java.awt.Color(244, 244, 244));
        cbCliente.setBorder(null);
        cbCliente.setLightWeightPopupEnabled(false);
        add(cbCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 340, 40));

        jLabel2.setText("Código: ");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, -1, -1));

        txtCodeBusq.setBackground(new java.awt.Color(244, 244, 244));
        txtCodeBusq.setBorder(null);
        add(txtCodeBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 360, 200, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 390, 200, 10));

        txtDNIBusq.setBackground(new java.awt.Color(244, 244, 244));
        txtDNIBusq.setBorder(null);
        add(txtDNIBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 110, 210, 30));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 450, 340, 10));

        jLabel3.setText("Nombre");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 110, -1, -1));

        jLabel4.setText("Libros");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 330, -1, -1));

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 160, -1, 420));

        txtIdPrestamo.setEditable(false);
        txtIdPrestamo.setEnabled(false);
        add(txtIdPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 80, 60, -1));

        txtDNI.setEditable(false);
        txtDNI.setBackground(new java.awt.Color(244, 244, 244));
        txtDNI.setBorder(null);
        txtDNI.setEnabled(false);
        add(txtDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 40, 210, 30));

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 70, 210, 10));

        txtName.setEditable(false);
        txtName.setBackground(new java.awt.Color(244, 244, 244));
        txtName.setBorder(null);
        txtName.setEnabled(false);
        add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 100, 210, 30));

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 130, 210, 10));

        jLabel5.setText("Cliente");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 80, -1, -1));

        jLabel6.setText("DNI");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 50, -1, -1));

        regiterLib.setBackground(new java.awt.Color(204, 204, 204));
        regiterLib.setText("Registrar");
        regiterLib.setBorderPainted(false);
        regiterLib.setFocusPainted(false);
        regiterLib.addActionListener(this::regiterLibActionPerformed);
        add(regiterLib, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 470, 230, 30));

        btnSearchL.setBackground(new java.awt.Color(204, 204, 204));
        btnSearchL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Buscar.png"))); // NOI18N
        btnSearchL.setBorderPainted(false);
        btnSearchL.setFocusPainted(false);
        btnSearchL.addActionListener(this::btnSearchLActionPerformed);
        add(btnSearchL, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 70, 30));

        btnRemove.setBackground(new java.awt.Color(204, 204, 204));
        btnRemove.setText("Quitar libro de la lista");
        btnRemove.setBorderPainted(false);
        btnRemove.setFocusPainted(false);
        btnRemove.addActionListener(this::btnRemoveActionPerformed);
        add(btnRemove, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 600, 210, 30));

        btnSearchC.setBackground(new java.awt.Color(204, 204, 204));
        btnSearchC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Buscar.png"))); // NOI18N
        btnSearchC.setBorderPainted(false);
        btnSearchC.setFocusPainted(false);
        btnSearchC.addActionListener(this::btnSearchCActionPerformed);
        add(btnSearchC, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 110, 70, 30));

        RegisterClient.setBackground(new java.awt.Color(204, 204, 204));
        RegisterClient.setText("Registrar");
        RegisterClient.setBorderPainted(false);
        RegisterClient.setFocusPainted(false);
        RegisterClient.addActionListener(this::RegisterClientActionPerformed);
        add(RegisterClient, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 210, 230, 30));

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 210, 10));

        jSeparator6.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 340, 10));

        btnLoan.setBackground(new java.awt.Color(204, 204, 204));
        btnLoan.setText("PrestarLibro");
        btnLoan.setBorderPainted(false);
        btnLoan.setFocusPainted(false);
        btnLoan.addActionListener(this::btnLoanActionPerformed);
        add(btnLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 590, 430, 60));

        btnRemoveAll.setBackground(new java.awt.Color(204, 204, 204));
        btnRemoveAll.setText("Quitar todos los libros");
        btnRemoveAll.setBorderPainted(false);
        btnRemoveAll.setFocusPainted(false);
        btnRemoveAll.addActionListener(this::btnRemoveAllActionPerformed);
        add(btnRemoveAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 600, 210, 30));

        btnSearchC1.setBackground(new java.awt.Color(204, 204, 204));
        btnSearchC1.setText("Limpiar cliente");
        btnSearchC1.setToolTipText("");
        btnSearchC1.setBorderPainted(false);
        btnSearchC1.setFocusPainted(false);
        btnSearchC1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSearchC1.addActionListener(this::btnSearchC1ActionPerformed);
        add(btnSearchC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 80, 120, 50));
    }// </editor-fold>//GEN-END:initComponents

    private void regiterLibActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regiterLibActionPerformed
        LibroCopia l = (LibroCopia)cbLibro.getSelectedItem();
        if(l.getEstado().equals("Disponible"))
            if(!librosPrestados.contains(l)){
                librosPrestados.add(l);
                controlTable.add(l.row());
            }
            else
                JOptionPane.showMessageDialog(this, "El libro ya fue añadido","Error",JOptionPane.ERROR_MESSAGE);
        else
            JOptionPane.showMessageDialog(this, "El libro no se encuentra disponible","Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_regiterLibActionPerformed

    private void btnSearchLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchLActionPerformed
        List<LibroCopia> list = lib.findCopyByCode(txtCodeBusq.getText());
        if(list.isEmpty())
            JOptionPane.showMessageDialog(this, "Complete el campo de busqueda.","Error",JOptionPane.ERROR_MESSAGE);
        else{
            cbLibro.removeAllItems();
            for (var i: list)
                cbLibro.addItem(i);
        }
    }//GEN-LAST:event_btnSearchLActionPerformed

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        controlTable.remove(row);
        librosPrestados.remove(row);
        JOptionPane.showMessageDialog(this, "Libro removido de la lista de prestamos","Remover",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void btnSearchCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchCActionPerformed
        List<Cliente> list = client.find("DNI", txtDNIBusq.getText(),"");
        if(list.isEmpty())
            JOptionPane.showMessageDialog(this, "Complete el campo de busqueda.","Error",JOptionPane.ERROR_MESSAGE);
        else{
            cbCliente.removeAllItems();
            for (var i : list)
                cbCliente.addItem(i);
        }
    }//GEN-LAST:event_btnSearchCActionPerformed

    private void RegisterClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterClientActionPerformed
        Cliente c = (Cliente)cbCliente.getSelectedItem();
        if(!c.getAcceso().equals("Disponible"))
            JOptionPane.showMessageDialog(this, "El cliente tiene el acceso restringido al prestamo de libros. (Mora pendiente)");
        else{
          txtIdPrestamo.setText("" + c.getIdC());
          txtDNI.setText(c.getDNI());
          txtName.setText(c.getNombre());
        }
    }//GEN-LAST:event_RegisterClientActionPerformed

    private void btnLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoanActionPerformed
        Object rs = controller.loan(librosPrestados,txtIdPrestamo.getText());
        if(rs instanceof Boolean){
            loadData();
            
            txtIdPrestamo.setText("");
            txtDNI.setText("");
            txtName.setText("");
            controlTable.removeAll();
            JOptionPane.showMessageDialog(this, "El prestamo se realizo con exito.","Información",JOptionPane.INFORMATION_MESSAGE);
        }
        else
            JOptionPane.showMessageDialog(this, rs.toString(),"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnLoanActionPerformed

    private void btnRemoveAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveAllActionPerformed
        controlTable.removeAll();
    }//GEN-LAST:event_btnRemoveAllActionPerformed

    private void btnSearchC1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchC1ActionPerformed
        txtIdPrestamo.setText("");
        txtDNI.setText("");
        txtName.setText("");
    }//GEN-LAST:event_btnSearchC1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton RegisterClient;
    private javax.swing.JButton btnLoan;
    private javax.swing.JButton btnRemove;
    private javax.swing.JButton btnRemoveAll;
    private javax.swing.JButton btnSearchC;
    private javax.swing.JButton btnSearchC1;
    private javax.swing.JButton btnSearchL;
    private javax.swing.JComboBox<Cliente> cbCliente;
    private javax.swing.JComboBox<LibroCopia> cbLibro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton regiterLib;
    private javax.swing.JTextField txtCodeBusq;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtDNIBusq;
    private javax.swing.JTextField txtIdPrestamo;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables
}
