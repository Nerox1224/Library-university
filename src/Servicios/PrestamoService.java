package Servicios;

import ConnectionSql.PrestamoDAO;
import Modelo.Clases.LibroCopia;
import Modelo.Clases.Prestamo;
import java.util.List;

public class PrestamoService {
    private final PrestamoDAO prestamoDAO = new PrestamoDAO();
    
    public List<Prestamo> loadData(){
        return prestamoDAO.loadData();
    
    }
    public List<LibroCopia> loanDetail(int id_loan){
        return prestamoDAO.loanDetail(id_loan);
    }
    
    public List<Prestamo> findByDNI(String dni){
        return prestamoDAO.findByDNI(dni);
    }
    
    public boolean deleteLoan(int id,List<LibroCopia> list){
        return prestamoDAO.deleteLoan(id,list);
    }
    
    public boolean loan (List<LibroCopia> libs ,int id_client){
        return prestamoDAO.loan(libs, id_client);
    }
    
    public boolean returnLoan(int idPrestamo, int idCliente, List<LibroCopia> list){
        return prestamoDAO.returnLoan(idPrestamo, idCliente, list);
    }
    
    public boolean Pay(int idPrestamo, int idCliente){
        return prestamoDAO.Pay(idPrestamo, idCliente);
    }
}
