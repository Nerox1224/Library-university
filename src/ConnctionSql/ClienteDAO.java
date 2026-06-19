package ConnctionSql;

import Modelo.Clases.Cliente;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements I_ClassDAO<Cliente>{
    @Override
    public boolean register(Cliente cliente){
        if(!registerPersona(cliente)) return false;
        String sql = "insert into cliente (Acceso,IdPersona) values (?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, cliente.getAcceso());
            ps.setInt(2, cliente.getId());
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    cliente.setId(idGenerado);
                }
                return true;
            }
            return false;
        }
        catch(SQLException e){
            throw new RuntimeException("Error al resgistar Cliente",e);
        }
    }
    private boolean registerPersona(Cliente user){
        String sql = "insert into persona (DNI,Nombre,Apellido,Correo,Celular) values (?,?,?,?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, user.getDNI());
            ps.setString(2, user.getNombre());
            ps.setString(3, user.getApellido());
            ps.setString(4, user.getCorreo());
            ps.setString(5, user.getCelular());
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    user.setId(idGenerado);
                }
                return true;
            }
            return false;
        }
        catch(SQLException e){
            throw new RuntimeException("Error al resgistar autor",e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "delete from persona where IdPersona = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            int numRwo = ps.executeUpdate();
            return numRwo > 0;
        }
        catch(SQLException e){
            return false;
        }
    }

    @Override
    public List<Cliente> loadData() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "select p.*, c.IdCliente,c.Acceso from persona p join cliente c on p.IdPersona = c.IdPersona;";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Cliente c = new Cliente(rs.getString("Acceso"),rs.getInt("IdCliente"),rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"),
                        rs.getString("Apellido"),rs.getString("Correo"), rs.getString("Celular"));
                lista.add(c);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    public List<Cliente> findByName(String nombre){
        List<Cliente> lista = new ArrayList<>();
        String sql = "select p.*, c.IdCliente,c.Acceso from persona p join cliente c on p.IdPersona = c.IdPersona "
                + "where p.Nombre like ? or p.Apellido like ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, "%"+nombre+"%");
            ps.setString(2, "%"+nombre+"%");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                Cliente c = new Cliente(rs.getString("Acceso"),rs.getInt("IdCliente"),rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"),
                        rs.getString("Apellido"),rs.getString("Correo"), rs.getString("Celular"));
                lista.add(c);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Cliente> findByDNI(String dni){
        List<Cliente> lista = new ArrayList<>();
        String sql = "select p.*, c.IdCliente,c.Acceso from persona p join cliente c on p.IdPersona = c.IdPersona "
                + "where p.DNI like ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, "%"+dni+"%");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Cliente c = new Cliente(rs.getString("Acceso"),rs.getInt("IdCliente"),rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"),
                        rs.getString("Apellido"),rs.getString("Correo"), rs.getString("Celular"));
                lista.add(c);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Cliente> finByState(String acceso){
        List<Cliente> lista = new ArrayList<>();
        String sql = "select p.*, c.IdCliente,c.Acceso from persona p join cliente c on p.IdPersona = c.IdPersona " +
            "where c.Acceso = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, acceso);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Cliente c = new Cliente(rs.getString("Estado"),rs.getInt("IdCliente"),rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"),
                        rs.getString("Apellido"),rs.getString("Correo"), rs.getString("Celular"));
                lista.add(c);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public Cliente findById(int id){
        Cliente c = null;
        String sql = "select p.*, c.IdCliente,c.Acceso from persona p join cliente c on p.IdPersona = c.IdPersona "
                + "having IdPersona = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                c = new Cliente(rs.getString("Acceso"),rs.getInt("IdCliente"),rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"),
                        rs.getString("Apellido"),rs.getString("Correo"), rs.getString("Celular"));
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return c;
    }
    
    public boolean grantAccess(int id){
        String sql = "UPDATE cliente SET Acceso = Activo WHERE IdCliente = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public boolean update(Cliente client){
        if(!updatePersona(client)) return false;
        String sql = "UPDATE cliente SET Acceso = ? WHERE IdCliente = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, client.getAcceso());
            ps.setInt(2,client.getIdC());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    private boolean updatePersona(Cliente cliente){
        String sql = "UPDATE persona SET DNI = ?, Nombre = ?, Apellido = ?, Correo = ?, Celular = ? WHERE IdPersona = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, cliente.getDNI());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getCelular());
            ps.setInt(6,cliente.getId());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
}
