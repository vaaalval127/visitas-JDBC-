package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private final static  String URL="jdbc:postgresql://localhost:5432/visitas";
    private final static  String USERNAME="postgres";
    private final static  String PASSWORD="123456789";

    public static Connection getConn() throws SQLException{
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
