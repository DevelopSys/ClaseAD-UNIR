package org.example.pedidosfx.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    private Long id;
    private String name, mail, pass;

    public Cliente(String name, String mail, String pass) {
        this.name = name;
        this.mail = mail;
        this.pass = pass;
    }
}
