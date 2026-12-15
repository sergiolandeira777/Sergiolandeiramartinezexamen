package edu.sergio.recetario.portalacceso;

import edu.sergio.recetario.portalacceso.controllers.MainLayoutController;
import edu.sergio.recetario.portalacceso.navigation.NavigationManager;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App {

    @Override
    public void start(Stage ventana) throws IOException {
        URL ubicacion = getClass().getResource("/edu/sergio/recetario/portalacceso/views/main-layout.fxml");

        if (ubicacion == null) {
            throw new IllegalStateException("No se ha encontrado el archivo main-layout.fxml");

        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        BorderPane layoutPrincipal() = loader.load();

        MainLayoutController controladorMenu = loader.getController();



    }

}
