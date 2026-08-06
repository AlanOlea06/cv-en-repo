package com.utch.cvapi.model;

import jakarta.validation.constraints.NotBlank;

public class Habilidad {

    private Integer id;

    @NotBlank(message = "El nombre de la habilidad es obligatorio")
    private String nombre;

    private String categoria;
    private String nivel;

    public Habilidad() {
    }

    public Habilidad(Integer id, String nombre, String categoria, String nivel) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.nivel = nivel;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
