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





}
