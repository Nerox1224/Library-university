package ConnectionSql;

import Modelo.Clases.Autor;
import Modelo.Clases.Editorial;
import Modelo.Clases.Genero;
import Modelo.Clases.Libro;
import Modelo.Clases.LibroCopia;
import Modelo.ClasesInterfases.I_ClassDAO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO implements I_ClassDAO<Libro>{

    @Override
    public boolean register(Libro libro) {
        String sql = "insert into libro (Codigo,Titulo,IdEditorial) values (?,?,?)";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, libro.getCodigo());
            ps.setString(2, libro.getTitulo());
            ps.setInt(3, libro.getEditorial().getId());
            int numRwo = ps.executeUpdate();
            if (numRwo > 0){
                ResultSet rs = ps.getGeneratedKeys();

                if(rs.next()){
                    int idGenerado = rs.getInt(1);
                    libro.setId(idGenerado);
                    for(var i : libro.getAutores())
                        RegistedAutorConnections(i, idGenerado,con);
                    for(var i : libro.getGeneros())
                        RegistedGenreConnections(i, idGenerado,con);
                    
                    return true;
                }
            }
            return false;
        }
        catch(SQLException e){
            return false;
        }
    }
    private void RegistedAutorConnections(Autor a, int id,Connection con){
        String sql = "insert into libroautor (IdLibro,IdAutor) values (?,?)";
        try(    PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.setInt(2, a.getId());
            ps.executeUpdate();
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    private void RegistedGenreConnections(Genero g, int id,Connection con){
        String sql = "insert into librogenero (IdLibro,IdGenero) values (?,?)";
        try(    PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.setInt(2, g.getId());
            ps.executeUpdate();
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "delete from libro where IdLibro = ?";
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
    public ArrayList<Libro> loadData(){
        ArrayList<Libro> lista = new ArrayList<>();
        String sql = "select  l.IdLibro, l.Codigo,l.Titulo,e.IdEditorial,"
                + "e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l "
                + "join editorial e on l.IdEditorial = e.IdEditorial";
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro a = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(a);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    private ArrayList<Autor> listarAutor(int id){
        ArrayList<Autor> list = new ArrayList<>();
        
        String sql = "select a.* from libroautor la join autor a on la.IdAutor = a.IdAutor WHERE la.IdLibro = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Autor a = new Autor(rs.getInt("IdAutor"), rs.getString("autor"), rs.getDate("FechaNacimiento"));
                list.add(a);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        
        return list;
    }
    private ArrayList<Genero> listarGenero(int id){
        ArrayList<Genero> list = new ArrayList<>();
        
        String sql = "select g.* from librogenero lg join genero g on lg.IdGenero = g.IdGenero WHERE lg.IdLibro = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Genero g = new Genero(rs.getInt("IdGenero"), rs.getString("genero"));
                list.add(g);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        
        return list;
    } 
    
    public Libro details(int id){
        Libro l = null;
       String sql = "select  l.IdLibro, l.Codigo,l.Titulo,e.IdEditorial,"
                + "e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l "
                + "join editorial e on l.IdEditorial = e.IdEditorial where l.IdLibro = ?";
        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                return l;
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return l;
    }
    
    public List<Libro> findByCode(String codigo){
        List<Libro> lista = new ArrayList<>();

        String sql = "select  l.IdLibro, l.Codigo,l.Titulo,e.IdEditorial,"
                + "e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l "
                + "join editorial e on l.IdEditorial = e.IdEditorial where l.Codigo like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + codigo + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(l);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Libro> findByTitle(String titulo){
        List<Libro> lista = new ArrayList<>();

        String sql = "select  l.IdLibro, l.Codigo,l.Titulo,e.IdEditorial,"
                + "e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l "
                + "join editorial e on l.IdEditorial = e.IdEditorial where l.Titulo like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + titulo + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(l);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Libro> findByEditorial(String nombre){
        List<Libro> lista = new ArrayList<>();

        String sql = "select  l.IdLibro, l.Codigo,l.Titulo,"
                + "e.IdEditorial, e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l "
                + "join editorial e on l.IdEditorial = e.IdEditorial where e.Nombre like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(l);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Libro> findByAutor(String autor){
        List<Libro> lista = new ArrayList<>();

        String sql = "select l.IdLibro, l.Codigo,l.Titulo, " +
                "e.IdEditorial,e.Nombre,e.Codigo as codigoEditorial,e.FechaFundacion from libro l " +
                "join editorial e on l.IdEditorial = e.IdEditorial " +
                "join libroautor la on la.IdLibro = l.IdLibro " +
                "join autor a on a.IdAutor = la.IdAutor where a.autor like ?";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + autor + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(l);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public List<Libro> findByGenre(String genero){
        List<Libro> lista = new ArrayList<>();

        String sql = "select  l.IdLibro, l.Codigo,l.Titulo, " +
                "e.IdEditorial,e.Nombre,e.Codigo, g.genero as codigoEditorial,e.FechaFundacion from libro l " +
                "join editorial e on l.IdEditorial = e.IdEditorial " +
                "join librogenero lg on lg.IdLibro = l.IdLibro " +
                "join genero g on g.IdGenero = lg.IdGenero where g.genero like ?";
        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + genero + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(rs.getInt("IdEditorial"), rs.getString("CodigoEditorial"), rs.getString("Nombre"), rs.getDate("FechaFundacion"));
                int idLib = rs.getInt("IdLibro");
                Libro l = new Libro(idLib, rs.getString("Codigo"),rs.getString("Titulo"),e,listarAutor(idLib),listarGenero(idLib));
                lista.add(l);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    
    
    // copias del libro
    
    public boolean registerCopy(int id,int numCopias){
        String sql = "call AddCopias(?,?);";
        try(    Connection con  =  ConnectionDB.getConexion();
                CallableStatement ps = con.prepareCall(sql)){
            ps.setInt(1, id);
            ps.setInt(2, numCopias);
            ps.execute();
            return true;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public List<LibroCopia> loadCopy(int id){
        List<LibroCopia> copias = new ArrayList<>();
        String sql = "select lc.IdCopia, concat(l.Codigo,'-',lc.numCopia) as codigo, l.Titulo, e.Nombre, lc.Estado from librocopia lc "
                + "join libro l on lc.IdLibro = l.IdLibro "
                + "join editorial e on e.IdEditorial = l.IdEditorial "
                + "where l.IdLibro = ?";
        try(    Connection con = ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Editorial e = new Editorial(-1, "", rs.getString("Nombre"), null);
                LibroCopia lc = new LibroCopia(rs.getInt("IdCopia"), rs.getString("codigo"),rs.getString("Titulo"), e, rs.getString("Estado"));
                copias.add(lc);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return copias;
    }
    public List<LibroCopia> loadCopy(){
        List<LibroCopia> copias = new ArrayList<>();
        String sql = "select lc.IdCopia, concat(l.Codigo,'-',lc.numCopia) as codigo, l.Titulo, e.Nombre, lc.Estado from librocopia lc "
                + "join libro l on lc.IdLibro = l.IdLibro "
                + "join editorial e on e.IdEditorial = l.IdEditorial";
        
        try(Connection con = ConnectionDB.getConexion()){
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                Editorial e = new Editorial(-1, "", rs.getString("Nombre"), null);
                LibroCopia lc = new LibroCopia(rs.getInt("IdCopia"), rs.getString("codigo"),rs.getString("Titulo"), e, rs.getString("Estado"));
                copias.add(lc);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return copias;
    }
    
    public boolean deleteCopy(int id){
        String sql = "delete from librocopia where IdCopia = ?";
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
    
    public List<LibroCopia> findCopyByCode(String codigo){
        List<LibroCopia> copias = new ArrayList<>();

        String sql = "select lc.IdCopia, concat(l.Codigo,'-',lc.numCopia) as codigo, l.Titulo, e.Nombre, lc.Estado from librocopia lc "
                + "join libro l on lc.IdLibro = l.IdLibro "
                + "join editorial e on e.IdEditorial = l.IdEditorial "
                + "where l.Codigo like ?;";

        try(
            Connection con = ConnectionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, "%" + codigo + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Editorial e = new Editorial(-1, "", rs.getString("Nombre"), null);
                LibroCopia lc = new LibroCopia(rs.getInt("IdCopia"), rs.getString("codigo"),rs.getString("Titulo"), e, rs.getString("Estado"));
                copias.add(lc);
            }
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
        return copias;
    }
}
