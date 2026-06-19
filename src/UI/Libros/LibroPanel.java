package UI.Libros;

import Controlador.ControllerLibro;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Libro;
import Servicios.HelpClases.FormHelper;
import UI.Libros.Details.DetailBook;
import UI.Libros.Register.Registrar;
import java.awt.Image;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class LibroPanel extends javax.swing.JPanel {
    private final ControllerLibro controller = new ControllerLibro();
    private final TableController<Libro> controlTable;
    private final String[] ComboOptions = {"Código","Titulo","Autor","Género","Editorial"};
    
    public LibroPanel(){
        initComponents();
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/libros.png"));
        Image imagenEscalada = icon.getImage().getScaledInstance(300, 430, Image.SCALE_SMOOTH);
        iconLibro.setIcon(new ImageIcon(imagenEscalada));
        panelModificacion.setVisible(false);
        
        controlTable = new TableController<>(new String [] {"Id","Código","Titulo","Editorial"},jTable1);
        for(var i : ComboOptions)
            cbFormSearch.addItem(i);
    }
    public void showNoAcces(){
        panelModificacion.setVisible(true);
    }
    public void LoadData(){
        controlTable.loadData(controller.loadData());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cbFormSearch = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        txtCode = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnViewInfo = new javax.swing.JButton();
        panelModificacion = new javax.swing.JPanel();
        btnDelete = new javax.swing.JButton();
        btnRegister = new javax.swing.JButton();
        btnAddCopias = new javax.swing.JButton();
        spNumCopias = new javax.swing.JSpinner();
        btnAdminCopias = new javax.swing.JButton();
        iconLibro = new javax.swing.JLabel();
        btnAllData = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.add(cbFormSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, 180, 30));

        jLabel1.setText("Buscar por:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 270, 10));

        txtCode.setBackground(new java.awt.Color(242, 242, 242));
        txtCode.setBorder(null);
        jPanel1.add(txtCode, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 270, 30));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, 110, 30));

        btnViewInfo.setBackground(new java.awt.Color(204, 204, 204));
        btnViewInfo.setText("Ver información detallada");
        btnViewInfo.setBorderPainted(false);
        btnViewInfo.setFocusPainted(false);
        btnViewInfo.addActionListener(this::btnViewInfoActionPerformed);
        jPanel1.add(btnViewInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 240, 190, 30));

        panelModificacion.setBorder(javax.swing.BorderFactory.createTitledBorder("Modificación de datos"));
        panelModificacion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar registro");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        panelModificacion.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 190, 30));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar nuevo libro");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        panelModificacion.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 190, 30));

        btnAddCopias.setBackground(new java.awt.Color(204, 204, 204));
        btnAddCopias.setText("Añadir copias");
        btnAddCopias.setBorderPainted(false);
        btnAddCopias.setFocusPainted(false);
        btnAddCopias.addActionListener(this::btnAddCopiasActionPerformed);
        panelModificacion.add(btnAddCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, 140, 30));
        panelModificacion.add(spNumCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 110, 30));

        btnAdminCopias.setBackground(new java.awt.Color(204, 204, 204));
        btnAdminCopias.setText("Administrar copias");
        btnAdminCopias.setBorderPainted(false);
        btnAdminCopias.setFocusPainted(false);
        btnAdminCopias.addActionListener(this::btnAdminCopiasActionPerformed);
        panelModificacion.add(btnAdminCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 190, 30));

        jPanel1.add(panelModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, 290, 280));

        iconLibro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/libros.png"))); // NOI18N
        jPanel1.add(iconLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 310, 290));

        btnAllData.setBackground(new java.awt.Color(204, 204, 204));
        btnAllData.setText("Ver todos los libros");
        btnAllData.setBorderPainted(false);
        btnAllData.setFocusPainted(false);
        btnAllData.addActionListener(this::btnAllDataActionPerformed);
        jPanel1.add(btnAllData, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 190, 30));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 40, 350, 640));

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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 690, 670));
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String busq = txtCode.getText();
        
        List<Libro> list = controller.find(cbFormSearch.getSelectedIndex(), busq);
        if(list != null)
            controlTable.loadData(list);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro para elimnar.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de elimnar el registro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        if(!controller.delete((Integer)jTable1.getValueAt(row, 0))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!","Eliminado",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        FormHelper.ShowOrActivate(Registrar.class,() -> controlTable.loadData(controller.loadData()));
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnViewInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewInfoActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Debe elegir una fila de la tabla para ver su información detallada");
            return;
        }
        
        Libro l = controller.details((Integer)jTable1.getValueAt(row, 0));
        DetailBook db = new DetailBook(this, l);
        db.setVisible(true);
    }//GEN-LAST:event_btnViewInfoActionPerformed

    private void btnAllDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllDataActionPerformed
        controlTable.loadData(controller.loadData());
    }//GEN-LAST:event_btnAllDataActionPerformed

    private void btnAddCopiasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCopiasActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(JOptionPane.showConfirmDialog(this,"¿Seguro de aumentar el número de copias para el libro?","Advertencia",JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                != JOptionPane.YES_OPTION) return;
        
        Object r = controller.registerCopy((Integer)jTable1.getValueAt(row, 0), spNumCopias.getValue().toString());
        if(r instanceof Boolean) 
            JOptionPane.showMessageDialog(this, "Copias añadidas exitosamente!","Registrado",JOptionPane.INFORMATION_MESSAGE);
        else
            JOptionPane.showMessageDialog(this, r,"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnAddCopiasActionPerformed

    private void btnAdminCopiasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdminCopiasActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar una registro.","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        CopiaPanel cp = new CopiaPanel(this, (Integer)jTable1.getValueAt(row, 0), controller);
        cp.setVisible(true);
    }//GEN-LAST:event_btnAdminCopiasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddCopias;
    private javax.swing.JButton btnAdminCopias;
    private javax.swing.JButton btnAllData;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewInfo;
    private javax.swing.JComboBox<String> cbFormSearch;
    private javax.swing.JLabel iconLibro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel panelModificacion;
    private javax.swing.JSpinner spNumCopias;
    private javax.swing.JTextField txtCode;
    // End of variables declaration//GEN-END:variables
}
