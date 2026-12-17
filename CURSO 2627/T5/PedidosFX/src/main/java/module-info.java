module org.example.pedidosfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires java.desktop;


    opens org.example.pedidosfx to javafx.fxml;
    exports org.example.pedidosfx;

    exports org.example.pedidosfx.controller;
    opens org.example.pedidosfx.controller to javafx.fxml;

    exports org.example.pedidosfx.model;
    opens org.example.pedidosfx.model to java.sql;
}