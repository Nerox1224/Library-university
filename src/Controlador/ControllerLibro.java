package Controlador;

import Modelo.Clases.Libro;
import Modelo.Clases.LibroCopia;
import Servicios.LibroService;
import java.util.List;

public class ControllerLibro {
    private final LibroService service = new LibroService();
    
    public List<Libro> loadData(){
        return service.loadData();
    }
    
    public List<LibroCopia> loadCopy(int id){
        return service.loadCopy(id);
    }
    public List<LibroCopia> loadCopy(){
        return service.loadCopy();
    }
    
    public Object register(Libro libro){
        if(libro.getTitulo().isBlank())
            return "El libro debe contar con un titulo.";        
        if(libro.getEditorial() == null)
            return "El libro debe contar con alguna editorial.";
        if(libro.getAutores().isEmpty() || libro.getGeneros().isEmpty())
            return "El libro debe conntar con al menos un autor y un genero.";
        return service.registrar(libro)? true: "Error al registra el libro.";
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
    public boolean deleteCopy(int id){
        return service.deleteCopy(id);
    }

    public List<Libro> find(int op,String busq){
        return service.find(op, busq);
    }
     public List<LibroCopia> findCopyByCode(String codigo){
         return service.findCopyByCode(codigo);
     }
    
    public Libro details (int id){
        return service.details(id);
    }
    
    public Object registerCopy(int id, String numCopias){
        try{
            int n = Integer.parseInt(numCopias);
            if(n > 20)
                return "Número máximo de copias exedido (max : 20)";
            else if(n < 1)
                return "Número mínimo de copias es 1";
            
            return service.registerCopy(id, n)? true: "Error al registrar las copias del libro.";
        }
        catch (NumberFormatException e){
            return "Ingrese un valor númerico";
        }
    }
}
