package UI.Usuarios;

import Controlador.ControllerRol;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Rol;
import javax.swing.JOptionPane;

public class RolUser extends javax.swing.JPanel {
    private final ControllerRol controller = new ControllerRol();
    private final TableController<Rol> controlTable;
    private final String[] nivelAutoridad = {"0","1","2","3","4","5","6","7","8","10"};
    
    public RolUser() {
        initComponents();
        controlTable = new TableController<>(new String[] {"Id","Rol","Nivel de Autoridad"},jTable1);
        for(String i : nivelAutoridad)
            cbNivel.addItem(i);
        controlTable.loadData(controller.loadData());
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        txtRol = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        btnRegister = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cbNivel = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 430, 640));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(txtRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 180, 30));

        jLabel2.setText("Rol");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        jPanel1.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 130, 30));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        jPanel1.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 130, 30));

        btnUpdate.setBackground(new java.awt.Color(204, 204, 204));
        btnUpdate.setText("Actualizar");
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        jPanel1.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 270, 130, 30));

        jLabel1.setText("Nivel de Autoridad");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        jPanel1.add(cbNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, 180, 30));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 20, 320, 340));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Niveles de autoridad: "); // NOI18N
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 400, -1, 30));

        jLabel8.setText("- 8 : Auditoria del sistema (impide el acceso a cualquier pestaña a execpcion de 1 para ");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 490, -1, -1));

        jLabel5.setText("-  0 - 3 : Lectura y busqueda de libros.  ");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 430, -1, -1));

        jLabel6.setText("- 4 - 5 : Prestamos de libros y manejo de clientes .");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 450, -1, -1));

        jLabel7.setText("- 6 - 7 : Manejo interno de los libros en el sistema (edición, eliminación, inserción).   ");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 470, -1, -1));

        jLabel9.setText("- 10 : Acceso completo al sistema.  ");
        add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 530, -1, -1));

        jLabel10.setText("Nota: ");
        add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 560, -1, -1));

        jLabel11.setText("Cualquier cambio para aumentar el numero de diferentes niveles de autoridad dentro del ");
        add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 580, -1, -1));

        jLabel12.setText("sistema comuniquese con el proveedor del sistema. o mande un mensaje al correo ");
        add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 600, -1, -1));

        jLabel13.setText("NerCorporation@hotmail.pe");
        add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 620, -1, -1));

        jLabel14.setText("obtener reportes).");
        add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 510, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.");
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(!controller.delete((Integer)jTable1.getValueAt(row, 0))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro");
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!");
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Rol r = new Rol(-1, txtRol.getText(),Integer.parseInt(cbNivel.getSelectedItem().toString()));
        
        if(controller.register(r)){
            JOptionPane.showMessageDialog(this, "Rol registrado exitosamente");
            controlTable.loadData(controller.loadData());
            txtRol.setText("");
            cbNivel.setSelectedIndex(0);
        }
        else          
            JOptionPane.showMessageDialog(this, "Error al registrar datos");
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para actualizar.");
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de actualizar el registro?\n Todos los usuarios con este rol cambiaran","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        Object upd = controller.update(new Rol((Integer)jTable1.getValueAt(row, 0),txtRol.getText(),
                Integer.parseInt(cbNivel.getSelectedItem().toString())));
        if(upd instanceof Boolean){
            JOptionPane.showMessageDialog(this,"Registro actualizado correctamente","Actualizado",JOptionPane.INFORMATION_MESSAGE);
            controlTable.loadData(controller.loadData());
        }
        else
            JOptionPane.showMessageDialog(this,upd,"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnUpdateActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbNivel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtRol;
    // End of variables declaration//GEN-END:variables
}
