package org.example.pedidosfx.dao;

import lombok.Data;
import org.example.pedidosfx.database.DBConnector;
import org.example.pedidosfx.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    public Cliente getLogin(String mail, String pass) {

        String query = String.format("SELECT * FROM %s WHERE %s=? AND %s=?", "clientes", "mail", "pass");
        try (Connection connection = DBConnector.getConnection()) {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, mail);
            preparedStatement.setString(2, pass);
            resultSet = preparedStatement.executeQuery();
            System.out.println(query);
            while (resultSet.next()) {
                System.out.println("resultado");
                Long id = resultSet.getLong("id");
                String name = resultSet.getString("nombre");
                String mailStr = resultSet.getString("mail");
                String passStr = resultSet.getString("pass");
                return new Cliente(id, name, mailStr, passStr);
            }
        } catch (SQLException e) {
            System.out.println("Error en la query");
            System.out.println(e.getMessage());
        }

        return null;
    }
    public List<Cliente> getAll(){
        List<Cliente> list = new ArrayList<>();
        try(Connection connection = DBConnector.getConnection()){
            preparedStatement = connection.prepareStatement("SELECT * FROM clientes");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                String name = resultSet.getString("nombre");
                String mail = resultSet.getString("mail");
                Long id =   resultSet.getLong("id");
                String pass = resultSet.getString("pass");
                list.add(new Cliente(id, name, mail, pass));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    public boolean removeById(Long id){
        try (Connection connection = DBConnector.getConnection()){
            String query = "DELETE FROM clientes WHERE id=?";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setLong(1,id);
            return preparedStatement.execute();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean add(Cliente cliente) throws SQLException {
        try (Connection connection = DBConnector.getConnection()){
            String query = "INSERT INTO clientes (nombre, mail, pass) VALUES (?,?,?)";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,cliente.getName());
            preparedStatement.setString(2,cliente.getMail());
            preparedStatement.setString(3,cliente.getPass());
            return preparedStatement.execute();
        }
    }
}
