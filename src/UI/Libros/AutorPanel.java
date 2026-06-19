package UI.Libros;

import Modelo.Clases.Autor;
import Controlador.ControllerAutor;
import Controlador.controllerComponents.TableController;
import java.awt.Image;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class AutorPanel extends javax.swing.JPanel {
    private final ControllerAutor controller = new ControllerAutor();
    private final TableController<Autor> data;
    
    public AutorPanel(){
        initComponents();
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/Autores.jpg"));
        Image imagenEscalada = icon.getImage().getScaledInstance(250, 300, Image.SCALE_SMOOTH);
        iconAutor.setIcon(new ImageIcon(imagenEscalada));
        
        panelModificacion.setVisible(false);
        DateSearch.setVisible(false);
        
        data = new TableController<>(new String[] {"Id","Autor","Fecha nacimiento"}, jTable1);
        
        for (var op : new String[] {"Nombre","Fecha"})
            cbFormSearch.addItem(op);
    }
    
    public void showNoAcces(){
        panelModificacion.setVisible(true);
    }
    public void loadData(){
        data.loadData(controller.loadData());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbFormSearch = new javax.swing.JComboBox<>();
        txtSearchName = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        panelModificacion = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        btnDelete = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnRegister = new javax.swing.JButton();
        ClDate = new com.toedter.calendar.JDateChooser();
        btnViewAll = new javax.swing.JButton();
        DateSearch = new com.toedter.calendar.JDateChooser();
        iconAutor = new javax.swing.JLabel();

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 590, 660));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Buscar por: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        cbFormSearch.addActionListener(this::cbFormSearchActionPerformed);
        jPanel1.add(cbFormSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, 140, -1));

        txtSearchName.setBackground(new java.awt.Color(242, 242, 242));
        txtSearchName.setBorder(null);
        jPanel1.add(txtSearchName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 190, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 190, 10));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 130, 30));

        panelModificacion.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelModificacion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Modificación de datos");
        panelModificacion.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        txtName.setBackground(new java.awt.Color(242, 242, 242));
        txtName.setBorder(null);
        panelModificacion.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, 200, 30));

        jLabel3.setText("Fecha");
        panelModificacion.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, -1));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        panelModificacion.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 200, 10));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        panelModificacion.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 180, 30));

        jLabel4.setText("Autor");
        panelModificacion.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, -1, -1));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        panelModificacion.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 180, 30));
        panelModificacion.add(ClDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 200, 30));

        jPanel1.add(panelModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 400, 310));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Imprimir todos los registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel1.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 170, 260, 30));
        jPanel1.add(DateSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 190, 30));

        iconAutor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Recursos/LoginLogo.png"))); // NOI18N
        jPanel1.add(iconAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 250, 310, 310));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 70, 440, 580));
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Autor> listBusq = controller.find(cbFormSearch.getSelectedItem().toString(), txtSearchName.getText(), DateSearch.getDate());
        data.loadData(listBusq);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.");
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(!controller.delete(Integer.parseInt(jTable1.getValueAt(row, 0).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro");
            return;
        }
        
        data.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!");
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Object reg = controller.register(txtName.getText(),ClDate.getDate());
        if (reg instanceof Boolean){
            data.loadData(controller.loadData());
            JOptionPane.showMessageDialog(this, "El autor se registro exitosamente","Registrado",JOptionPane.INFORMATION_MESSAGE);
        }
        else 
            JOptionPane.showMessageDialog(this, reg.toString(),"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        data.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed

    private void cbFormSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFormSearchActionPerformed
        switch(cbFormSearch.getSelectedItem().toString()){
            case "Nombre" -> {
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser ClDate;
    private com.toedter.calendar.JDateChooser DateSearch;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JComboBox<String> cbFormSearch;
    private javax.swing.JLabel iconAutor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel panelModificacion;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSearchName;
    // End of variables declaration//GEN-END:variables
}
