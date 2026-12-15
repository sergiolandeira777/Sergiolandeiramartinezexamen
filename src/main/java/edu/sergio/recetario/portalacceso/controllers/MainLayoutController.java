package edu.sergio.recetario.portalacceso.controllers;

import edu.sergio.recetario.portalacceso.navigation.NavigationManager;
import edu.sergio.recetario.portalacceso.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.util.Objects;

public class MainLayoutController {
    @FXML
    private Button btnCerrarSesion;

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    public void setSesionIniciada(boolean iniciada) {
        btnCerrarSesion.setDisable(!iniciada);
    }

    @FXML
    private void cerrarSesion() {
        navigationManager.navegarA(ViewType.LOGIN);
    }
}
