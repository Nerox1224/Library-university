package ConnctionSql;

import Modelo.Clases.Rol;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class RolDAO implements I_ClassDAO<Rol>{

    @Override
    public boolean register(Rol rol) {
        String sql = "insert into rol (rol,NivelAutoridad) values (?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, rol.getRol());
            ps.setInt(2, rol.getNivelAutoridad());
            int numRwo = ps.executeUpdate();
            return numRwo > 0;
        }
        catch(SQLException e){
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "delete from rol where IdRol = ?";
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
    public ArrayList<Rol> loadData(){
        ArrayList<Rol> lista = new ArrayList<>();
        String sql = "select  * from rol";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Rol a = new Rol(rs.getInt("IdRol"), rs.getString("rol"),rs.getInt("NivelAutoridad"));
                lista.add(a);
            }
            
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    public boolean update(Rol rol){
        String sql = "update rol r set r.rol = ? where r.IdRol = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, rol.getRol());
            ps.setInt(2, rol.getId());
            int numRwo = ps.executeUpdate();
            return numRwo > 0;
        }
        catch(SQLException e){
            return false;
        }
    }
}
