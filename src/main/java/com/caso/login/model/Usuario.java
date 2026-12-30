package com.caso.login.model;

/**
 * Clase simple para recibir el usuario y la contrasena que llegan
 * en el cuerpo de la peticion (JSON), tanto para registro como para login.
 */
public class Usuario {

    private String usuario;
    private String contrasena;

    public Usuario() {
        // constructor vacio, Spring lo necesita para convertir el JSON que llega
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
