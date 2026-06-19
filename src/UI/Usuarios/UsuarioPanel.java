package UI.Usuarios;

import Controlador.ControllerUsuario;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Usuario;
import Modelo.Clases.Rol;
import Servicios.HelpClases.PasswordHash;
import UI.Usuarios.Update.ActualizacionUsuario;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioPanel extends javax.swing.JPanel {
    private final ControllerUsuario controller = new ControllerUsuario();
    private final TableController<Usuario> controlTable;
    private final String[] formBusq = {"DNI","Nombre","Rol","Estado"};

    public UsuarioPanel() {
        initComponents();
        controlTable = new TableController<>(new String[] {"idu","ID","DNI","Nombre","Correo","Celular","Rol","Estado"},jTable1);
        
        for(var f : formBusq)
            cbBusqueda.addItem(f);
        cbEstadoBusq.addItem("Activo");
        cbEstadoBusq.addItem("Inactivo");
        
        for(var o : controller.loadRol()){
            cbRol.addItem(o);
            cbRolBusq.addItem(o);
        }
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
        btnBajar = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        txtBusq = new javax.swing.JTextField();
        cbRolBusq = new javax.swing.JComboBox<>();
        cbBusqueda = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cbEstadoBusq = new javax.swing.JComboBox<>();
        btnViewAllData = new javax.swing.JButton();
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
        jLabel6 = new javax.swing.JLabel();
        txtHash = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cbRol = new javax.swing.JComboBox<>();
        btnRegister = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 760, 660));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Modificación de datos"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnUpdate.setBackground(new java.awt.Color(204, 204, 204));
        btnUpdate.setText("Actualizar datos");
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        jPanel2.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 270, 130, 30));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        jPanel2.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 130, 30));

        btnBajar.setBackground(new java.awt.Color(204, 204, 204));
        btnBajar.setText("Dar de baja");
        btnBajar.setBorderPainted(false);
        btnBajar.setFocusPainted(false);
        btnBajar.addActionListener(this::btnBajarActionPerformed);
        jPanel2.add(btnBajar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 130, 30));

        jSeparator4.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, 180, 10));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel2.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 130, 30));

        txtBusq.setBackground(new java.awt.Color(242, 242, 242));
        txtBusq.setBorder(null);
        jPanel2.add(txtBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 180, 30));

        cbRolBusq.setBackground(new java.awt.Color(242, 242, 242));
        cbRolBusq.setBorder(null);
        cbRolBusq.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.add(cbRolBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 180, 30));

        cbBusqueda.addActionListener(this::cbBusquedaActionPerformed);
        jPanel2.add(cbBusqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 30, 110, -1));

        jLabel8.setText("Buscar por");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, -1, -1));

        cbEstadoBusq.setBackground(new java.awt.Color(242, 242, 242));
        cbEstadoBusq.setBorder(null);
        cbEstadoBusq.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.add(cbEstadoBusq, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 180, 30));

        btnViewAllData.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAllData.setText("Mostrar registros");
        btnViewAllData.setBorderPainted(false);
        btnViewAllData.setFocusPainted(false);
        btnViewAllData.addActionListener(this::btnViewAllDataActionPerformed);
        jPanel2.add(btnViewAllData, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 130, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, 260, 310));

        tableModify.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("DNI");
        tableModify.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        txtDNI.setBackground(new java.awt.Color(242, 242, 242));
        txtDNI.setBorder(null);
        tableModify.add(txtDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 10, 180, 30));

        jLabel2.setText("Nombre");
        tableModify.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        txtNombre.setBackground(new java.awt.Color(242, 242, 242));
        txtNombre.setBorder(null);
        tableModify.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 180, 30));

        jLabel3.setText("Apellido");
        tableModify.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, -1, -1));

        txtApellido.setBackground(new java.awt.Color(242, 242, 242));
        txtApellido.setBorder(null);
        tableModify.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 90, 180, 30));

        jLabel4.setText("Correo");
        tableModify.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, -1, -1));

        txtCorreo.setBackground(new java.awt.Color(242, 242, 242));
        txtCorreo.setBorder(null);
        tableModify.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 130, 180, 30));

        jLabel5.setText("Celular");
        tableModify.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, -1, -1));

        txtCelular.setBackground(new java.awt.Color(242, 242, 242));
        txtCelular.setBorder(null);
        tableModify.add(txtCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 170, 180, 30));

        jLabel6.setText("Contraseña");
        tableModify.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, -1, -1));

        txtHash.setBackground(new java.awt.Color(242, 242, 242));
        txtHash.setBorder(null);
        tableModify.add(txtHash, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 210, 180, 30));

        jLabel7.setText("Rol");
        tableModify.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, -1, -1));

        cbRol.setBackground(new java.awt.Color(242, 242, 242));
        cbRol.setBorder(null);
        cbRol.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tableModify.add(cbRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 250, 180, 30));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        tableModify.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 290, 130, 30));

        jSeparator2.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 180, 10));

        jSeparator3.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 40, 180, 10));

        jSeparator5.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 120, 180, 10));

        jSeparator6.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 160, 180, 10));

        jSeparator7.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator7.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 180, 10));

        jSeparator8.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator8.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator8, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 240, 180, 10));

        jSeparator9.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator9.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator9, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 80, 180, 10));

        jPanel1.add(tableModify, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 280, 330));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 0, 310, 670));
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para actualizar.");
            return;
        }
        Usuario u = controller.findById((int)jTable1.getValueAt(row, 1));
        ActualizacionUsuario au = new ActualizacionUsuario(this, u, controller);
        au.setVisible(true);
        if(au.actualizar != null){
            if(au.actualizar instanceof Boolean){
                JOptionPane.showMessageDialog(this, "Datos actualizados con exito","Actualizado",JOptionPane.INFORMATION_MESSAGE);
                controlTable.loadData(controller.loadData());
            }
            else    
                JOptionPane.showMessageDialog(this, au.actualizar.toString(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Rol rol = (Rol)cbRol.getSelectedItem();
        Usuario user = new Usuario(-1, txtDNI.getText(), txtNombre.getText(), txtApellido.getText(), txtCorreo.getText(), txtCelular.getText(),
                -1,rol,"Activo",PasswordHash.sha256(txtHash.getText()));
        Object reg = controller.register(user);
        if(reg instanceof Boolean){
            controlTable.loadData(controller.loadData());
            txtDNI.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtCorreo.setText("");
            txtCelular.setText("");
            txtHash.setText("");
            cbRol.setSelectedIndex(0);
        }
        else{
            JOptionPane.showMessageDialog(this, reg.toString(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.");
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(!controller.delete(Integer.parseInt(jTable1.getValueAt(row, 1).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro");
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!");
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnBajarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBajarActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para cambiar su estado.");
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de cambiar el estado del usuario?","Pregunta",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(!controller.downUser(jTable1.getValueAt(row, 7).toString(),Integer.parseInt(jTable1.getValueAt(row, 0).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro");
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"El estado cambio correcctamente!");
    }//GEN-LAST:event_btnBajarActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Usuario> lista = controller.find(cbBusqueda.getSelectedItem().toString(), txtBusq.getText(), (Rol)cbRolBusq.getSelectedItem(),
                cbEstadoBusq.getSelectedItem().toString());
        if(lista != null && !lista.isEmpty()){
            controlTable.loadData(lista); 
        }
        else
            JOptionPane.showMessageDialog(this, "No se encontro ningun resultado");
    }//GEN-LAST:event_btnSearchActionPerformed

    private void cbBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbBusquedaActionPerformed
        switch (cbBusqueda.getSelectedIndex()) {
            case 2 -> {
                cbRolBusq.setVisible(true);
                txtBusq.setVisible(false);
                cbEstadoBusq.setVisible(false);
            }
            case 3 -> {
                cbEstadoBusq.setVisible(true);
                cbRolBusq.setVisible(false);
                txtBusq.setVisible(false);
            }
            default -> {
                txtBusq.setVisible(true);
                cbEstadoBusq.setVisible(false);
                cbRolBusq.setVisible(false);
            }
        }
    }//GEN-LAST:event_cbBusquedaActionPerformed

    private void btnViewAllDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllDataActionPerformed
        controlTable.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllDataActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBajar;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnViewAllData;
    private javax.swing.JComboBox<String> cbBusqueda;
    private javax.swing.JComboBox<String> cbEstadoBusq;
    private javax.swing.JComboBox<Rol> cbRol;
    private javax.swing.JComboBox<Rol> cbRolBusq;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel tableModify;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtBusq;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtHash;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
