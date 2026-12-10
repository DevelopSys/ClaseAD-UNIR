package controller;

import dao.ClienteDAO;
import dao.ProductoDAO;
import model.Cliente;
import model.Producto;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

// toda la logica de la aplicacion
public class Tienda {

    private ClienteDAO clienteDAO;
    private ProductoDAO productoDAO;

    private Scanner scanner;

    public Tienda(){
        clienteDAO = new ClienteDAO();
        productoDAO = new ProductoDAO();
        scanner =  new Scanner(System.in);
    }

    public void exportarPedidos(){
        List<Producto> lista = productoDAO.getAll();
        // no hago la exportacion
        if (!lista.isEmpty()){
            lista.forEach(Producto::mostraDatos);
        } else {
            System.out.println("No hay productos en la lista");
        }
    }

    // registrar un pedidio
        // que existe el cliente que me indicas en el pedido
            // insertar

    public void registrarPedido(Producto producto, String mail){
        // busca el cliente
        int id = clienteDAO.getByMail(mail);
        if(id!=-1){
            // asocia producto con cliente
            producto.setIdCliente(id);
            // inserta producto
            productoDAO.insertar(producto);
            System.out.println("Producto asociado correctamente");
            return;
        }
        System.out.println("No se ha podido encontrar el id, mail incorrecto");
        System.out.println("Indica un mail correcto");
        String nuevoMail = scanner.next();
        registrarPedido(producto,nuevoMail);
    }

    // registrar un cliente
        // existe este mail
            // pide un mail nuevo y lo insertas
    public void registrarCliente(Cliente cliente){
        // existe ese correo?
            // no -> lo insertas
            // si -> pode otro correo
        try {
            clienteDAO.insertar(cliente);
            System.out.println("cliente insertado correctamente");
        } catch (SQLException e) {
            System.out.println("Error en la insercion del cliente");
            System.out.println("indica un nuevo correo");
            String correoNuevo = scanner.next();
            cliente.setMail(correoNuevo);
            registrarCliente(cliente);
        }
    }

    // obtener todos los productos

    // obtener todos los productos con un precio

    // exportar todos los productos a un CSV

    // importar productos de un CSV
}
