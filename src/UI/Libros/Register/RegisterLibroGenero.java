package UI.Libros.Register;

import Controlador.ControllerGenero;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Genero;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class RegisterLibroGenero extends javax.swing.JDialog {
    private final ControllerGenero controller = new ControllerGenero();
    private final TableController<Genero> data;
    private final TableController<Genero> select;
    private final List<Genero> lista = new ArrayList<>();
    
    public RegisterLibroGenero(java.awt.Frame parent) {
        super(parent, true);
        initComponents();
        setTitle("Añadir generos");
        setResizable(false);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/BibliotecaLogo.png")).getImage());
        
        data = new TableController<>(new String[] {"Id","Genero"},jTable1);
        data.loadData(controller.loadData());
        select = new TableController<>(new String[] {"Id","Genero"},selectGenero);
    }
    
    public List<Genero> LibroGenero(){
        return lista;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtSearchName = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnSearch = new javax.swing.JButton();
        btnViewAll = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        selectGenero = new javax.swing.JTable();
        btnRemoveAutor = new javax.swing.JButton();
        btnAddAutor = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Procesos"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Busqueda: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        txtSearchName.setBackground(new java.awt.Color(242, 242, 242));
        txtSearchName.setBorder(null);
        jPanel1.add(txtSearchName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 190, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 190, 10));

        btnSearch.setBackground(new java.awt.Color(204, 204, 204));
        btnSearch.setText("Buscar");
        btnSearch.setBorderPainted(false);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 110, 30));

        btnViewAll.setBackground(new java.awt.Color(204, 204, 204));
        btnViewAll.setText("Imprimir todos los registros");
        btnViewAll.setBorderPainted(false);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        jPanel1.add(btnViewAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 70, 260, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 850, 130));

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

        selectGenero.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(selectGenero);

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

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        List<Genero> list = controller.find(txtSearchName.getText());
        if(list != null){
            data.loadData(list);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAllActionPerformed
        data.loadData(controller.loadData());
    }//GEN-LAST:event_btnViewAllActionPerformed

    private void btnRemoveAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveAutorActionPerformed
        int row = selectGenero.getSelectedRow();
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
        Genero gn = new Genero(i, t);
        for(var k : lista)
            if(k.getId() == i){
                JOptionPane.showMessageDialog(this, "Esta opción ya esta añadida.");
                return;
            }
        lista.add(gn);
        select.add(gn.row());
    }//GEN-LAST:event_btnAddAutorActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddAutor;
    private javax.swing.JButton btnRemoveAutor;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable selectGenero;
    private javax.swing.JTextField txtSearchName;
    // End of variables declaration//GEN-END:variables
}
