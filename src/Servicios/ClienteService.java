package Servicios;

import ConnectionSql.ClienteDAO;
import Modelo.Clases.Cliente;
import java.util.List;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    
    public List<Cliente> loaData(){
        return clienteDAO.loadData();
    }
    public boolean register(Cliente c){
        return clienteDAO.register(c);
    }
    
    public boolean delete(int id){
        return clienteDAO.delete(id);
    }
    
    public List<Cliente> findByName(String nombre){
        return clienteDAO.findByName(nombre);
    }
    public List<Cliente> findByDNI(String dni){
        return clienteDAO.findByDNI(dni);
    }
    public List<Cliente> findByState(String estado){
        return clienteDAO.finByState(estado);
    }
    
    public boolean update(Cliente c){
        return clienteDAO.update(c);
    }


    public boolean grantAccess(int id){
        return clienteDAO.grantAccess(id);
    }
    public Cliente findById(int id){
        return clienteDAO.findById(id);
    }
    
}
