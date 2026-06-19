package Controlador;

import Modelo.Clases.Editorial;
import Servicios.EditorialService;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerEditorial {
    private final EditorialService service = new EditorialService();
    
    public List<Editorial> loadData(){
        return service.loadData();
    }
    
    public Object register(String codigo,String nombre, Date fecha){
        if(codigo.isBlank() || nombre.isBlank() || fecha == null)
            return "Complete los campos ";
        if(codigo.length() > 6 || codigo.length() < 6)
            return "Formaro de Codigo invalido (max 6 digítos)";
        
        Editorial e = new Editorial(-1, codigo, nombre, new java.sql.Date(fecha.getTime()));
        
        return service.register(e)? true : "Error al registrar la editorial";
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
    
    public Object update (int id,String codigo,String nombre,Date fecha){
        if(codigo.isBlank() || nombre.isBlank() || fecha == null)
            return "Completa todos los campos.";
    
        if(codigo.length() < 6 || codigo.length() > 6)
            return "Formato de código inválido.";
        
        Editorial e = new Editorial(id, codigo, nombre, new java.sql.Date(fecha.getTime()));
        
        return service.update(e)? true : "Error al actualizar los datos de la editorial";
    }
    
    public List<Editorial> find(String TipoBusqueda,String busq,Date fecha){
        switch (TipoBusqueda) {
            case "Nombre" ->{
                if(busq.isBlank()) {
                    JOptionPane.showMessageDialog(null, "Complete el nombre de busqueda");
                    return null;
                }
                return service.findByName(busq);
            }
            case "Código" -> {
                if(busq.isBlank()) {
                    JOptionPane.showMessageDialog(null, "Complete el código de busqueda");
                    return null;
                }
                return service.findByCode(busq);
            }
            case "Fecha" -> {
                if(fecha == null) {
                    JOptionPane.showMessageDialog(null, "Complete el fecha de busqueda");
                    return null;
                }
                return service.findByDate(new java.sql.Date(fecha.getTime()));
            }
            default -> throw new AssertionError();
        }
    }
}
