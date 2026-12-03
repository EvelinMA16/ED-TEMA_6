module com.evelinsystem.metodosdebusqueda {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.evelinsystem.metodosdebusqueda to javafx.fxml;
    exports com.evelinsystem.metodosdebusqueda;
    exports com.evelinsystem.metodosdebusqueda.controller;
    opens com.evelinsystem.metodosdebusqueda.controller to javafx.fxml;
}