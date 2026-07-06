package Controlador;

import Servicios.AuditoriaService;
import java.util.Date;

public class ControllerAuditoria {
    private final AuditoriaService service = new AuditoriaService();
    
    public String reportUser(boolean filter,boolean state,boolean rol,String state_,String rol_){
        String filters = "Sin filtros";
        try{
            String path = "/Recursos/IconUser.png";
            String title = "Reporte de Usuarios";
        
            if(filter){
                filters = "";
                    if(state)
                        filters += "Estado  ";
                    if(rol)
                        filters += "Rol  ";
            }
            if(filters.isBlank())
                filters = "Sin filtros";
            service.generateReportUser(path,title,state_,rol_,filter,filters);
            return "Reporte generado correctamente.";
        }catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    
    public String reportClient(boolean filter,boolean access,String access_){
        String filters = "Sin filtros";
        try{
            String path = "/Recursos/IconCliente.png";
            String title = "Reporte de Clientes";
            String filt_access = "";
        
            if(filter){
                filters = "";
                    if(access){
                        filt_access = access_;
                        filters += "Estado  ";
                    }
            }
            if(filters.isBlank())
                filters = "Sin filtros";
            service.generateReportClient(path,title,filt_access,access,filters);
            return "Reporte generado correctamente.";
        }catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    
    public String reportAutor(){
        try{
            String path = "/Recursos/Autores.jpg";
            String title = "Reporte de Autores";
            service.generateReportAutor(path,title);
            return "Reporte generado correctamente.";
        }catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    public String reportGenre(){
        try{
            String path = "/Recursos/Géneros.png";
            String title = "Reporte de Géneros";
            service.generateReportAutor(path,title);
            return "Reporte generado correctamente.";
        }catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    public String reportEditorial(){
        try{
            String path = "/Recursos/editorial.png";
            String title = "Reporte de Editoriales";
            service.generateReportEditorial(path,title);
            return "Reporte generado correctamente.";
        }catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    
    public String reportBook(boolean filter, boolean genre, boolean autor, String genre_, String autor_,boolean filterCopy,
            boolean filterBook, String id){
        try{
            String path = "/Recursos/IconLibros.png";
            String title = "Reporte de Libros";
            String filters ="Sin Filtros";
            int id_ = -1;
            if(filterCopy){
                title = "Reporte de Copias";
                if(filterBook && !id.isBlank()){
                    id_ = Integer.parseInt(id);
                    filters = "Libro(" + id + ")";
                }
            }
            else{
                if(filter){
                    filters = "";
                    if(autor)
                        filters += "Autor(" + autor_+ ") " ;
                    if(genre)
                        filters += "Género" + genre_+ ") ";
                }
                if(filters.isBlank())
                    filters = "Sin filtros";
            }
            service.generateReportBook(path, title, filter,filterCopy,filterBook,id_,genre_,autor_,filters);
            return "Reporte generado correctamente.";
        }
        catch(NumberFormatException ne){
            return "Id invalido, el formato no es un número.";
        }
        catch(Exception e){
            return "No se pudo generar el archivo pdf";
        }
    }
    
    public String reportLoan(boolean filter, boolean DNI, boolean mora,boolean date, String DNI_, String mora_, Date date_,
            boolean filterLoanBook,boolean filterLoan, String id){
        try{
            String path = "/Recursos/IconLoan_1.png";
            String title = "Reporte de Prestamos";
            String filters ="Sin Filtros";
            int id_ = -1;
            java.sql.Date fecha = null;
            if(filterLoanBook){
                title = "Reporte detalle de prestamos";
                if(filterLoan && !id.isBlank()){
                    id_ = Integer.parseInt(id);
                    filters = "Prestamo(" + id + ")";
                }
            }
            else{
                if(filter){
                    filters = "";
                    if(DNI)
                        filters += "DNI(" + DNI_+ ") ";
                    if(date){
                        fecha = new java.sql.Date(date_.getTime());
                        filters += "Fecha(" + date +")";
                    }
                    if(mora)
                        filters += "Mora(" + mora_+ ") " ;
                }
                if(filters.isBlank())
                    filters = "Sin filtros";
            }
            service.generateReportLoan(path, title, DNI_,mora_,fecha,filter,filterLoanBook, filterLoan, id_, filters);
            return "Reporte generado correctamente.";
        }
        catch(NumberFormatException ne){
            return "Id invalido, el formato no es un número.";
        }
        catch(Exception e){
            return e.toString();
        }
    }
}
