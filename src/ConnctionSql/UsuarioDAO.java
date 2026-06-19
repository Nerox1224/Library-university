package ConnctionSql;

import Modelo.Clases.Rol;
import Modelo.Clases.Usuario;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class UsuarioDAO implements I_ClassDAO<Usuario>{

    @Override
    public List<Usuario> loadData(){
        List<Usuario> lista = new ArrayList<>();
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona join rol r on r.IdRol = u.IdRol;";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                lista.add(u);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    @Override
    public boolean register(Usuario user){
        if(!registerPersona(user)) return false;
        String sql = "insert into usuario (Estado,PasswordHash,IdPersona,IdRol) values (?,?,?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, user.getEstado());
            ps.setString(2, user.getPasswordHash());
            ps.setInt(3, user.getId());
            ps.setInt(4, user.getRol().getId());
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
            throw new RuntimeException("Error al resgistar Usuario",e);
        }
    }
    private boolean registerPersona(Usuario user){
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
    public boolean delete(int id){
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
    
    public List<Usuario> findByName(String nombre){
        List<Usuario> lista = new ArrayList<>();
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona"
                + " join rol r on r.IdRol = u.IdRol where p.Nombre like ? or p.Apellido like ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, "%"+nombre+"%");
            ps.setString(2, "%"+nombre+"%");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                lista.add(u);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Usuario> findByDNI(String dni){
        List<Usuario> lista = new ArrayList<>();
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona"
                + " join rol r on r.IdRol = u.IdRol where p.DNI like ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, "%"+dni+"%");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                lista.add(u);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Usuario> findByRole(Rol rol){
        List<Usuario> lista = new ArrayList<>();
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona " +
            "join rol r on r.IdRol = u.IdRol where u.IdRol = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setInt(1, rol.getId());
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                lista.add(u);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Usuario> findByState(String estado){
        List<Usuario> lista = new ArrayList<>();
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona " +
            "join rol r on r.IdRol = u.IdRol where u.Estado = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, estado);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                Usuario u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
                lista.add(u);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    
    
    public Usuario findById(int id){
        Usuario u = null;
        String sql = "select p.*,r.rol,r.NivelAutoridad,u.IdUsuario ,u.Estado from usuario u join persona p on u.IdPersona = p.IdPersona "
                + "join rol r on r.IdRol = u.IdRol having IdPersona = ?;";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                Rol r = new Rol(-1, rs.getString("rol"),rs.getInt("NivelAutoridad"));
                u = new Usuario(rs.getInt("IdPersona"), rs.getString("DNI"), rs.getString("Nombre"), rs.getString("Apellido"),
                        rs.getString("Correo"), rs.getString("Celular"),rs.getInt("IdUsuario"),r, rs.getString("Estado"), "");
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return u;
    }
    
    public boolean downUser(String estado,int id){
        String sql = "UPDATE usuario SET Estado = ? WHERE IdUsuario = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public boolean updateWhithoutHash(Usuario user){
        if(!updatePerson(user)) return false;
        String sql = "UPDATE usuario SET Estado = ?, IdRol = ? WHERE IdUsuario = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, user.getEstado());
            ps.setInt(2,user.getRol().getId());
            ps.setInt(3,user.getIdU());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public boolean updateHash(Usuario user){
        if(!updatePerson(user)) return false;
        String sql = "UPDATE usuario SET Estado = ?, PasswordHash = ?, IdRol = ? WHERE IdUsuario = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, user.getEstado());
            ps.setString(2, user.getPasswordHash());
            ps.setInt(3,user.getRol().getId());
            ps.setInt(4,user.getIdU());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
   
    private boolean updatePerson(Usuario user){
        String sql = "UPDATE persona SET DNI = ?, Nombre = ?, Apellido = ?, Correo = ?, Celular = ? WHERE IdPersona = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, user.getDNI());
            ps.setString(2, user.getNombre());
            ps.setString(3, user.getApellido());
            ps.setString(4, user.getCorreo());
            ps.setString(5, user.getCelular());
            ps.setInt(6,user.getId());
            
            int numRow = ps.executeUpdate();
            
            return numRow > 0;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}