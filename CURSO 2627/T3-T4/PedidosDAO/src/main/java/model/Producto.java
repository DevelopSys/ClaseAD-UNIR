package model;


import lombok.Data;

@Data
public class Producto {

    private int id;
    private String nombre;
    private int cantidad;
    private int idCliente;

    public Producto(int id, String nombre, int cantidad, int idCliente) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.idCliente = idCliente;
    }

    public Producto(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public void mostraDatos(){
        System.out.printf("id:%d nombre:%s idCliente:%d%n", id, nombre, idCliente);
    }
}
