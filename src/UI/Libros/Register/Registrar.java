package UI.Libros.Register;

import Controlador.ControllerEditorial;
import Controlador.ControllerLibro;
import Controlador.controllerComponents.TableController;
import Modelo.Clases.Autor;
import Modelo.Clases.Editorial;
import Modelo.Clases.Genero;
import Modelo.Clases.Libro;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

public class Registrar extends javax.swing.JFrame {
    private final ControllerLibro controller = new ControllerLibro();
    private final ControllerEditorial controlEditorial = new ControllerEditorial();
    private final TableController<Autor> dataAutor;
    private final TableController<Genero> dataGenero;
    private List<Autor> a = new ArrayList<>();
    private List<Genero> g = new ArrayList<>();

    public Registrar() {
        initComponents();
        setTitle("Registro");
        setResizable(false);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/BibliotecaLogo.png")).getImage());
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        AutoCompleteDecorator.decorate(cbEditorial);
        
        dataAutor = new TableController<>(new String[] {"Id","Autor"},tbAutor);
        dataGenero = new TableController<>(new String[] {"Id","Genero"},tbGenero);
        
        for(var i : controlEditorial.loadData())
            cbEditorial.addItem(i);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        btnRegistrar = new javax.swing.JButton();
        cbEditorial = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnRegistrarAutores = new javax.swing.JButton();
        jSeparator11 = new javax.swing.JSeparator();
        jSeparator12 = new javax.swing.JSeparator();
        btnRegistrarGeneros = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbGenero = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbAutor = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Titulo");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, -1, -1));

        txtTitulo.setBackground(new java.awt.Color(242, 242, 242));
        txtTitulo.setBorder(null);
        getContentPane().add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 180, 30));

        jLabel3.setText("Genero");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 30, -1, -1));

        jSeparator5.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 180, 10));

        jSeparator10.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator10.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(jSeparator10, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 150, 180, 10));

        btnRegistrar.setBackground(new java.awt.Color(204, 204, 204));
        btnRegistrar.setText("Registrar nuevo libro");
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);
        getContentPane().add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 790, 30));

        getContentPane().add(cbEditorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 180, 30));

        jLabel4.setText("Editorial");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, -1, -1));

        jLabel6.setText("Autores");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, -1, -1));

        jLabel8.setText("Autores");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, -1, -1));

        jLabel9.setText("Genero");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));

        btnRegistrarAutores.setBackground(new java.awt.Color(204, 204, 204));
        btnRegistrarAutores.setText("Registrar");
        btnRegistrarAutores.setBorderPainted(false);
        btnRegistrarAutores.setFocusPainted(false);
        btnRegistrarAutores.addActionListener(this::btnRegistrarAutoresActionPerformed);
        getContentPane().add(btnRegistrarAutores, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 180, 30));

        jSeparator11.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator11.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(jSeparator11, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 60, 180, 10));

        jSeparator12.setBackground(new java.awt.Color(51, 51, 51));
        jSeparator12.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(jSeparator12, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 190, 180, 10));

        btnRegistrarGeneros.setBackground(new java.awt.Color(204, 204, 204));
        btnRegistrarGeneros.setText("Registrar");
        btnRegistrarGeneros.setBorderPainted(false);
        btnRegistrarGeneros.setFocusPainted(false);
        btnRegistrarGeneros.addActionListener(this::btnRegistrarGenerosActionPerformed);
        getContentPane().add(btnRegistrarGeneros, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 180, 30));

        tbGenero.setModel(new javax.swing.table.DefaultTableModel(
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
        tbGenero.setEnabled(false);
        jScrollPane3.setViewportView(tbGenero);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 50, 180, 160));

        tbAutor.setModel(new javax.swing.table.DefaultTableModel(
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
        tbAutor.setEnabled(false);
        jScrollPane4.setViewportView(tbAutor);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, 180, 160));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        Libro libro = new Libro(-1, "", txtTitulo.getText(), (Editorial)cbEditorial.getSelectedItem(), a, g);
        Object reg = controller.register(libro);
        if(reg instanceof Boolean)
            dispose();
        else
            JOptionPane.showMessageDialog(this, "Error al registrar los datos revise si relleno todos los campos.","Error",JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnRegistrarAutoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAutoresActionPerformed
        RegisterLibroAutor rla = new RegisterLibroAutor(this);
        rla.setVisible(true);
        a =rla.LibroAutor();
        
        dataAutor.loadData(a);
    }//GEN-LAST:event_btnRegistrarAutoresActionPerformed

    private void btnRegistrarGenerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarGenerosActionPerformed
        RegisterLibroGenero rlg = new RegisterLibroGenero(this);
        rlg.setVisible(true);
        g = rlg.LibroGenero();
        
        dataGenero.loadData(g);
    }//GEN-LAST:event_btnRegistrarGenerosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnRegistrarAutores;
    private javax.swing.JButton btnRegistrarGeneros;
    private javax.swing.JComboBox<Editorial> cbEditorial;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTable tbAutor;
    private javax.swing.JTable tbGenero;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
