package Servicios;

import ConnectionSql.RolDAO;
import Modelo.Clases.Rol;
import java.util.List;

public class RolService {
    private final RolDAO rolDAO = new RolDAO();
    
    public List<Rol> loadData(){
        return rolDAO.loadData();
    }
    
    public boolean register(Rol r){
        return rolDAO.register(r);
    }
    
    public boolean delete(int id){
        return rolDAO.delete(id);
    }
    
    public boolean update(Rol r){
        return rolDAO.update(r);
    }
}
