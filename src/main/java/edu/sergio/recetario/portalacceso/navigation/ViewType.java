package edu.sergio.recetario.portalacceso.navigation;

public enum ViewType {

    LOGIN("login-view.fxml", "Login"),
    BIENVENIDA("bienvenida-view.fxml", "bienvenida");

    private static final String CARPETA_VISTAS = "/edu/sergio/recetario/portalacceso/views/";
    private final String archivoFXML;
    private final String titulo;

    ViewType(String archivoFXML , String titulo) {
        this.archivoFXML = archivoFXML;
        this.titulo = titulo;


    }

    private String getRutaFXML() {
        return CARPETA_VISTAS + archivoFXML;
    }

    public String getTitulo() {
        return titulo;
    }







}
