package edu.sergio.recetario.portalacceso;

import edu.sergio.recetario.portalacceso.controllers.MainLayoutController;
import edu.sergio.recetario.portalacceso.navigation.NavigationManager;
import edu.sergio.recetario.portalacceso.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    @Override
    public void start(Stage ventana) throws IOException {
        URL ubicacion = getClass().getResource("/edu/sergio/recetario/portalacceso/views/main-layout.fxml");

        if (ubicacion == null) {
            throw new IllegalStateException("No se ha encontrado el archivo main-layout.fxml");

        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        BorderPane layoutPrincipal = loader.load();

        MainLayoutController controladorMenu = loader.getController();

        NavigationManager navigationManager = new NavigationManager(layoutPrincipal);
        controladorMenu.setNavigationManager(navigationManager);
        navigationManager.setControladorMenu(controladorMenu);
        navigationManager.navegarA(ViewType.LOGIN);

        Scene escena = new Scene(layoutPrincipal, 760, 460);
        ventana.setTitle("Portal de acceso");
        ventana.setScene(escena);
        ventana.show();


    }

    public static void main(String[] args) {
        launch(args);
    }

}
