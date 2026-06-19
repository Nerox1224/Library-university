package Controlador;

import Modelo.Clases.Rol;
import Modelo.Clases.Usuario;
import Servicios.HelpClases.PasswordHash;
import Servicios.UsuarioService;
import java.util.List;

public class ControllerUsuario {
    private final UsuarioService service = new UsuarioService();
    
    public List<Usuario> loadData(){
        return service.loadData();
    }
    
    public Object register(Usuario user){
        if(user.getDNI().isBlank() || user.getNombre().isBlank() || user.getApellido().isBlank() || user.getCorreo().isBlank()
                || user.getCelular().isBlank() || user.getPasswordHash().isBlank() || user.getRol() == null)
            return "Complete todos los campos.";
        if(user.getDNI().length() > 8 || user.getDNI().length() < 8 || user.getCelular().length() > 9 || user.getCelular().length() < 9
                || user.getCelular().charAt(0) != '9')
            return "DNI o Celular con formato invalido.";
        if(!user.getCorreo().contains("@gmail.com") && !user.getCorreo().contains("@hotmail.com"))
            return "Correo invalido, use(@gmail.com o @hotmail.com).";
        try{
            int i = Integer.parseInt(user.getDNI());
            int x = Integer.parseInt(user.getCelular());
        }
        catch (Exception e){
            return "DNI o Celular con formato invalido.";
        }
        return service.registerUser(user)? true: "Error al registar Usuario.";
    }
    
    public List<Usuario> find(String fb,String busq,Rol r,String estado){
        switch(fb){
            case "Nombre" -> {
                if(busq.isBlank()) return null;
                return service.findByName(busq);
            }
            case "DNI" -> {
                if(busq.isBlank()) return null;
                return service.findByDNI(busq);
            }
            case "Rol" ->{
                if(r == null) return null;
                return service.findByRole(r);
            }
            case "Estado" ->{
                if(estado.isBlank()) return null;
                return service.findByState(estado);
            }
            default -> {return null;}       
        }
    }
    
    public Usuario findById(int id){
        return service.findById(id);
    }
    
    public boolean downUser(String estado,int id){
        String newEstado = "Activo".equals(estado)? "Inactivo" : "Activo";
        return service.downUser(newEstado, id);
    }
    
    public Object update(Usuario user){
        if(user.getNombre().isBlank() || user.getApellido().isBlank() || user.getCorreo().isBlank()
                || user.getCelular().isBlank() || user.getRol() == null)
            return "Complete todos los campos.";
        if(user.getCelular().length() > 9 || user.getCelular().length() < 9 || user.getCelular().charAt(0) != '9')
            return "Celular con formato invalido.";
        if(!user.getCorreo().contains("@gmail.com") && !user.getCorreo().contains("@hotmail.com"))
            return "Correo invalido, use(@gmail.com o @hotmail.com).";
        try{
            int x = Integer.parseInt(user.getCelular());
        }
        catch(Exception e){
            return "Celular con formato invalido.";
        }
        if(user.getPasswordHash().isBlank())
            return service.updateWhithoutHash(user)? true : "Error al actualizar datos sin nueva contraseña." ;
        else{
            user.setHash(PasswordHash.sha256(user.getPasswordHash()));
            return service.updateHash(user)? true : "Error al actualizar datos con contraseña.";
        }
    }
    
    public boolean delete(int id){
        return service.deleteUser(id);
    }
    
    
    //------------------------------
    public List<Rol> loadRol(){
        return service.loadRole();
    }
}
