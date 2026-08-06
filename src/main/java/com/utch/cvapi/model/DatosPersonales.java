package com.utch.cvapi.model;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class DatosPersonales {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String perfilProfesional;
    private String universidad;
    private String nivelEstudios;
    private String correo;
    private String telefono;
    private String ubicacion;
    private String github;
    private List<String> certificaciones;

    public DatosPersonales() {
    }

    public DatosPersonales(String nombre, String perfilProfesional, String universidad,
                            String nivelEstudios, String correo, String telefono,
                            String ubicacion, String github, List<String> certificaciones) {
        this.nombre = nombre;
        this.perfilProfesional = perfilProfesional;
        this.universidad = universidad;
        this.nivelEstudios = nivelEstudios;
        this.correo = correo;
        this.telefono = telefono;
        this.ubicacion = ubicacion;
        this.github = github;
        this.certificaciones = certificaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPerfilProfesional() {
        return perfilProfesional;
    }

    public void setPerfilProfesional(String perfilProfesional) {
        this.perfilProfesional = perfilProfesional;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    public String getNivelEstudios() {
        return nivelEstudios;
    }

    public void setNivelEstudios(String nivelEstudios) {
        this.nivelEstudios = nivelEstudios;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public List<String> getCertificaciones() {
        return certificaciones;
    }

    public void setCertificaciones(List<String> certificaciones) {
        this.certificaciones = certificaciones;
    }
}
