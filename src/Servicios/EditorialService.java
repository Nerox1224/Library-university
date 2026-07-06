package Servicios;

import ConnectionSql.EditorialDAO;
import Modelo.Clases.Editorial;
import java.util.List;

public class EditorialService {
    private final EditorialDAO editorialDAO = new EditorialDAO();
    
    public List<Editorial> loadData(){
        return editorialDAO.loadData();
    }
    
    public boolean register(Editorial e){
        return editorialDAO.register(e);
    }
    
    public boolean delete(int id){
        return editorialDAO.delete(id);
    }
    
    public boolean update(Editorial e){
        return editorialDAO.update(e);
    }
 
    //Formas de busqueda
    public List<Editorial> findByName(String nombre){
        return editorialDAO.findByName(nombre);
    }
    
    public List<Editorial> findByDate(java.sql.Date fecha){
        return editorialDAO.findByDate(fecha);
    }
    
    public List<Editorial> findByCode(String codigoPlano){
        return editorialDAO.findByCode(codigoPlano);
    }
}
