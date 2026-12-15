package edu.sergio.recetario.portalacceso.navigation;

import edu.sergio.recetario.portalacceso.controllers.MainLayoutController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.io.UncheckedIOException;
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

    public void navegarA(ViewType destino) {
        navegarA(destino, null);
    }

    public void navegarA(ViewType destino, String nombreUsuario) {
        Objects.requireNonNull(destino, "El destino no puede ser null");

        URL ubicacion = NavigationManager.class.getResource(destino.getRutaFXML());
        if (ubicacion == null) {
            throw new IllegalStateException("No existe el FXML: " + destino.getRutaFXML());
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        final Parent nuevaVista;
        try {
            nuevaVista = loader.load();
        } catch (IOException ex) {
            throw new UncheckedIOException("Error al cargar " + destino.getRutaFXML(), ex);
        }

        Object controlador = loader.getController();
        if (controlador instanceof NavigationAware navegable) {
            navegable.setNavigationManager(this);
        }
        if (controlador instanceof UsuarioAware usuarioAware && nombreUsuario != null) {
            usuarioAware.setNombreUsuario(nombreUsuario);
        }

        layoutPrincipal.setCenter(nuevaVista);
        if (controladorMenu != null) {
            controladorMenu.setSesionIniciada(nombreUsuario != null);
        }
        System.out.println("Navegación: " + destino.getTitulo());
    }
}
