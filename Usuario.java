package com.ejemplo.registrousuarios;


public class Usuario {
    private String nombreCompleto;
    private String correo;
    private String telefono;
    private String contrasena;
    private String genero;

    public Usuario(String nombreCompleto, String correo, String telefono, String contrasena, String genero) {
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.genero = genero;
    }

    // Getters
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public String getContrasena() { return contrasena; }
    public String getGenero() { return genero; }
}