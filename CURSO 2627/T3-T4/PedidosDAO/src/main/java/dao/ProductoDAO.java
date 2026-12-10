package dao;

import database.DBConnector;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductoDAO {

    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    public boolean insertar(Producto producto)
    {
        String query = String.format("INSERT INTO %s (%s, %s, %s) VALUES (?,?,?)",
                "productos", "nombre", "cantidad", "idCliente");
        try (Connection connection = DBConnector.getConnection()){
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,producto.getNombre());
            preparedStatement.setInt(2,producto.getCantidad());
            preparedStatement.setInt(3,producto.getIdCliente());
            preparedStatement.execute();
            return true;
        } catch (SQLException e){
            System.out.println("Error en la quiery");
        }
        return false;
    }

    public ArrayList<Producto> getAll(){
        ArrayList<Producto> lista = new ArrayList<>();
        try (Connection connection = DBConnector.getConnection()){
            preparedStatement = connection.prepareStatement("SELECT * FROM productos");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){

                int id = resultSet.getInt("id");
                int cantidad = resultSet.getInt("cantidad");
                int idCliente = resultSet.getInt("idCliente");
                String  nombre = resultSet.getString("nombre");
                lista.add(new Producto(id, nombre,cantidad,idCliente));

            }
        } catch (SQLException e) {
            System.out.println("Fallo de ejecucion");
        }

        return lista;
    }
}
