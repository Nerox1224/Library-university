package ConnectionSql;

import Modelo.Clases.Reporte;
import java.sql.ResultSetMetaData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaDAO {
   public Reporte reportUser(boolean filter,String state,String rol){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       boolean fState = false;
       boolean fRol = false;
       String sql = "select u.IdUsuario as Id,u.Estado,p.DNI,p.Nombre, p.Correo, p.Celular, r.Rol,r.NivelAutoridad as 'Nivel de autoridad' from usuario u "
               + "join persona p on u.IdPersona = p.IdPersona "
               + "join rol r on r.IdRol = u.IdRol where 1 = 1 ";
       if(filter){
           if(!state.isBlank()){
               sql += "and u.Estado = ? ";
               fState = true;
           }
           if(!rol.isBlank()){
               sql += "and r.Rol = ? ";
               fRol = true;
           }
       }
       
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(fState && !fRol)
               ps.setString(1, state);
           else if (!fState && fRol)
               ps.setString(1, rol);
           else if(fState && fRol){
               ps.setString(1, state);
               ps.setString(2, rol);
           }
           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }   
   }
   
   public Reporte reportClient(boolean filter,String access){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       boolean fAccess = false;
       String sql = "select c.IdCliente as Id, c.Acceso, p.DNI, p.Nombre,p.Correo,p.Celular from cliente c "
               + "join persona p on c.IdPersona = p.IdPersona where 1 = 1 ";
       if(filter){
           if(!access.isBlank()){
               sql += "and c.Acceso = ? ";
               fAccess = true;
           }
       }
       
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(fAccess)
               ps.setString(1, access);
           
           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }   
   }
   
   public Reporte reportAutor(){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       String sql = "select a.IdAutor Id,a.autor Autor ,a.FechaNacimiento as 'Fecha de nacimiento' from autor a";
       
       try(Connection con = ConnectionDB.getConexion();
           Statement st = con.createStatement();){
           ResultSet rs = st.executeQuery(sql);
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }   
   }
   public Reporte reportGenre(){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       String sql = "select g.IdGenero Id, g.genero 'Género' from genero g;";
       
       try(Connection con = ConnectionDB.getConexion();
           Statement st = con.createStatement();){
           ResultSet rs = st.executeQuery(sql);
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }   
   }
   public Reporte reportEditorial(){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       String sql = "select e.IdEditorial Id, e.Codigo 'Código', e.Nombre, e.FechaFundacion 'Fecha de fundación' from editorial e;";
       
       try(Connection con = ConnectionDB.getConexion();
           Statement st = con.createStatement();){
           ResultSet rs = st.executeQuery(sql);
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }   
   }
   
   public Reporte reportBook(boolean filter,String genre, String autor){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       boolean f_genre = false;
       boolean f_autor = false;
       
       String sql = "select l.IdLibro Id, l.Codigo 'Código de Libro',l.Titulo,e.Nombre 'Editorial'"
               + ",e.Codigo 'Código de Editorial' from libro l "
               + "join editorial e on l.IdEditorial = e.IdEditorial "
               + "where 1 = 1 ";
       if(filter){
           if(!autor.isEmpty()){
               sql += "and exists "
                       + "(select la.IdLibro from libroautor la "
                       + "join autor a on la.IdAutor = a.IdAutor "
                       + "where la.IdLibro = l.IdLibro and a.Autor like ?) ";
               f_autor = true;
           }
           if(!genre.isEmpty()){   
               sql += "and exists "
                       + "(select lg.IdLibro from librogenero lg "
                       + "join genero g on lg.IdGenero = g.IdGenero where lg.IdLibro = l.IdLibro and g.Genero like ?) ";
               f_genre = true;
           }
        }
        
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(f_autor && !f_genre)
               ps.setString(1, '%' + autor + '%');
           else if(!f_autor && f_genre)
                   ps.setString(1, '%' + genre + '%');
           else if(f_autor && f_genre){
               ps.setString(1, '%' + autor + '%');
               ps.setString(2, '%' + genre + '%');
           }

           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       }
   }
   
   public Reporte reportBookCopy(boolean filter,String genre, String autor,boolean filterBook, int id){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       boolean f_genre = false;
       boolean f_autor = false;
       
       String sql = "select  lc.IdCopia Id, lc.numCopia 'Número de copia', l.Codigo 'Código', l.Titulo from librocopia lc "
               + "join libro l on lc.IdLibro = l.IdLibro "
               + "where 1 = 1 ";
       
       if(filterBook)
           sql += "and l.IdLibro = ?";
       else if(filter){
           if(!autor.isEmpty()){
               sql += "and exists "
                       + "(select la.IdLibro from libroautor la "
                       + "join autor a on la.IdAutor = a.IdAutor "
                       + "where la.IdLibro = l.IdLibro and a.autor like ?) ";
               f_autor = true;
           }
           if(!genre.isEmpty()){   
               sql += "and exists "
                       + "(select lg.IdLibro from librogenero lg "
                       + "join genero g on lg.IdGenero = g.IdGenero "
                       + "where lg.IdLibro = l.IdLibro and g.genero like ?) ";
               f_genre = true;
           }
        }
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(filterBook)
               ps.setInt(1, id);
           else{ 
               if(f_autor && !f_genre)
                   ps.setString(1, '%' + autor + '%');
               else if(!f_autor && f_genre)
                   ps.setString(1, '%' + genre + '%');
               else if(f_autor && f_genre){
                   ps.setString(1, '%' + autor + '%');
                   ps.setString(2, '%' + genre + '%');
                }
           }

           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           throw new RuntimeException(e);
       } 
   }
   
   public Reporte reportLoan(boolean filter,String DNI,String moraState,Date date){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       int index = 1;
       boolean fDNI = false;
       boolean fMora = false;
       boolean fDate = false;
       String sql = "select p.IdPrestamo Id,p.FechaPrestamo 'Fecha de prestamo',p.FechaLimite 'Fecha limite',p.FechaDevuelto 'Fecha de devolución',p.Mora,p.EstadoMora 'Estado de Mora',pe.DNI 'DNI cliente',pe.Nombre 'Nombre cliente', pe_u.DNI 'DNI usuario', pe_u.Nombre as 'Nombre usuario' from prestamos p "
               + "join cliente c on p.IdCliente = c.IdCliente " 
               + "join persona pe on c.IdPersona = pe.IdPersona " 
               + "join usuario u on p.IdUsuario = u.IdUsuario " 
               + "join persona pe_u on u.IdPersona = pe_u.IdPersona "
               + "where 1 = 1 ";
       if(filter){
           if(!DNI.isBlank()){
               sql += "and pe.DNI like ? ";
               fDNI = true;
           }
           if(!moraState.isBlank()){
               sql += "and p.EstadoMora = ? ";
               fMora = true;
           }
           if(date != null){
               sql += "and p.FechaPrestamo = ? ";
               fDate = true;
           }  
       }
       
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(fDNI){
               ps.setString(index, '%' + DNI + '%');
               index++;
           }
           if(fMora){
               ps.setString(index, moraState);
               index++;
           }
           if(fDate)
               ps.setDate(index, date);
           
           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           System.err.println(e);
           throw new RuntimeException(e);
       }   
   }
   
   public Reporte reportLoanDetail(boolean filterIndex,int index){
       List<String> encabezados = new ArrayList<>();
       List<String> data = new ArrayList<>();
       String sql = "select lc.IdCopia Id,concat(l.Codigo,'-',lc.numCopia) as 'Código', l.Titulo, e.Nombre 'Editorial' from informacionprestamo ip "
               + "join librocopia lc on ip.IdCopia = lc.IdCopia " 
               + "join libro l on lc.IdLibro = l.IdLibro " 
               + "join editorial e on l.IdEditorial = e.IdEditorial "
               + "where 1 = 1 ";
       if(filterIndex)
           sql += "and p.IdPrestamo = ? ";
       
       try(Connection con = ConnectionDB.getConexion();
           PreparedStatement ps = con.prepareStatement(sql);){
           if(filterIndex)
               ps.setInt(1, index);
           
           ResultSet rs = ps.executeQuery();
           ResultSetMetaData meta = rs.getMetaData();
           int columnas = meta.getColumnCount();
           
           for (int i = 1; i <= columnas; i++)
               encabezados.add(meta.getColumnLabel(i));

           while (rs.next()) 
               for (int i = 1; i <= columnas; i++)
                   data.add(rs.getString(i));
           
           return new Reporte(columnas, encabezados, data);
       }catch(SQLException e){
           System.err.println(e);
           throw new RuntimeException(e);
       }   
   }
}