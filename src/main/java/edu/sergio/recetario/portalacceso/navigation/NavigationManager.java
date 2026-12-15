package edu.sergio.recetario.portalacceso.navigation;

import edu.sergio.recetario.portalacceso.controllers.MainLayoutController;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.Objects;

public class NavigationManager {
    private final BorderPane layoutPrincipal;
    private MainLayoutController controladorMenu;

    public NavigationManager (BorderPane layoutPrincipal) {
        this.layoutPrincipal  = Objects.requireNonNull(layoutPrincipal);
    }

    public void setControladorMenu(MainLayoutController controladorMenu) {
        this.controladorMenu = Objects.requireNonNull(controladorMenu);
    }

    public void NavegarA(ViewType destino) {
        NavegarA(destino, null);
    }

    public void navegarA(ViewType destino, String nombreUsuario) {
        Objects.requireNonNull(destino, "El destino no puede ser null");

        URL ubicacion = NavigationManager.class.getResource(destino.getRutaFXML());
        if (ubicacion == null) {
            throw new IllegalStateException("No existe el FXML" + destino.getRutaFXML());

        }
    }



}
