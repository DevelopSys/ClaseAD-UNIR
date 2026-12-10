import controller.Tienda;
import model.Cliente;
import model.Producto;

public class Main {

    public static void main(String[] args) {
        Tienda tienda = new Tienda();
        // tienda.registrarCliente(new Cliente("Borja","borja@gmail.com"));
        // tienda.registrarPedido(new Producto("Zapatillas",2),"marin@gmail.com");
        tienda.exportarPedidos();
    }
}
