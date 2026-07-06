package Servicios;

import ConnectionSql.GeneroDAO;
import java.util.List;
import Modelo.Clases.Genero;

public class GeneroService {
    private final GeneroDAO generoDAO = new GeneroDAO();
    
    public List<Genero> loadData(){
        return generoDAO.loadData();
    }
    public List<Genero> find(String nombre){
        return generoDAO.findByName(nombre);
    }
    
    public boolean register(Genero genero){
        return generoDAO.register(genero);
    }
    
    public boolean delete(int id){
        return generoDAO.delete(id);
    }
}
