package dao;

import database.DBConnector;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {

    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public boolean insertar(Cliente cliente) throws SQLException {

        try (Connection connection = DBConnector.getConnection()) {
            String query = String.format("INSERT INTO %s (%s, %s) VALUES (?,?)", "clientes", "nombre", "mail");
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, cliente.getNombre());
            preparedStatement.setString(2, cliente.getMail());
            preparedStatement.execute();
            return true;
            // connection.close();
        }

    }

    public int getByMail(String mail) {
        try (Connection connection = DBConnector.getConnection()) {
            String query = String.format("SELECT %s FROM %s WHERE %s=?",
                    "id", "clientes", "mail");
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, mail);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                return id;
            }


        } catch (SQLException e) {
            System.out.println("Fallo en la base de datos");
        }

        return -1;
    }
}
