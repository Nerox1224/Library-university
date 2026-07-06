package ConnectionSql;

import Modelo.Clases.Autor;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO implements I_ClassDAO<Autor>{
    @Override
    public List<Autor> loadData(){
        List<Autor> lista = new ArrayList<>();
        String sql = "select  * from autor";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Autor a = new Autor(rs.getInt("IdAutor"), rs.getString("autor"),rs.getDate("FechaNacimiento"));
                lista.add(a);
            }
            
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    @Override
    public boolean register(Autor autor){
        String sql = "insert into autor (autor,FechaNacimiento) values (?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, autor.getNombre());
            ps.setDate(2, autor.getFecha());
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    autor.setId(idGenerado);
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
    public boolean delete(int id){
        String sql = "delete from autor where IdAutor = ?";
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
    
    public List<Autor> findByName(String nombre){

        List<Autor> lista = new ArrayList<>();

        String sql = "  select * from autor where autor like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Autor a = new Autor(rs.getInt("IdAutor"),rs.getString("autor"),rs.getDate("FechaNacimiento"));
                lista.add(a);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    return lista;
    }
    public List<Autor> findByDate(java.sql.Date fecha){

        List<Autor> lista = new ArrayList<>();

        String sql = "  select * from autor where FechaNacimiento = ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setDate(1, fecha);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Autor a = new Autor(rs.getInt("IdAutor"),rs.getString("autor"),rs.getDate("FechaNacimiento"));
                lista.add(a);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    return lista;
    }
}
