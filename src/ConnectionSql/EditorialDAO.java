package ConnectionSql;

import Modelo.Clases.Editorial;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EditorialDAO implements I_ClassDAO<Editorial>{

    @Override
    public boolean register(Editorial editorial) {
        String sql = "insert into editorial (Codigo,Nombre,FechaFundacion) values (?,?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, editorial.getCodigo());
            ps.setString(2, editorial.getNombre());
            ps.setDate(3, editorial.getFechaFundacion());
            
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    editorial.setId(idGenerado);
                }
                return true;
            }
            return false;
        }
        catch(SQLException e){
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "delete from editorial where IdEditorial = ?";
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
    public List<Editorial> loadData(){
        ArrayList<Editorial> lista = new ArrayList<>();
        String sql = "select  * from editorial";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Editorial a = new Editorial(rs.getInt("IdEditorial"),rs.getString("Codigo"), rs.getString("Nombre"),rs.getDate("FechaFundacion"));
                lista.add(a);
            }
            
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    public boolean update(Editorial editorial){
        String sql = "UPDATE editorial SET Codigo = ?, Nombre = ?, FechaFundacion = ? WHERE IdEditorial = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, editorial.getCodigo());
            ps.setString(2, editorial.getNombre());
            ps.setDate(3, editorial.getFechaFundacion());
            ps.setInt(4,editorial.getId());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public List<Editorial> findByName(String nombre){
        List<Editorial> lista = new ArrayList<>();

        String sql = "  select * from editorial where Nombre like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"),rs.getString("Codigo"),rs.getString("Nombre"),rs.getDate("FechaFundacion"));
                lista.add(e);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Editorial> findByCode(String codigo){

        List<Editorial> lista = new ArrayList<>();

        String sql = "  select * from editorial where Codigo like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + codigo + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"),rs.getString("Codigo"),rs.getString("Nombre"),rs.getDate("FechaFundacion"));
                lista.add(e);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Editorial> findByDate(java.sql.Date fecha){

        List<Editorial> lista = new ArrayList<>();

        String sql = "  select * from editorial where FechaFundacion = ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setDate(1, fecha);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"),rs.getString("Codigo"),rs.getString("Nombre"),rs.getDate("FechaFundacion"));
                lista.add(e);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
}
