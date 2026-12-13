module ComputacionFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.empresaduoc.app to javafx.fxml;
    opens org.empresaduoc.controller to javafx.fxml;
    opens org.empresaduoc.model to javafx.base;

    exports org.empresaduoc.app;
    exports org.empresaduoc.controller;
    exports org.empresaduoc.model;
    exports org.empresaduoc.repository;
    opens org.empresaduoc.repository to javafx.base;
    exports org.empresaduoc.util;
    opens org.empresaduoc.util to javafx.base;
}