package ConnectionSql;

import Modelo.Clases.Rol;
import Modelo.Clases.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {
    public Usuario validate(String dni,String hash){
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona "
                + "join rol r on r.IdRol = u.IdRol where p.DNI = ? and u.PasswordHash = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, dni);
            ps.setString(2, hash);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                return u;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
