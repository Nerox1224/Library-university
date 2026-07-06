package Servicios;

import ConnectionSql.LibroDAO;
import Modelo.Clases.Libro;
import Modelo.Clases.LibroCopia;
import java.util.List;

public class LibroService {
    private final LibroDAO libroDAO = new LibroDAO();
    
    public List<Libro> loadData(){
        return libroDAO.loadData();
    }
    
    public List<LibroCopia> loadCopy(int id){
        return libroDAO.loadCopy(id);
    }
    public List<LibroCopia> loadCopy(){
        return libroDAO.loadCopy();
    }
    
    public boolean registrar(Libro libro){
        return libroDAO.register(libro);
    }
    
    public boolean delete(int id){
        return libroDAO.delete(id);
    }
    public boolean deleteCopy(int id){
        return libroDAO.deleteCopy(id);
    }

    
    public List<Libro> find(int op,String busq){
        return switch (op) {
            case 0 -> libroDAO.findByCode(busq);
            case 1 -> libroDAO.findByTitle(busq);
            case 2 -> libroDAO.findByAutor(busq);
            case 3 -> libroDAO.findByGenre(busq);
            case 4 -> libroDAO.findByEditorial(busq);
            default -> throw new AssertionError();
        };
    }
     public List<LibroCopia> findCopyByCode(String codigo){
         return libroDAO.findCopyByCode(codigo);
     }
    
    public Libro details(int id){
        return libroDAO.details(id);
    }
    
    public boolean registerCopy(int id, int numCopias){
        return libroDAO.registerCopy(id, numCopias);
    }
}
