package UI.Libros.Register;

import Modelo.Clases.Autor;
import Controlador.ControllerAutor;
import Controlador.controllerComponents.TableController;
import java.util.List;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import javax.swing.ImageIcon;

public class RegisterLibroAutor extends javax.swing.JDialog {
    
    private final ControllerAutor controller = new ControllerAutor();
    private final TableController<Autor> data;
    private final TableController<Autor> select;
    private final List<Autor> lista = new ArrayList<>();
    
    public RegisterLibroAutor(java.awt.Frame parent) {
        super(parent, true);
        initComponents();
        setTitle("Añadir autores");
        setResizable(false);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/BibliotecaLogo.png")).getImage());
        
        DateSearch.setVisible(false);
        
        data = new TableController<>(new String[] {"Id","Autor","Fecha nacimiento"},jTable1);
        data.loadData(controller.loadData());
        
        select = new TableController<>(new String[] {"Id","Autor"}, selectAutor);
        
        
        for (var op : new String[] {"Nombre","Fecha"})
            cbFormSearch.addItem(op);
    }

    public List<Autor> LibroAutor(){
        return lista;
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbFormSearch = new javax.swing.JComboBox<>();
        txtSearchName = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        btnViewAll = new javax.swing.JButton();
        DateSearch = new com.toedter.calendar.JDateChooser();
        jScrollPane2 = new javax.swing.JScrollPane();
        selectAutor = new javax.swing.JTable();
        btnRemoveAutor = new javax.swing.JButton();
        btnAddAutor = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 350, 260));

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
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 70, 130, 30));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Imprimir todos los registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel1.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 70, 260, 30));
        jPanel1.add(DateSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 190, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 850, 140));

        selectAutor.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(selectAutor);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, 350, 260));

        btnRemoveAutor.setBackground(new java.awt.Color(204, 204, 204));
        btnRemoveAutor.setText("<< Remover");
        btnRemoveAutor.setBorderPainted(false);
        btnRemoveAutor.setFocusPainted(false);
        btnRemoveAutor.addActionListener(this::btnRemoveAutorActionPerformed);
        jPanel2.add(btnRemoveAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 440, 140, 30));

        btnAddAutor.setBackground(new java.awt.Color(204, 204, 204));
        btnAddAutor.setText("Añadir >>");
        btnAddAutor.setBorderPainted(false);
        btnAddAutor.setFocusPainted(false);
        btnAddAutor.addActionListener(this::btnAddAutorActionPerformed);
        jPanel2.add(btnAddAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 440, 140, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 870, 490));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Autor> listBusq = controller.find(cbFormSearch.getSelectedItem().toString(), txtSearchName.getText(), DateSearch.getDate());
        data.loadData(listBusq);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        data.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed

    private void btnRemoveAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveAutorActionPerformed
        int row = selectAutor.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar un registro.");
            return;
        }
        
        lista.remove(row);
        select.remove(row);
    }//GEN-LAST:event_btnRemoveAutorActionPerformed

    private void btnAddAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddAutorActionPerformed
        int row = jTable1.getSelectedRow(); 
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar un registro.");
            return;
        }
        
        int i = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
        String t = jTable1.getValueAt(row, 1).toString();
        Autor au = new Autor(i, t, null);
        for(var k : lista)
            if(k.getId() == i){
                JOptionPane.showMessageDialog(this, "Esta opción ya esta añadida.");
                return;
            }
        lista.add(au);
        select.add(au.row());
    }//GEN-LAST:event_btnAddAutorActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser DateSearch;
    private javax.swing.JButton btnAddAutor;
    private javax.swing.JButton btnRemoveAutor;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JComboBox<String> cbFormSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable selectAutor;
    private javax.swing.JTextField txtSearchName;
    // End of variables declaration//GEN-END:variables
}
