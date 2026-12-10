package model;

import lombok.Data;

import java.io.Serializable;

@Data
public class Cliente implements Serializable {

    private static final Long serialVersionUID = 1L;

    private int id;
    private String nombre, mail;

    public Cliente(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;
    }

    public void mostrarDatos() {
        System.out.printf("id:%d nombre:%s mail:%s%n", id, nombre, mail);
    }

}
