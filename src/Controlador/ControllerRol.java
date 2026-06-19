package Controlador;

import Modelo.Clases.Rol;
import Servicios.RolService;
import java.util.List;

public class ControllerRol {
    private final RolService service = new RolService();
    
    public List<Rol> loadData(){
        return service.loadData();
    } 
    
    public boolean register(Rol r){
        if(r.getRol().isBlank())
            return false;
        return service.register(r);
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
    
    public Object update(Rol r){
        if(r.getRol().isBlank())
            return "Complete el campo de rol para actualizar el registro.";
        return service.update(r)? true: "Error al actualizar";
    }
}
