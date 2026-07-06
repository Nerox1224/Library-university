package Servicios;

import ConnectionSql.AuditoriaDAO;
import Modelo.Clases.Reporte;
import Principal.UserLogin;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class AuditoriaService {
    private final AuditoriaDAO auditoriaDAO = new AuditoriaDAO();
    
    public void generateReportUser(String path_type_report,String title,String state, String rol,boolean filter, String filters){
       try{
           Reporte r = auditoriaDAO.reportUser(filter,state,rol);
           report(path_type_report,title,r,filters);
       }catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       }
   }
    
    public void generateReportClient(String path_type_report,String title,String access,boolean filter, String filters){
       try{
           Reporte r = auditoriaDAO.reportClient(filter,access);
           report(path_type_report,title,r,filters);
       }catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       }
   }
    public void generateReportAutor(String path_type_report,String title){
       try{
           Reporte r = auditoriaDAO.reportAutor();
           report(path_type_report,title,r,"-");
       }catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       }
   }
    public void generateReportGenere(String path_type_report,String title){
       try{
           Reporte r = auditoriaDAO.reportGenre();
           report(path_type_report,title,r,"-");
       }catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       }
   }
    public void generateReportEditorial(String path_type_report,String title){
       try{
           Reporte r = auditoriaDAO.reportEditorial();
           report(path_type_report,title,r,"-");
       }catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       }
   }
    
    public void generateReportBook(String path_type_report, String title, boolean filter, boolean filterCopy,boolean filterBook,
            int id,String genre, String autor, String filters){
       try{
           Reporte r;
           if(filterCopy)
               r = auditoriaDAO.reportBookCopy(filter, genre, autor,filterBook,id);
           else
               r = auditoriaDAO.reportBook(filter, genre, autor);
           report(path_type_report,title,r,filters);
       }
       catch(Exception e){
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       } 
    }
    
    public void generateReportLoan(String path_type_report, String title, String DNI, String mora, java.sql.Date date,
            boolean filter,boolean  filterInfo,boolean filterIndex, int index, String filters){
        try{
           Reporte r;
           if(filterInfo)
               r = auditoriaDAO.reportLoanDetail(filterIndex,index);
           else
               r = auditoriaDAO.reportLoan(filter, DNI, mora, date);
           
           report(path_type_report,title,r,filters);
       }
       catch(Exception e){
           System.err.println(e);
           throw new RuntimeException("Error al generar el datos del reporte.(Service)",e);
       } 
    }
    
    private void report(String path_type_report, String title,Reporte r,String filters){
       try{
           String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
           String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH-mm-ss"));
           String ruta = selectPath(title,fecha,hora);

           if (ruta == null)
               throw new RuntimeException();
           
           Document document = new Document(PageSize.A4);
           PdfWriter.getInstance(document,new FileOutputStream(ruta));
           document.open();

           //icono tipo de reporte
           Image icono = Image.getInstance(getClass().getResource(path_type_report));
           icono.scaleAbsolute(60, 60);
           icono.setAbsolutePosition(40, 750);
           document.add(icono);

           //logo de la empresa
           Image logo = Image.getInstance(getClass().getResource("/Recursos/BibliotecaLogo.png"));
           logo.scaleAbsolute(120, 120);
           logo.setAbsolutePosition(450, 720);
           document.add(logo);

           //Titulo
           Font titulo = new Font(Font.FontFamily.HELVETICA,24,Font.BOLD);
           Paragraph pTitulo =new Paragraph(title,titulo);
           pTitulo.setAlignment(Element.ALIGN_CENTER);
           document.add(pTitulo);
           document.add(new Paragraph(" "));

           //datos
           Font normal = new Font(Font.FontFamily.HELVETICA,11,Font.NORMAL);
             
           //usuario auditor y filtros
           Paragraph user_auditor = new Paragraph();
           user_auditor.add(new Chunk("\n", normal));
           user_auditor.add(new Chunk("\n", normal));
           user_auditor.add(new Chunk("Auditor: ", normal));
           user_auditor.add(new Chunk(UserLogin.user.getDNI(), normal));
           user_auditor.add(new Chunk("                    ", normal));
           user_auditor.add(new Chunk("Filtros: ", normal));
           user_auditor.add(new Chunk(filters, normal));
           document.add(user_auditor);

           // Fecha en la que se realizo el reporte
           Paragraph date_report = new Paragraph();
           date_report.add(new Chunk("Fecha: ", normal));
           date_report.add(new Chunk(fecha, normal));
           date_report.add(new Chunk("                    ", normal));
           date_report.add(new Chunk("Hora: ", normal));
           date_report.add(new Chunk(hora, normal));
           date_report.add(new Chunk(" \n", normal));
           date_report.add(new Chunk(" \n", normal));
           document.add(date_report);

           PdfPTable tabla = new PdfPTable(r.getColumn());
           tabla.setWidthPercentage(100);

           // ENCABEZADOS
           for (var h : r.getHeading())
               tabla.addCell(headCell((String) h,normal));
           
           LineSeparator ls = new LineSeparator();
           ls.setLineWidth(1f);
           ls.setPercentage(90);     
           document.add(new Chunk(ls));

           // DATOS
           Font font_table = new Font(Font.FontFamily.HELVETICA,9,Font.NORMAL);
           for (var d : r.getData()) 
               tabla.addCell(cell((String) d,font_table));

           document.add(tabla);
           document.close();

           System.out.println("PDF generado: " + ruta);
           File pdf = new File(ruta);

           if (Desktop.isDesktopSupported()) {
               Desktop.getDesktop().open(pdf);
           }
    
       }catch(Exception e){
           throw new RuntimeException("Error al generar el reporte. (service)",e);
       }
   }
    private PdfPCell headCell(String texto,Font font) {
       PdfPCell celda = new PdfPCell(new Phrase(texto,font));
       celda.setHorizontalAlignment(Element.ALIGN_CENTER);
       celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
       celda.setMinimumHeight(30f);
       celda.setBorder(0);
       celda.setBorder(PdfPCell.BOTTOM);
       celda.setBorderWidthBottom(1f);
       return celda;
   }
    private PdfPCell cell(String texto,Font font) {
       PdfPCell celda = new PdfPCell(new Phrase(texto,font));
       celda.setHorizontalAlignment(Element.ALIGN_CENTER);
       celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
       celda.setMinimumHeight(30f);
       celda.setBorder(0);
       return celda;
   }
    private String selectPath(String title,String fecha, String hora){
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar reporte");
        chooser.setSelectedFile(new File(title + "_" + UserLogin.user.getDNI() + "_" + fecha + "_" +hora
                +".pdf"));

        int opcion = chooser.showSaveDialog(null);

        if (opcion != JFileChooser.APPROVE_OPTION) {
            return null;
       }
        File archivo = chooser.getSelectedFile();
        
        if (archivo.exists()) {
            if(JOptionPane.showConfirmDialog(null,"El archivo ya existe.\n¿Desea reemplazarlo?","Confirmar",
                    JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION)
                    return null;
        }
        
        if (!archivo.getName().toLowerCase().endsWith(".pdf")) {
            archivo = new File(archivo.getAbsolutePath() + ".pdf");
        }

        String ruta = archivo.getAbsolutePath();
        return ruta;
    }
}
