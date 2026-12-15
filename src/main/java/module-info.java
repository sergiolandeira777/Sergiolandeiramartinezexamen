module edu.sergio.recetario.portalacceso {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.sergio.recetario.portalacceso.controllers to javafx.fxml;
    exports edu.sergio.recetario.portalacceso;
}