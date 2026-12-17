package org.example.pedidosfx.controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;

import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.pedidosfx.dao.ClienteDAO;
import org.example.pedidosfx.model.Cliente;


import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.function.Predicate;

public class AdminController implements Initializable {


    @FXML
    private Button btnAdd,btnDelete, btnDetail;

    @FXML
    private TableColumn<?, ?> colId, colMail, colName;

    @FXML
    private TextField editNombre;

    @FXML
    private TableView<Cliente> tableUsers;

    private ObservableList<Cliente> list;

    private FilteredList<Cliente> filteredList;

    private ClienteDAO clienteDAO;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // ejecuta nada mas arrancar
        instances();
        initGUI();
        actions();
    }

    private void actions() {
        editNombre.textProperty().addListener((_, _, newValue) -> {
            // System.out.println(newValue);
            filteredList.setPredicate(item -> item.getName().contains(newValue));
        });
        btnDelete.setOnAction(event -> {
            Cliente clienteSeleccionado = tableUsers.getSelectionModel().getSelectedItem();
            if (clienteSeleccionado != null){
                System.out.println(clienteDAO.removeById(clienteSeleccionado.getId()));
                list.remove(clienteSeleccionado);

            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("No hay nadie seleccionado");
                alert.show();
            }
        });
        btnAdd.setOnAction(event -> {
            try {
                Cliente cliente = new Cliente("Lucas","lucas@gmail.com","1234");
                clienteDAO.add(cliente);
                list.add(cliente);
            } catch (SQLException e) {
                // pide un mail nuevo
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error en la gestion del correo, duplicado!!");
                alert.show();
                
            }
        });
    }

    private void initGUI() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMail.setCellValueFactory(new PropertyValueFactory<>("mail"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        tableUsers.setItems(filteredList);
    }

    private void instances() {
        clienteDAO = new ClienteDAO();
        list = FXCollections.observableArrayList(clienteDAO.getAll());
        filteredList = new FilteredList<>(list);
    }
}
