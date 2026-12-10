package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if(connection == null || connection.isClosed()){
            createConnection();
        }
        return connection;
    }

    private static void createConnection() throws SQLException {
       connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/pedidos_unir",
               System.getenv("DB_USER"),System.getenv("DB_PASS"));
    }

}
