package org.example.pedidosfx.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {

    private static Connection connection;

    public static  Connection getConnection(){

        try {
            if(connection == null || connection.isClosed()){
                createConnection();
            }
        } catch (SQLException e) {
            System.out.println("Fallo en la base de datos");
        }
        return connection;
    }

    private static void createConnection() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pedidos_unir", "root", "root");
        } catch (SQLException e) {
            System.out.println("Fallo en el driver");
        }
    }

}
