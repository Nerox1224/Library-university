package UI.Libros.Details;

import Modelo.Clases.Libro;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class DetailBook extends javax.swing.JDialog {
    
    private final DefaultListModel modelA = new DefaultListModel();
    private final DefaultListModel modelG = new DefaultListModel();
    
    public DetailBook(JPanel p, Libro l) {
        super((JFrame) SwingUtilities.getWindowAncestor(p), true);
        initComponents();
        setTitle("Información detallada");
        setIconImage(new ImageIcon(getClass().getResource("/BibliotecaLogo.png")).getImage());
        setLocationRelativeTo(null);
        txtTitulo.setText(l.getTitulo());
        ListAutores.setModel(modelA);
        ListaGeneros.setModel(modelG);
        loadData(l);
    }

    private void loadData(Libro l){
        modelA.addAll(l.getAutores());
        modelG.addAll(l.getGeneros());
    }
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListAutores = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ListaGeneros = new javax.swing.JList<>();
        jLabel2 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setViewportView(ListAutores);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 210, 210));

        jLabel1.setText("Autores");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 90, -1, -1));

        jScrollPane2.setViewportView(ListaGeneros);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 130, 210));

        jLabel2.setText("Generos");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, -1, -1));

        txtTitulo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtTitulo.setText("**********");
        txtTitulo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 370, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, 340));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<String> ListAutores;
    private javax.swing.JList<String> ListaGeneros;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel txtTitulo;
    // End of variables declaration//GEN-END:variables
}
