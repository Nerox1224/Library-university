package UI;

import Controlador.ControllerLogin;
import Controlador.Navigator;
import Principal.UserLogin;
import Servicios.HelpClases.FormHelper;
import UI.Mora.MoraPanel;
import java.awt.CardLayout;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class UserVar extends javax.swing.JFrame{
    private final ControllerLogin log;
    
    private final CardLayout card = new CardLayout();
    private final JPanel container = new JPanel(card);
    private final Navigator nav = new Navigator(container,card);

    public UserVar(ControllerLogin log) {
        initComponents();
        setTitle("Biblioteca");
        setSize(1120,780);
        setResizable(false);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon(getClass().getResource("/BibliotecaLogo.png")).getImage());
        add(container);
        this.log = log;
        nav.loadPanelAdmin(UserLogin.user.getRol().getNivelAutoridad());
        InitRolUser();
    }
    
    private void InitRolUser(){
        int nivelDeAutoridad = UserLogin.user.getRol().getNivelAutoridad();
        nav.loadPanelAdmin(nivelDeAutoridad);
        if(nivelDeAutoridad < 10){
            OpUsuarios.setVisible(false);
            btnMora.setVisible(false);
        }
        if(nivelDeAutoridad  == 8){
            OpClientes.setVisible(false);
            OpLibros.setVisible(false);
            OpPrestamos.setVisible(false);
        } else if (nivelDeAutoridad < 8)
            OpAuditoria.setVisible(false);
        if(nivelDeAutoridad < 4){
            OpPrestamos.setVisible(false);
            OpClientes.setVisible(false);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar2 = new javax.swing.JMenuBar();
        OpLibros = new javax.swing.JMenu();
        btnLibros = new javax.swing.JMenuItem();
        btnAutores = new javax.swing.JMenuItem();
        btnGeneros = new javax.swing.JMenuItem();
        btnEditoriales = new javax.swing.JMenuItem();
        OpPrestamos = new javax.swing.JMenu();
        btnPrestarLIbro = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        btnMora = new javax.swing.JMenuItem();
        OpClientes = new javax.swing.JMenu();
        btnClientes = new javax.swing.JMenuItem();
        OpUsuarios = new javax.swing.JMenu();
        btnUsuario = new javax.swing.JMenuItem();
        btnRol = new javax.swing.JMenuItem();
        OpAuditoria = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jMenuBar2.setBorder(null);

        OpLibros.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconLibros.png"))); // NOI18N
        OpLibros.setText("Libros");

        btnLibros.setText("Libros");
        btnLibros.addActionListener(this::btnLibrosActionPerformed);
        OpLibros.add(btnLibros);

        btnAutores.setText("Autores");
        btnAutores.addActionListener(this::btnAutoresActionPerformed);
        OpLibros.add(btnAutores);

        btnGeneros.setText("Generos");
        btnGeneros.addActionListener(this::btnGenerosActionPerformed);
        OpLibros.add(btnGeneros);

        btnEditoriales.setText("Editoriales");
        btnEditoriales.addActionListener(this::btnEditorialesActionPerformed);
        OpLibros.add(btnEditoriales);

        jMenuBar2.add(OpLibros);

        OpPrestamos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconLoan.png"))); // NOI18N
        OpPrestamos.setText("Prestamos");

        btnPrestarLIbro.setText("Prestar libro");
        btnPrestarLIbro.addActionListener(this::btnPrestarLIbroActionPerformed);
        OpPrestamos.add(btnPrestarLIbro);

        jMenuItem5.setText("Prestamos");
        jMenuItem5.addActionListener(this::jMenuItem5ActionPerformed);
        OpPrestamos.add(jMenuItem5);

        btnMora.setText("Mora");
        btnMora.addActionListener(this::btnMoraActionPerformed);
        OpPrestamos.add(btnMora);

        jMenuBar2.add(OpPrestamos);

        OpClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconCliente.png"))); // NOI18N
        OpClientes.setText("Clientes");

        btnClientes.setText("Clientes");
        btnClientes.addActionListener(this::btnClientesActionPerformed);
        OpClientes.add(btnClientes);

        jMenuBar2.add(OpClientes);

        OpUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconUser.png"))); // NOI18N
        OpUsuarios.setText("Usuarios");

        btnUsuario.setText("Usuarios");
        btnUsuario.addActionListener(this::btnUsuarioActionPerformed);
        OpUsuarios.add(btnUsuario);

        btnRol.setText("Roles");
        btnRol.addActionListener(this::btnRolActionPerformed);
        OpUsuarios.add(btnRol);

        jMenuBar2.add(OpUsuarios);

        OpAuditoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconAuditoria.png"))); // NOI18N
        OpAuditoria.setText("Auditoria");

        jMenuItem2.setText("Reporte de auditoria");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        OpAuditoria.add(jMenuItem2);

        jMenuBar2.add(OpAuditoria);

        jMenu2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IconCloseLogin.png"))); // NOI18N
        jMenu2.setText("Sesión");

        jMenuItem1.setText("Cerrar Sesión");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenu2.add(jMenuItem1);

        jMenuBar2.add(jMenu2);

        setJMenuBar(jMenuBar2);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLibrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLibrosActionPerformed
        nav.show("Libro");
    }//GEN-LAST:event_btnLibrosActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        log.closeSession(this);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void btnAutoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAutoresActionPerformed
        nav.show("Autor");
    }//GEN-LAST:event_btnAutoresActionPerformed

    private void btnGenerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerosActionPerformed
        nav.show("Genero");
    }//GEN-LAST:event_btnGenerosActionPerformed

    private void btnEditorialesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditorialesActionPerformed
        nav.show("Editorial");
    }//GEN-LAST:event_btnEditorialesActionPerformed

    private void btnRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRolActionPerformed
       nav.show("Rol");
    }//GEN-LAST:event_btnRolActionPerformed

    private void btnUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioActionPerformed
       nav.show("Usuario");
    }//GEN-LAST:event_btnUsuarioActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        nav.show("Cliente");
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnMoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMoraActionPerformed
        FormHelper.ShowOrActivate(MoraPanel.class,null);
    }//GEN-LAST:event_btnMoraActionPerformed

    private void btnPrestarLIbroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrestarLIbroActionPerformed
        nav.show("Prestar");
    }//GEN-LAST:event_btnPrestarLIbroActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        nav.show("Prestamos");
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        nav.show("Auditoria");
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu OpAuditoria;
    private javax.swing.JMenu OpClientes;
    private javax.swing.JMenu OpLibros;
    private javax.swing.JMenu OpPrestamos;
    private javax.swing.JMenu OpUsuarios;
    private javax.swing.JMenuItem btnAutores;
    private javax.swing.JMenuItem btnClientes;
    private javax.swing.JMenuItem btnEditoriales;
    private javax.swing.JMenuItem btnGeneros;
    private javax.swing.JMenuItem btnLibros;
    private javax.swing.JMenuItem btnMora;
    private javax.swing.JMenuItem btnPrestarLIbro;
    private javax.swing.JMenuItem btnRol;
    private javax.swing.JMenuItem btnUsuario;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem5;
    // End of variables declaration//GEN-END:variables
}
