package UI.Auditorias;

import Controlador.ControllerAuditoria;
import Controlador.ControllerRol;
import Modelo.Clases.Rol;
import com.toedter.calendar.JDateChooser;
import java.awt.TextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class AuditoriaPanel extends javax.swing.JPanel {

    ControllerAuditoria controller = new ControllerAuditoria();
    
    //rellenar datos
    ControllerRol c_rol = new ControllerRol();
    
    public AuditoriaPanel() {
        initComponents();
        
        for(var i : c_rol.loadData())
            cbUserRol.addItem(i);
    }
    
    private void enableCombo(JRadioButton r, JComboBox c){
        if(!r.isSelected())
            c.setEnabled(false);
        else
            c.setEnabled(true);
    }
    private void enableText(JRadioButton r, JTextField c){
        if(!r.isSelected())
            c.setEnabled(false);
        else
            c.setEnabled(true);
    }
    private void enablefiltersCombo(JRadioButton r, JRadioButton rf, JComboBox c){
        if(!r.isSelected()){
            rf.setEnabled(false);
            c.setEnabled(false);
        }
        else{
            rf.setEnabled(true);
            enableCombo(rf, c);
        }
    }
    private void enablefiltersText(JRadioButton r, JRadioButton rf, JTextField c){
        if(!r.isSelected()){
            rf.setEnabled(false);
            c.setEnabled(false);
        }
        else{
            rf.setEnabled(true);
            enableText(rf, c);
        }
    }
    private void enablefiltersDate(JRadioButton r, JRadioButton rf, JDateChooser c){
        if(!r.isSelected()){
            rf.setEnabled(false);
            c.setEnabled(false);
        }
        else{
            rf.setEnabled(true);
            if(!rf.isSelected())
                c.setEnabled(false);
            else
                c.setEnabled(true);
        }
        
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        filterUser = new javax.swing.JRadioButton();
        user_p = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        userState = new javax.swing.JRadioButton();
        jSeparator2 = new javax.swing.JSeparator();
        userRol = new javax.swing.JRadioButton();
        cbUserRol = new javax.swing.JComboBox<>();
        cbUserState = new javax.swing.JComboBox<>();
        btnReportUser = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        filterLoan = new javax.swing.JRadioButton();
        Loan_p = new javax.swing.JPanel();
        jSeparator4 = new javax.swing.JSeparator();
        loanDNI = new javax.swing.JRadioButton();
        LoanMoraState = new javax.swing.JRadioButton();
        txtLoanDNI = new javax.swing.JTextField();
        jSeparator5 = new javax.swing.JSeparator();
        cbLoanMoraState = new javax.swing.JComboBox<>();
        LoanDate = new javax.swing.JRadioButton();
        dcLoanDate = new com.toedter.calendar.JDateChooser();
        jSeparator6 = new javax.swing.JSeparator();
        detail_p = new javax.swing.JPanel();
        jSeparator7 = new javax.swing.JSeparator();
        txtLoanIndex = new javax.swing.JTextField();
        loanIndex = new javax.swing.JRadioButton();
        loanDetail = new javax.swing.JRadioButton();
        btnReportLoan = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        filterClient = new javax.swing.JRadioButton();
        client_p = new javax.swing.JPanel();
        jSeparator3 = new javax.swing.JSeparator();
        clientAccess = new javax.swing.JRadioButton();
        cbClientAcces = new javax.swing.JComboBox<>();
        btnReportClient = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        filterBook = new javax.swing.JRadioButton();
        book_p = new javax.swing.JPanel();
        jSeparator11 = new javax.swing.JSeparator();
        txtBookGenre = new javax.swing.JTextField();
        bookGenre = new javax.swing.JRadioButton();
        txtBookAutor = new javax.swing.JTextField();
        bookAutor = new javax.swing.JRadioButton();
        jSeparator12 = new javax.swing.JSeparator();
        btnReportBook = new javax.swing.JButton();
        reportAllCopy = new javax.swing.JRadioButton();
        copy_p = new javax.swing.JPanel();
        jSeparator13 = new javax.swing.JSeparator();
        txtBookIndex = new javax.swing.JTextField();
        filterCopy = new javax.swing.JRadioButton();
        btnReportAutor = new javax.swing.JButton();
        btnReportGenre = new javax.swing.JButton();
        btnReportEditorial = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Usuarios"));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        filterUser.setText("Filtrar información del reporte");
        filterUser.addActionListener(this::filterUserActionPerformed);
        jPanel1.add(filterUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        user_p.setEnabled(false);
        user_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        user_p.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 240, 20));

        userState.setText("Estado");
        userState.setEnabled(false);
        userState.addActionListener(this::userStateActionPerformed);
        user_p.add(userState, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 90, 20));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        user_p.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, 240, 20));

        userRol.setText("Rol");
        userRol.setEnabled(false);
        userRol.addActionListener(this::userRolActionPerformed);
        user_p.add(userRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 50, -1));

        cbUserRol.setBackground(new java.awt.Color(242, 242, 242));
        cbUserRol.setBorder(null);
        cbUserRol.setEnabled(false);
        user_p.add(cbUserRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 240, 40));

        cbUserState.setBackground(new java.awt.Color(242, 242, 242));
        cbUserState.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        cbUserState.setBorder(null);
        cbUserState.setEnabled(false);
        user_p.add(cbUserState, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 240, 40));

        jPanel1.add(user_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 320, 180));

        btnReportUser.setBackground(new java.awt.Color(204, 204, 204));
        btnReportUser.setText("Reporte de usuarios");
        btnReportUser.setBorderPainted(false);
        btnReportUser.setFocusPainted(false);
        btnReportUser.addActionListener(this::btnReportUserActionPerformed);
        jPanel1.add(btnReportUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 250, 260, 40));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 360, 310));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Prestamos"));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        filterLoan.setText("Filtrar información del reporte");
        filterLoan.addActionListener(this::filterLoanActionPerformed);
        jPanel3.add(filterLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        Loan_p.setEnabled(false);
        Loan_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        Loan_p.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 240, 20));

        loanDNI.setText("DNI (Cliente)");
        loanDNI.setEnabled(false);
        loanDNI.addActionListener(this::loanDNIActionPerformed);
        Loan_p.add(loanDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        LoanMoraState.setText("Estado de mora");
        LoanMoraState.setEnabled(false);
        LoanMoraState.addActionListener(this::LoanMoraStateActionPerformed);
        Loan_p.add(LoanMoraState, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        txtLoanDNI.setBackground(new java.awt.Color(242, 242, 242));
        txtLoanDNI.setEnabled(false);
        Loan_p.add(txtLoanDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 240, 40));

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        Loan_p.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, 240, 20));

        cbLoanMoraState.setBackground(new java.awt.Color(242, 242, 242));
        cbLoanMoraState.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sin Mora", "Pendiente", "Pagado" }));
        cbLoanMoraState.setBorder(null);
        cbLoanMoraState.setEnabled(false);
        Loan_p.add(cbLoanMoraState, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 240, 40));

        LoanDate.setText("Fecha");
        LoanDate.setEnabled(false);
        LoanDate.addActionListener(this::LoanDateActionPerformed);
        Loan_p.add(LoanDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, -1, -1));

        dcLoanDate.setEnabled(false);
        Loan_p.add(dcLoanDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 240, 40));

        jSeparator6.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        Loan_p.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 240, 20));

        detail_p.setEnabled(false);
        detail_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator7.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator7.setForeground(new java.awt.Color(0, 0, 0));
        detail_p.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 240, 20));

        txtLoanIndex.setBackground(new java.awt.Color(242, 242, 242));
        txtLoanIndex.setEnabled(false);
        detail_p.add(txtLoanIndex, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 240, 40));

        loanIndex.setText("Prestamo especifico (Id)");
        loanIndex.setEnabled(false);
        loanIndex.addActionListener(this::loanIndexActionPerformed);
        detail_p.add(loanIndex, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        Loan_p.add(detail_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 270, 110));

        loanDetail.setText("Informacion detallada");
        loanDetail.addActionListener(this::loanDetailActionPerformed);
        Loan_p.add(loanDetail, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, -1, -1));

        jPanel3.add(Loan_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 320, 430));

        btnReportLoan.setBackground(new java.awt.Color(204, 204, 204));
        btnReportLoan.setText("Reporte de prestamo");
        btnReportLoan.setBorderPainted(false);
        btnReportLoan.setFocusPainted(false);
        btnReportLoan.addActionListener(this::btnReportLoanActionPerformed);
        jPanel3.add(btnReportLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 560, 260, 40));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 20, 360, 640));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Clientes"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        filterClient.setText("Filtrar información del reporte");
        filterClient.addActionListener(this::filterClientActionPerformed);
        jPanel2.add(filterClient, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        client_p.setEnabled(false);
        client_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        client_p.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, 240, 20));

        clientAccess.setText("Acceso");
        clientAccess.setEnabled(false);
        clientAccess.addActionListener(this::clientAccessActionPerformed);
        client_p.add(clientAccess, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        cbClientAcces.setBackground(new java.awt.Color(242, 242, 242));
        cbClientAcces.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "Restringido" }));
        cbClientAcces.setBorder(null);
        cbClientAcces.setEnabled(false);
        client_p.add(cbClientAcces, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 240, 40));

        jPanel2.add(client_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 320, 120));

        btnReportClient.setBackground(new java.awt.Color(204, 204, 204));
        btnReportClient.setText("Reporte de clientes");
        btnReportClient.setBorderPainted(false);
        btnReportClient.setFocusPainted(false);
        btnReportClient.addActionListener(this::btnReportClientActionPerformed);
        jPanel2.add(btnReportClient, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 230, 260, 40));

        add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 360, 310));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Libros"));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        filterBook.setText("Filtrar información del reporte");
        filterBook.addActionListener(this::filterBookActionPerformed);
        jPanel4.add(filterBook, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        book_p.setEnabled(false);
        book_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator11.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator11.setForeground(new java.awt.Color(0, 0, 0));
        book_p.add(jSeparator11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 240, 20));

        txtBookGenre.setBackground(new java.awt.Color(242, 242, 242));
        txtBookGenre.setEnabled(false);
        book_p.add(txtBookGenre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 240, 40));

        bookGenre.setText("Género");
        bookGenre.setEnabled(false);
        bookGenre.addActionListener(this::bookGenreActionPerformed);
        book_p.add(bookGenre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        txtBookAutor.setBackground(new java.awt.Color(242, 242, 242));
        txtBookAutor.setEnabled(false);
        txtBookAutor.addActionListener(this::txtBookAutorActionPerformed);
        book_p.add(txtBookAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 240, 40));

        bookAutor.setText("Autores");
        bookAutor.setEnabled(false);
        bookAutor.addActionListener(this::bookAutorActionPerformed);
        book_p.add(bookAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        jSeparator12.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator12.setForeground(new java.awt.Color(0, 0, 0));
        book_p.add(jSeparator12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 240, 20));

        jPanel4.add(book_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 320, 180));

        btnReportBook.setBackground(new java.awt.Color(204, 204, 204));
        btnReportBook.setText("Reporte de libros");
        btnReportBook.setBorderPainted(false);
        btnReportBook.setFocusPainted(false);
        btnReportBook.addActionListener(this::btnReportBookActionPerformed);
        jPanel4.add(btnReportBook, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 260, 40));

        reportAllCopy.setText("Reportar todas las copias");
        reportAllCopy.addActionListener(this::reportAllCopyActionPerformed);
        jPanel4.add(reportAllCopy, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        copy_p.setEnabled(false);
        copy_p.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator13.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator13.setForeground(new java.awt.Color(0, 0, 0));
        copy_p.add(jSeparator13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 240, 20));

        txtBookIndex.setBackground(new java.awt.Color(242, 242, 242));
        txtBookIndex.setEnabled(false);
        copy_p.add(txtBookIndex, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 240, 40));

        filterCopy.setText("Libro especifico");
        filterCopy.setEnabled(false);
        filterCopy.addActionListener(this::filterCopyActionPerformed);
        copy_p.add(filterCopy, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jPanel4.add(copy_p, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 290, 90));

        add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 20, 360, 450));

        btnReportAutor.setBackground(new java.awt.Color(204, 204, 204));
        btnReportAutor.setText("Reporte de autores");
        btnReportAutor.setBorderPainted(false);
        btnReportAutor.setFocusPainted(false);
        btnReportAutor.addActionListener(this::btnReportAutorActionPerformed);
        add(btnReportAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 510, 260, 40));

        btnReportGenre.setBackground(new java.awt.Color(204, 204, 204));
        btnReportGenre.setText("Reporte de generos");
        btnReportGenre.setBorderPainted(false);
        btnReportGenre.setFocusPainted(false);
        btnReportGenre.addActionListener(this::btnReportGenreActionPerformed);
        add(btnReportGenre, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 560, 260, 40));

        btnReportEditorial.setBackground(new java.awt.Color(204, 204, 204));
        btnReportEditorial.setText("Reporte de editoriales");
        btnReportEditorial.setBorderPainted(false);
        btnReportEditorial.setFocusPainted(false);
        btnReportEditorial.addActionListener(this::btnReportEditorialActionPerformed);
        add(btnReportEditorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 610, 260, 40));
    }// </editor-fold>//GEN-END:initComponents

    private void btnReportLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportLoanActionPerformed
            String rs = controller.reportLoan(filterLoan.isSelected(), loanDNI.isSelected(), LoanMoraState.isSelected(),
                    LoanDate.isSelected(), txtLoanDNI.getText(), cbLoanMoraState.getSelectedItem().toString(),
                    dcLoanDate.getDate(), loanDetail.isSelected(), loanIndex.isSelected(),txtLoanIndex.getText());
            JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportLoanActionPerformed

    private void btnReportClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportClientActionPerformed
        String rs = controller.reportClient(filterClient.isSelected(), clientAccess.isSelected(), (String)cbClientAcces.getSelectedItem());
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportClientActionPerformed

    private void btnReportUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportUserActionPerformed
        Rol r = (Rol) cbUserRol.getSelectedItem();
        String rs = controller.reportUser(filterUser.isSelected(),userState.isSelected(),userRol.isSelected(), 
                cbUserState.getSelectedItem().toString(), r.getRol());
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportUserActionPerformed

    private void btnReportBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportBookActionPerformed
        String rs = controller.reportBook(filterBook.isSelected(), bookGenre.isSelected(), bookAutor.isSelected(),
                txtBookGenre.getText(), txtBookAutor.getText(),reportAllCopy.isSelected(),filterCopy.isSelected(),
                txtBookIndex.getText());
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportBookActionPerformed

    private void filterUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterUserActionPerformed
        enablefiltersCombo(filterUser, userRol,cbUserRol);
        enablefiltersCombo(filterUser, userState,cbUserState);
    }//GEN-LAST:event_filterUserActionPerformed

    private void filterClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterClientActionPerformed
        enablefiltersCombo(filterClient, clientAccess,cbClientAcces);
    }//GEN-LAST:event_filterClientActionPerformed

    private void filterLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterLoanActionPerformed
        enablefiltersText(filterLoan, loanDNI,txtLoanDNI);                                           
        enablefiltersCombo(filterLoan, LoanMoraState,cbLoanMoraState);                                           
        enablefiltersDate(filterLoan, LoanDate,dcLoanDate);     
    }//GEN-LAST:event_filterLoanActionPerformed

    private void filterBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterBookActionPerformed
        enablefiltersText(filterBook,bookAutor,txtBookAutor);                                       
        enablefiltersText(filterBook,bookGenre,txtBookGenre);
    }//GEN-LAST:event_filterBookActionPerformed

    private void btnReportAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportAutorActionPerformed
        String rs = controller.reportAutor();
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportAutorActionPerformed

    private void btnReportGenreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportGenreActionPerformed
        String rs = controller.reportGenre();
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportGenreActionPerformed

    private void btnReportEditorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportEditorialActionPerformed
        String rs = controller.reportEditorial();
        JOptionPane.showMessageDialog(this, rs,"Info",JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnReportEditorialActionPerformed

    private void userStateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userStateActionPerformed
        enableCombo(userState, cbUserState);
    }//GEN-LAST:event_userStateActionPerformed

    private void userRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userRolActionPerformed
        enableCombo(userRol, cbUserRol);
    }//GEN-LAST:event_userRolActionPerformed

    private void clientAccessActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientAccessActionPerformed
        enableCombo(clientAccess, cbClientAcces);
    }//GEN-LAST:event_clientAccessActionPerformed

    private void bookGenreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookGenreActionPerformed
        enableText(bookGenre, txtBookGenre);
    }//GEN-LAST:event_bookGenreActionPerformed

    private void bookAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookAutorActionPerformed
        enableText(bookAutor, txtBookAutor);
    }//GEN-LAST:event_bookAutorActionPerformed

    private void reportAllCopyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportAllCopyActionPerformed
        enablefiltersText(reportAllCopy, filterCopy,txtBookIndex);
    }//GEN-LAST:event_reportAllCopyActionPerformed

    private void filterCopyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterCopyActionPerformed
        enableText(filterCopy, txtBookIndex);
    }//GEN-LAST:event_filterCopyActionPerformed

    private void loanDNIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loanDNIActionPerformed
        enableText(loanDNI, txtLoanDNI);
    }//GEN-LAST:event_loanDNIActionPerformed

    private void LoanMoraStateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoanMoraStateActionPerformed
        enableCombo(LoanMoraState, cbLoanMoraState);
    }//GEN-LAST:event_LoanMoraStateActionPerformed

    private void LoanDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoanDateActionPerformed
        if(!LoanDate.isSelected())
            dcLoanDate.setEnabled(false);
        else
            dcLoanDate.setEnabled(true);
    }//GEN-LAST:event_LoanDateActionPerformed

    private void loanDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loanDetailActionPerformed
        enablefiltersText(loanDetail, loanIndex,txtLoanIndex);
    }//GEN-LAST:event_loanDetailActionPerformed

    private void loanIndexActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loanIndexActionPerformed
        enableText(loanIndex, txtLoanIndex);
    }//GEN-LAST:event_loanIndexActionPerformed

    private void txtBookAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBookAutorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBookAutorActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton LoanDate;
    private javax.swing.JRadioButton LoanMoraState;
    private javax.swing.JPanel Loan_p;
    private javax.swing.JRadioButton bookAutor;
    private javax.swing.JRadioButton bookGenre;
    private javax.swing.JPanel book_p;
    private javax.swing.JButton btnReportAutor;
    private javax.swing.JButton btnReportBook;
    private javax.swing.JButton btnReportClient;
    private javax.swing.JButton btnReportEditorial;
    private javax.swing.JButton btnReportGenre;
    private javax.swing.JButton btnReportLoan;
    private javax.swing.JButton btnReportUser;
    private javax.swing.JComboBox<String> cbClientAcces;
    private javax.swing.JComboBox<String> cbLoanMoraState;
    private javax.swing.JComboBox<Rol> cbUserRol;
    private javax.swing.JComboBox<String> cbUserState;
    private javax.swing.JRadioButton clientAccess;
    private javax.swing.JPanel client_p;
    private javax.swing.JPanel copy_p;
    private com.toedter.calendar.JDateChooser dcLoanDate;
    private javax.swing.JPanel detail_p;
    private javax.swing.JRadioButton filterBook;
    private javax.swing.JRadioButton filterClient;
    private javax.swing.JRadioButton filterCopy;
    private javax.swing.JRadioButton filterLoan;
    private javax.swing.JRadioButton filterUser;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JRadioButton loanDNI;
    private javax.swing.JRadioButton loanDetail;
    private javax.swing.JRadioButton loanIndex;
    private javax.swing.JRadioButton reportAllCopy;
    private javax.swing.JTextField txtBookAutor;
    private javax.swing.JTextField txtBookGenre;
    private javax.swing.JTextField txtBookIndex;
    private javax.swing.JTextField txtLoanDNI;
    private javax.swing.JTextField txtLoanIndex;
    private javax.swing.JRadioButton userRol;
    private javax.swing.JRadioButton userState;
    private javax.swing.JPanel user_p;
    // End of variables declaration//GEN-END:variables
}
