package ConnectionSql;

import Modelo.Clases.Genero;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GeneroDAO implements I_ClassDAO<Genero> {

    @Override
    public boolean register(Genero genero) {
        String sql = "insert into genero (genero) values (?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, genero.getGenero());
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    genero.setId(idGenerado);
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
        String sql = "delete from genero where IdGenero = ?";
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
    public ArrayList<Genero> loadData(){
        ArrayList<Genero> lista = new ArrayList<>();
        String sql = "select  * from genero";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Genero a = new Genero(rs.getInt("IdGenero"), rs.getString("genero"));
                lista.add(a);
            }
            
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    public List<Genero> findByName(String nombre){

        List<Genero> lista = new ArrayList<>();

        String sql = "  select * from genero where genero like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Genero a = new Genero(rs.getInt("IdGenero"),rs.getString("genero"));
                lista.add(a);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    return lista;
    }
}
