package ConnectionSql;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;

public class MoraDAO {
    public Object[] loadMora(){
        String sql = "select * from pagomora";
        try(    Connection con = ConnectionDB.getConexion();
                Statement st = con.createStatement()){
            ResultSet rs = st.executeQuery(sql);
            if(rs.next())
                return new Object[] {rs.getBigDecimal("Monto")};
            else
                return null;
        }
        catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    public boolean update(BigDecimal price){
        String sql = "update pagomora set Monto = ?";
        try(   Connection con =  ConnectionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setBigDecimal(1, price);
            ps.executeUpdate();
            return true;
        }
        catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
