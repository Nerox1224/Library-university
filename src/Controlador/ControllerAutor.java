package Controlador;

import Modelo.Clases.Autor;
import Servicios.AutorService;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerAutor{
    private final AutorService service = new AutorService();
    /*
    private final String[] ComboOptions = {"Nombre","Fecha"};
    private final String[] Titulos = {"Id","Autor","Fecha nacimiento"};*/
    
    public List<Autor> loadData(){
        return service.loadData();
    }
    
    public Object register(String name, Date fecha){
        if(name.isBlank() || fecha == null) 
            return "Completa todos los campos.";
        
        Autor a = new Autor(-1, name, new java.sql.Date(fecha.getTime()));
        
        return service.register(a)? true: "Error al tratar de registrar";
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
    
    public List<Autor> find(String TipoBusq,String busq,Date fecha){
        switch (TipoBusq) {
            case "Nombre" ->{
                if(busq.isBlank()){
                    JOptionPane.showMessageDialog(null, "Complete el nombre de busqueda");
                    return null;
                }
                return service.findByName(busq);
            }
            case "Fecha" ->{
               if(fecha == null){
                    JOptionPane.showMessageDialog(null, "Complete el fecha de busqueda");
                    return null;
                }
               return service.findByDate(new java.sql.Date(fecha.getTime()));
            }
            default -> throw new AssertionError();
        }
    }
}
