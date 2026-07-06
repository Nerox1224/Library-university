package Servicios;

import ConnectionSql.RolDAO;
import ConnectionSql.UsuarioDAO;
import Modelo.Clases.Rol;
import Modelo.Clases.Usuario;
import java.util.List;

public class UsuarioService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final RolDAO  rolDAO = new RolDAO();
    
    public List<Usuario> loadData(){
        return usuarioDAO.loadData();
    }
    
    public boolean registerUser(Usuario user){
        return usuarioDAO.register(user);
    }
    
    public boolean deleteUser(int id){
        return usuarioDAO.delete(id);
    }
    
    public Usuario findById(int id){
        return usuarioDAO.findById(id);
    }
    
    public List<Usuario> findByName(String nombre){
        return usuarioDAO.findByName(nombre);
    }
    public List<Usuario> findByDNI(String dni){
        return usuarioDAO.findByDNI(dni);
    }
    public List<Usuario> findByRole(Rol rol){
        return usuarioDAO.findByRole(rol);
    }
    public List<Usuario> findByState(String estado){
        return usuarioDAO.findByState(estado);
    }
    
    public boolean downUser(String estado,int id){
        return usuarioDAO.downUser(estado, id);
    }
    
    public boolean updateWhithoutHash(Usuario u){
        return usuarioDAO.updateWhithoutHash(u);
    }
    public boolean updateHash(Usuario u){
        return usuarioDAO.updateHash(u);
    }
    
    
    public List<Rol> loadRole(){
        return rolDAO.loadData();
    }
}
