package UI.Libros;

import Controlador.ControllerGenero;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Genero;
import java.awt.Image;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;


public class GeneroPanel extends javax.swing.JPanel {
    private final ControllerGenero controller = new ControllerGenero();
    private final TableController<Genero> controlTable;
    
    public GeneroPanel(){
        initComponents();
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/Géneros.png"));
        Image imagenEscalada = icon.getImage().getScaledInstance(300, 400, Image.SCALE_SMOOTH);
        iconLibro.setIcon(new ImageIcon(imagenEscalada));
        
        panelModificacion.setVisible(false);
        controlTable = new TableController<>(new String[] {"Id","Genero"},jTable1);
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
        tableModify = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtSearchName = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        panelModificacion = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        btnDelete = new javax.swing.JButton();
        Genero = new javax.swing.JLabel();
        btnRegister = new javax.swing.JButton();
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

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 670, 670));

        tableModify.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        tableModify.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Busqueda: ");
        tableModify.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        txtSearchName.setBackground(new java.awt.Color(242, 242, 242));
        txtSearchName.setBorder(null);
        tableModify.add(txtSearchName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 190, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        tableModify.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 190, 10));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        tableModify.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 140, 110, 30));

        panelModificacion.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelModificacion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Modificación de datos");
        panelModificacion.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        txtName.setBackground(new java.awt.Color(242, 242, 242));
        txtName.setBorder(null);
        panelModificacion.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 200, 30));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        panelModificacion.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 200, 10));

        btnDelete.setBackground(new java.awt.Color(204, 204, 204));
        btnDelete.setText("Eliminar");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        panelModificacion.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, 180, 30));

        Genero.setText("Género");
        panelModificacion.add(Genero, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, -1, -1));

        btnRegister.setBackground(new java.awt.Color(204, 204, 204));
        btnRegister.setText("Registrar");
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);
        panelModificacion.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 150, 180, 30));

        tableModify.add(panelModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, 350, 330));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Imprimir todos los registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        tableModify.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, 260, 30));

        iconLibro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/libros.png"))); // NOI18N
        tableModify.add(iconLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 310, 320));

        add(tableModify, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 0, 400, 680));
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Genero> list = controller.find(txtSearchName.getText());
        if(list != null){
            controlTable.loadData(list);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int row = jTable1.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Debe elegir una fila de la tabla para eliminar");
            return;
        }

        if(JOptionPane.showConfirmDialog(this, "¿Seguro que desea elimnar este registro?","Confirmar",JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION){
            return;
        }
        
        if(!controller.delete(Integer.parseInt(jTable1.getValueAt(row, 0).toString()))){
            JOptionPane.showMessageDialog(this,"Error al eliminar el registro");
            return;
        }
        
        controlTable.loadData(controller.loadData());
        JOptionPane.showMessageDialog(this,"Registro eliminado correcctamente!");
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        Genero g = new Genero(-1, txtName.getText());
        Object reg = controller.register(g);
        if(reg instanceof Boolean){
            controlTable.loadData(controller.loadData());
            txtName.setText("");
        }
        else
            JOptionPane.showMessageDialog(this, reg.toString(),"Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        controlTable.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Genero;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JLabel iconLibro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel panelModificacion;
    private javax.swing.JPanel tableModify;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSearchName;
    // End of variables declaration//GEN-END:variables
}
