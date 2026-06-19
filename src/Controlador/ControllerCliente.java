package Controlador;

import Modelo.Clases.Cliente;
import Servicios.ClienteService;
import java.util.Collections;
import java.util.List;

public class ControllerCliente {
    private final ClienteService service = new ClienteService();
    
    public List<Cliente> loadData(){
        return service.loaData();
    }
    
    public Object register(Cliente c){
        if(c.getNombre().isBlank() || c.getApellido().isBlank() || c.getCelular().isBlank() || c.getCorreo().isBlank() || c.getDNI().isBlank())
            return "Completa todo los campos.";
        if(c.getDNI().length() > 8 || c.getDNI().length() < 8  || c.getCelular().length() > 9 || c.getCelular().length() < 9
                || c.getCelular().charAt(0) != '9')
            return "DNI o celular con formato invalido.";
        if(!c.getCorreo().contains("@gmail.com") && !c.getCorreo().contains("@hotmail.com"))
            return "Correo invalido, use(@gmail.com o @hotmail.com)";
        try{
            int v1 = Integer.parseInt(c.getDNI());
            int v2 = Integer.parseInt(c.getCelular());
        }
        catch(Exception e){
            return "DNI o celular con formato invalido.";
        }
        return service.register(c)? true : "Error al registrar Cliente.";    
    }
    
    public boolean delete(int id){
        return service.delete(id);
    }
    
    public List<Cliente> find(String fb,String busq,String state){
        switch (fb) {
            case "DNI" ->{
                if(busq.isBlank()) return Collections.emptyList();
                try{ //comprobamos que el dni es un numero
                    int comp = Integer.parseInt(busq);
                }
                catch (Exception e){
                    return null;
                }
                return service.findByDNI(busq);
            }
            case "Nombre" -> {
                if(busq.isBlank()) return Collections.emptyList();
                return service.findByName(busq);
            }
            case "Acceso" -> {return service.findByState(state);}
            default -> throw new AssertionError();
        }
    }
    
    
    public Object update(Cliente c){
        if(c.getApellido().isBlank() || c.getCelular().isBlank() || c.getCorreo().isBlank() || c.getDNI().isBlank())
            return "Completa todo los campos.";
        if(c.getCelular().length() > 9 || c.getCelular().length() < 9 || c.getCelular().charAt(0) != '9')
            return "DNI o celular con formato invalido.";
        if(!c.getCorreo().contains("@gmail.com") && !c.getCorreo().contains("@hotmail.com"))
            return "Correo invalido, use(@gmail.com o @hotmail.com)";
        try{
            int v2 = Integer.parseInt(c.getCelular());
        }
        catch(EnumConstantNotPresentException e){
            return "DNI o celular con formato invalido.";
        }
        return service.update(c) ? true : "Error al actualizar datos";
    }
    
    public boolean grantAccess(int id){
        return service.grantAccess(id);
    }
    public Cliente findById(int id){
        return service.findById(id);
    }
}
