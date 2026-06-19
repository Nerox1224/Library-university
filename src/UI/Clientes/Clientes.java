package UI.Clientes;

import Controlador.ControllerCliente;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Cliente;
import UI.Clientes.Update.ActualizacionCliente;
import java.util.List;
import javax.swing.JOptionPane;

public class Clientes extends javax.swing.JPanel {
    private final ControllerCliente controller = new ControllerCliente();
    private final TableController<Cliente> controlTable;
    private final String[] formBusq = {"DNI","Nombre","Acceso"};
    
    public Clientes() {
        initComponents();
        
        controlTable = new TableController<>(new String[] {"idc","ID","DNI","Nombre","Correo","Celular","Acceso"}, jTable1);
        for(var i : formBusq)
            cbBusqueda.addItem(i);
    }
    
    public void loadData(){
        controlTable.loadData(controller.loadData());
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnReturnAccess = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JSeparator();
        btnBuscar = new javax.swing.JButton();
        txtBusq = new javax.swing.JTextField();
        cbAccesoBusq = new javax.swing.JComboBox<>();
        cbBusqueda = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        btnViewAll = new javax.swing.JButton();
        tableModify = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDNI = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        btnRegister = new javax.swing.JButton();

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 730, 670));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Modificación de datos"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnUpdate.setBackground(new java.awt.Color(204, 204, 204));
        btnUpdate.setText("Actualizar datos");
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        jPanel2.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 130, 30));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        jPanel2.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 130, 30));

        btnReturnAccess.setBackground(new java.awt.Color(204, 204, 204));
        btnReturnAccess.setText("Retornar acceso");
        btnReturnAccess.setBorderPainted(false);
        btnReturnAccess.setFocusPainted(false);
        btnReturnAccess.addActionListener(this::btnReturnAccessActionPerformed);
        jPanel2.add(btnReturnAccess, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 240, 130, 30));

        jSeparator4.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, 180, 10));

        btnBuscar.setBackground(new java.awt.Color(204, 204, 204));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorderPainted(false);
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        jPanel2.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, 130, 30));

        txtBusq.setBackground(new java.awt.Color(242, 242, 242));
        txtBusq.setBorder(null);
        jPanel2.add(txtBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 180, 30));

        cbAccesoBusq.setBackground(new java.awt.Color(242, 242, 242));
        cbAccesoBusq.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "Restringido" }));
        cbAccesoBusq.setBorder(null);
        cbAccesoBusq.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.add(cbAccesoBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 180, 30));

        cbBusqueda.setBackground(new java.awt.Color(242, 242, 242));
        cbBusqueda.setBorder(null);
        cbBusqueda.addActionListener(this::cbBusquedaActionPerformed);
        jPanel2.add(cbBusqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 30, 110, -1));

        jLabel8.setText("Buscar por");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Mostar registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel2.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 160, 130, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, 270, 320));

        tableModify.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("DNI");
        tableModify.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        txtDNI.setBackground(new java.awt.Color(242, 242, 242));
        txtDNI.setBorder(null);
        tableModify.add(txtDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 180, 30));

        jLabel2.setText("Nombre");
        tableModify.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));

        txtNombre.setBackground(new java.awt.Color(242, 242, 242));
        txtNombre.setBorder(null);
        tableModify.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 180, 30));

        jLabel3.setText("Apellido");
        tableModify.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        txtApellido.setBackground(new java.awt.Color(242, 242, 242));
        txtApellido.setBorder(null);
        tableModify.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 180, 30));

        jLabel4.setText("Correo");
        tableModify.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));

        txtCorreo.setBackground(new java.awt.Color(242, 242, 242));
        txtCorreo.setBorder(null);
        tableModify.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 180, 30));

        jLabel5.setText("Celular");
        tableModify.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        txtCelular.setBackground(new java.awt.Color(242, 242, 242));
        txtCelular.setBorder(null);
        tableModify.add(txtCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 180, 30));

        jSeparator3.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 180, 10));

        jSeparator5.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 180, 10));

        jSeparator6.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 180, 10));

        jSeparator9.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator9.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator9, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 200, 180, 10));

        jSeparator10.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator10.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator10, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 180, 10));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        tableModify.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 220, 130, 30));

        jPanel1.add(tableModify, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 320, 270));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 20, 340, 660));
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para actualizar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        Cliente u = controller.findById((int)jTable1.getValueAt(row, 1));
        ActualizacionCliente au = new ActualizacionCliente(this, u, controller);
        au.setVisible(true);
        if(au.actualizado != null){
            if(au.actualizado instanceof Boolean){
                JOptionPane.showMessageDialog(this, "Datos actualizados con exito");
                controlTable.loadData(controller.loadData());
            }
            else
                JOptionPane.showMessageDialog(this, au.actualizado.toString(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
            != JOptionPane.YES_OPTION) return;

        if(!controller.delete(Integer.parseInt(jTable1.getValueAt(row, 1).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!","Eliminado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnReturnAccessActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnAccessActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para cambiar su estado.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(JOptionPane.showConfirmDialog(this,"¿Seguro de cambiar el estado del usuario?","Pregunta",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
            != JOptionPane.YES_OPTION) return;

        if(jTable1.getValueAt(row, 6).toString().equals("Disponible")){
            JOptionPane.showMessageDialog(this, "El usuario aun cuenta con con permiso para rentar libros.","Información",JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if(!controller.grantAccess(Integer.parseInt(jTable1.getValueAt(row, 0).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"El estado cambio correcctamente!","Acceso retornado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReturnAccessActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        List<Cliente> lista = controller.find(cbBusqueda.getSelectedItem().toString(), txtBusq.getText(),cbAccesoBusq.getSelectedItem().toString());
        if(lista == null)
            JOptionPane.showMessageDialog(this, "DNI invalido");
        else if(lista.isEmpty()) 
            JOptionPane.showMessageDialog(this, "No se encontro ningun resultado");
        else 
            controlTable.loadData(lista);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void cbBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbBusquedaActionPerformed
        switch (cbBusqueda.getSelectedIndex()) {
            case 2 -> {
                cbAccesoBusq.setVisible(true);
                txtBusq.setVisible(false);
            }
            default -> {
                txtBusq.setVisible(true);
                cbAccesoBusq.setVisible(false);
            }
        }
    }//GEN-LAST:event_cbBusquedaActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Cliente c = new Cliente("Disponible",-1,-1,txtDNI.getText(), txtNombre.getText(), txtApellido.getText(), txtCorreo.getText(), txtCelular.getText());
        Object reg = controller.register(c);
        if(reg instanceof Boolean){
            controlTable.loadData(controller.loadData());
            txtDNI.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtCorreo.setText("");
            txtCelular.setText("");
        }
        else{
            JOptionPane.showMessageDialog(this, reg.toString(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        controlTable.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnReturnAccess;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JComboBox<String> cbAccesoBusq;
    private javax.swing.JComboBox<String> cbBusqueda;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel tableModify;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtBusq;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
