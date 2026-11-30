module com.duoc.gamestore {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.duoc.gamestore to javafx.fxml;
    exports com.duoc.gamestore;
    exports com.duoc.gamestore.controller;
    opens com.duoc.gamestore.controller to javafx.fxml;

    opens com.duoc.gamestore.model to javafx.base; // <-- Agrega esta línea
}