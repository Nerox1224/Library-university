package ConnectionSql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    
    protected static final String url = "jdbc:mysql://localhost:3306/librarydatabase?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    protected static final String user = "root";
    protected static final String password = "";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(url, user, password);
    }
}
