package UI.Libros;

import Controlador.ControllerEditorial;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Editorial;
import UI.Libros.Update.ActualizarEditorial;
import java.awt.Image;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class EditorialPanel extends javax.swing.JPanel {
    private final ControllerEditorial controller = new ControllerEditorial();
    private final TableController<Editorial> controlTable;
    private final String[] ComboOptions = {"Nombre","Fecha","Código"};
    
    public EditorialPanel(){
        initComponents();
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/editorial.png"));
        Image imagenEscalada = icon.getImage().getScaledInstance(250, 300, Image.SCALE_SMOOTH);
        iconLibro.setIcon(new ImageIcon(imagenEscalada));
        panelModificacion.setVisible(false);
        DateSearch.setVisible(false);
        
        controlTable = new TableController<>(new String[] {"Id","Código","Nombre","Fecha fundación"}, jTable1);
        
        for(var i : ComboOptions)
            cbFormSearch.addItem(i);
    }
    
    public void showNoAcces(){
        panelModificacion.setVisible(true);
    }
    public void loadData(){
        controlTable.loadData(controller.loadData());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbFormSearch = new javax.swing.JComboBox<>();
        DateSearch = new com.toedter.calendar.JDateChooser();
        txtSearchName = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        panelModificacion = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        ClDate = new com.toedter.calendar.JDateChooser();
        jSeparator2 = new javax.swing.JSeparator();
        btnDelete = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnRegister = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        txtCode = new javax.swing.JTextField();
        btnUpdate = new javax.swing.JButton();
        btnViewAll = new javax.swing.JButton();
        iconLibro = new javax.swing.JLabel();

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 610, 670));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Buscar por: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        cbFormSearch.addActionListener(this::cbFormSearchActionPerformed);
        jPanel1.add(cbFormSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 140, -1));
        jPanel1.add(DateSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 190, 30));

        txtSearchName.setBackground(new java.awt.Color(242, 242, 242));
        txtSearchName.setBorder(null);
        jPanel1.add(txtSearchName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 190, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 190, 10));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 70, 110, 30));

        panelModificacion.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelModificacion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Modificación de datos");
        panelModificacion.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        txtName.setBackground(new java.awt.Color(242, 242, 242));
        txtName.setBorder(null);
        panelModificacion.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 230, 30));

        jLabel3.setText("Fecha de fundación");
        panelModificacion.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));
        panelModificacion.add(ClDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 150, 230, 30));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        panelModificacion.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 230, 10));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        panelModificacion.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 320, 180, 30));

        jLabel4.setText("Editorial");
        panelModificacion.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, -1, -1));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        panelModificacion.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 180, 30));

        jLabel5.setText("Código (6 dígitos)");
        panelModificacion.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, -1, -1));

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        panelModificacion.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, 230, 10));

        txtCode.setBackground(new java.awt.Color(242, 242, 242));
        txtCode.setBorder(null);
        panelModificacion.add(txtCode, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 60, 230, 30));

        btnUpdate.setBackground(new java.awt.Color(204, 204, 204));
        btnUpdate.setText("Actualizar");
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        panelModificacion.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 270, 180, 30));

        jPanel1.add(panelModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 410, 390));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Imprimir todos los registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel1.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, 260, 30));

        iconLibro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/libros.png"))); // NOI18N
        jPanel1.add(iconLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 240, 350, 390));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 460, 650));
    }// </editor-fold>//GEN-END:initComponents

    private void cbFormSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFormSearchActionPerformed
        switch(cbFormSearch.getSelectedItem().toString()){
            case "Código", "Nombre" -> {
                txtSearchName.setVisible(true);
                DateSearch.setVisible(false);
            }
            case "Fecha" -> {
                txtSearchName.setVisible(false);
                DateSearch.setVisible(true);
            }
            default -> {
                System.out.println("Error de producción, opcion no validad");
                System.out.println(ERROR);
            }
        }
    }//GEN-LAST:event_cbFormSearchActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Editorial> l = controller.find(cbFormSearch.getSelectedItem().toString(), txtSearchName.getText(), DateSearch.getDate());
        if(l != null)
            controlTable.loadData(l);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Debe elegir una fila de la tabla para eliminar","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(JOptionPane.showConfirmDialog(this, "¿Seguro que desea elimnar este registro?","Confirmar",JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION){
            return;
        }
        
        if(!controller.delete(Integer.parseInt(jTable1.getValueAt(row, 0).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!","Eliminado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Object reg = controller.register(txtCode.getText().strip(), txtName.getText().strip(),ClDate.getDate());
        if(reg instanceof Boolean){
            controlTable.loadData(controller.loadData());
            txtName.setText("");
            txtCode.setText("");
            ClDate.setDate(null);
        }
        else
            JOptionPane.showMessageDialog(this, reg.toString(),"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        controlTable.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Debe elegir una registro de la tabla para actualizar");
            return;
        }
        
        Editorial e = new Editorial(Integer.parseInt(jTable1.getValueAt(row, 0).toString()),jTable1.getValueAt(row, 1).toString(),
                jTable1.getValueAt(row, 2).toString(),(java.sql.Date)jTable1.getValueAt(row, 3));
        
        ActualizarEditorial ag = new ActualizarEditorial(this,e,controller);
        ag.setVisible(true);
        
        if(ag.actualizado != null){
            if(ag.actualizado instanceof Boolean){
                JOptionPane.showMessageDialog(this, "Datos actualizados exitosamente","Actualizado",JOptionPane.INFORMATION_MESSAGE);
                controlTable.loadData(controller.loadData());
            }
            else
                JOptionPane.showMessageDialog(this, ag.actualizado.toString(),
                        "Error",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser ClDate;
    private com.toedter.calendar.JDateChooser DateSearch;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JComboBox<String> cbFormSearch;
    private javax.swing.JLabel iconLibro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel panelModificacion;
    private javax.swing.JTextField txtCode;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSearchName;
    // End of variables declaration//GEN-END:variables
}
