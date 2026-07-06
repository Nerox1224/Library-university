package Servicios;

import ConnectionSql.AutorDAO;
import Modelo.Clases.Autor;
import java.util.List;

public class AutorService {
    private final AutorDAO autorDAO = new AutorDAO();
    
    public List<Autor> loadData(){
        return autorDAO.loadData();
    }
    
    public boolean register(Autor a){
        return autorDAO.register(a);
    }
    public boolean delete(int id){
        return autorDAO.delete(id);
    }
    
    //Formas de busqueda
    public List<Autor> findByName(String nombre){
        return autorDAO.findByName(nombre);
    }
    public List<Autor> findByDate(java.sql.Date fecha){
        return autorDAO.findByDate(fecha);
    }
}
