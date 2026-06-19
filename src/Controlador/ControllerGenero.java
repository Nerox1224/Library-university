package Controlador;

import Modelo.Clases.Genero;
import Servicios.GeneroService;
import java.util.List;

public class ControllerGenero {
    private final GeneroService service = new GeneroService();
    
    public List<Genero> loadData(){
        return service.loadData();
    }
    
    public List<Genero> find(String nombre){
        if(nombre.isBlank())
            return null;
        return service.find(nombre);
    }
    
    public Object register(Genero genero){
        if(genero.getGenero().isBlank())
            return "Complete todos los campos.";
        return service.register(genero)? true : "Error al registrar el género";
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
}
