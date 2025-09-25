package run;

import util.Conexion;
import java.sql.SQLException;
import java.sql.Connection;

public class Main {
    public static void main(String[] args)  throws SQLException{
        Connection conn = null;
        conn = Conexion.getConn();
        if (conn != null){
            System.out.println("Conectado");
        }
        else{
            System.out.println("No conectado");
        }
    }
}
