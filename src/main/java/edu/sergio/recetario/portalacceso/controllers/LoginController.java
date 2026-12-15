package edu.sergio.recetario.portalacceso.controllers;

import edu.sergio.recetario.portalacceso.navigation.NavigationAware;
import edu.sergio.recetario.portalacceso.navigation.NavigationManager;
import edu.sergio.recetario.portalacceso.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Objects;

public class LoginController implements NavigationAware {

    private static final String USUARIO_CORRECTO = "alumno";
    private static final String PASSWORD_CORRECTA = "javafx";

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void comprobarAcceso() {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.equals(USUARIO_CORRECTO) && password.equals(PASSWORD_CORRECTA)) {
            lblMensaje.setText("");
            navigationManager.navegarA(ViewType.BIENVENIDA, usuario);
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos");
        }
    }
}
