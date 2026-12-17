package org.example.pedidosfx.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.pedidosfx.HelloApplication;
import org.example.pedidosfx.dao.ClienteDAO;
import org.example.pedidosfx.model.Cliente;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private Button btnLimpiar, btnLogin;

    @FXML
    private TextField editCorreo, editPass;


    private ClienteDAO clienteDAO;
    @Override
    public void initialize(URL location, ResourceBundle resources) {

        instances();
        // ejecuta cuando se asocia lo grafico y lo logico
        actions();
    }

    private void actions() {
        btnLogin.setOnAction(evet->{
            String mail = editCorreo.getText();
            String pass = editPass.getText();
            Cliente cliente = clienteDAO.getLogin(mail,pass);
            Alert alert;
            if (cliente != null){
                FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("admin-view.fxml"));
                try {
                    Parent root = loader.load();
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);
                    stage.show();

                    ((Stage)btnLogin.getScene().getWindow()).close();

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else{
                alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("No se ha encontrado usuario");
                alert.setTitle("Login");
            }

        });
        btnLimpiar.setOnAction(evet->{
            editCorreo.clear();
            editPass.clear();
        });
    }

    private void instances() {
        clienteDAO = new ClienteDAO();
    }
}
