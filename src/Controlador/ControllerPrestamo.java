package Controlador;

import Modelo.Clases.LibroCopia;
import Modelo.Clases.Prestamo;
import Servicios.PrestamoService;
import java.util.List;

public class ControllerPrestamo {
    private final PrestamoService service = new PrestamoService();
    
    public List<Prestamo> loadData(){
        return service.loadData();
    }
    
    public List<LibroCopia> loanDetail(int id_loan){
        return service.loanDetail(id_loan);
    }
    
    public List<Prestamo> findByDNI(String dni){
        return service.findByDNI(dni);
    }
    
    public boolean deleteLoan(int id,List<LibroCopia> list){
        return service.deleteLoan(id,list);
    }
    
    public Object loan(List<LibroCopia> libs, String id){
        if(id.isBlank())
            return "Debe seleccionar un cliente para realizar el prestamo.";
        if(libs.isEmpty())
            return "La lista de libros esta esta vacia";
        int id_ = Integer.parseInt(id);
        return service.loan(libs, id_)? true : "Error al realizar el prestamo";
    }
    
    public Object returnLoan(int idPrestamo, int idCliente, List<LibroCopia> list,Object state){
        String estado = state == null ? "" : state.toString();
        if(!estado.isBlank())
            return "El prestamo ya esta devuelto.";
        return service.returnLoan(idPrestamo, idCliente, list)? true : "Error al realizar devolución";
    }
    
    public boolean Pay(int idPrestamo, int idCliente){
        return service.Pay(idPrestamo, idCliente);
    }
}
