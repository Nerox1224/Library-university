package ConnectionSql;

import Modelo.Clases.Editorial;
import Modelo.Clases.LibroCopia;
import Modelo.Clases.Prestamo;
import Modelo.ClasesInterfases.I_ClassDAO;
import Principal.UserLogin;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO implements I_ClassDAO<Prestamo>{
    
    @Override
    public List<Prestamo> loadData(){
        List<Prestamo> data = new ArrayList<>();
        String sql = "select p.IdPrestamo,p.FechaPrestamo,p.FechaLimite,p.FechaDevuelto,p.Mora,p.EstadoMora,pe.DNI,pe.Nombre,c.IdCliente from prestamos p "
                + "join cliente c on p.IdCliente = c.IdCliente "
                + "join persona pe on c.IdPersona = pe.IdPersona;";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Prestamo p = new Prestamo(rs.getInt("IdPrestamo"),rs.getInt("IdCliente"), rs.getDate("FechaPrestamo"), rs.getDate("FechaLimite"), rs.getDate("FechaDevuelto"), 
                        rs.getBigDecimal("Mora"), rs.getString("EstadoMora"), rs.getString("DNI"), rs.getString("Nombre"));
                data.add(p);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return data;
    }
    
    public List<LibroCopia> loanDetail(int id_loan){
        List<LibroCopia> data = new ArrayList<>();
        String sql = "select lc.IdCopia,concat(l.Codigo,'-',lc.numCopia) as codigo, l.Titulo, e.Nombre from informacionprestamo ip "
                + "join librocopia lc on ip.IdCopia = lc.IdCopia "
                + "join libro l on lc.IdLibro = l.IdLibro "
                + "join editorial e on l.IdEditorial = e.IdEditorial "
                + "where ip.IdPrestamo = ?";
        try(Connection con = ConnectionDB.getConexion()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id_loan);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Editorial e = new Editorial(-1, "", rs.getString("Nombre"), null);
                LibroCopia c = new LibroCopia(rs.getInt("IdCopia"), rs.getString("codigo"), rs.getString("Titulo"), e, "");
                data.add(c);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return data;
    }
    
    public List<Prestamo> findByDNI(String dni){
        List<Prestamo> data = new ArrayList<>();
        String sql = "select p.IdPrestamo,p.FechaPrestamo,p.FechaLimite,p.FechaDevuelto,p.Mora,p.EstadoMora,pe.DNI,pe.Nombre, c.IdCliente from prestamos p "
                + "join cliente c on p.IdCliente = c.IdCliente "
                + "join persona pe on c.IdPersona = pe.IdPersona "
                + "where pe.DNI like ?;";
        try(Connection con = ConnectionDB.getConexion()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%"+dni+"%");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Prestamo p = new Prestamo(rs.getInt("IdPrestamo"),rs.getInt("IdCliente"), rs.getDate("FechaPrestamo"), rs.getDate("FechaLimite"), rs.getDate("FechaDevuelto"), 
                        rs.getBigDecimal("Mora"), rs.getString("EstadoMora"), rs.getString("DNI"), rs.getString("Nombre"));
                data.add(p);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return data;
    }
    
    public boolean loan (List<LibroCopia> libs ,int id_client){
        String sql = "insert into prestamos (FechaLimite, IdUsuario, IdCliente) values (DATE_ADD(CURDATE(), INTERVAL 7 DAY), ?, ?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1, UserLogin.user.getIdU());
            ps.setInt(2, id_client);
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    for(var i : libs)
                        loanBooks(idGenerado, i.getId(),con);
                    return true;
                }
            }
            return false;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }    
    
    private void loanBooks(int id_loan, int id_book, Connection con){
        String sql = "insert into informacionprestamo (IdCopia, IdPrestamo) values (?,?)";
        String update = "update librocopia set Estado = 'Prestado' where IdCopia = ?";
        try(    PreparedStatement ps = con.prepareStatement(sql);
                PreparedStatement ps_update = con.prepareStatement(update)){
            ps.setInt(1, id_book);
            ps.setInt(2, id_loan);
            ps.executeUpdate();
            
            ps_update.setInt(1, id_book);
            ps_update.executeUpdate();
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    private void returnBooks(int id, Connection con){
        String sql = "update librocopia set Estado = 'Disponible' where IdCopia = ?";
        try(    PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public boolean deleteLoan(int id,List<LibroCopia> list){
        String sql = "delete from prestamos WHERE IdPrestamo = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            int numRwo = ps.executeUpdate();
            if(numRwo > 0){
                for(var i : list)
                    returnBooks(i.getId(), con);
                return true;
            }
            return false;
        }
        catch(SQLException e){
            return false;
        }
    }
    
    public boolean returnLoan(int idPrestamo, int idCliente, List<LibroCopia> list){
        String sql = "call returnLoan(?,?);";
        try(    Connection con = ConnectionDB.getConexion();
                CallableStatement cs = con.prepareCall(sql)){
            cs.setInt(1, idPrestamo);
            cs.setInt(2, idCliente);
            cs.execute();
            for(var i : list)
                returnBooks(i.getId(), con);
            return true;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public boolean Pay(int idPrestamo, int idCliente){
        String sql_c = "update cliente c set c.Acceso = 'Disponible' where c.IdCliente = ?;";
        String sql_p = "update prestamos p set p.EstadoMora = 'Pagado' where p.IdPrestamo = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement psc = con.prepareStatement(sql_c);
                PreparedStatement psp = con.prepareStatement(sql_p)){
            psc.setInt(1, idCliente);
            psp.setInt(1, idPrestamo);
            
            psc.executeUpdate();
            psp.executeUpdate();
            
            return true;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean register(Prestamo obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}