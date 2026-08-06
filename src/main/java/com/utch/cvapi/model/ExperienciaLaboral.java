package com.utch.cvapi.model;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class ExperienciaLaboral {

    private Integer id;

    @NotBlank(message = "El puesto es obligatorio")
    private String puesto;

    @NotBlank(message = "La organizacion es obligatoria")
    private String organizacion;

    private String descripcion;
    private List<String> tecnologias;
    private String fechaInicio;
    private String fechaFin;

    public ExperienciaLaboral() {
    }

    public ExperienciaLaboral(Integer id, String puesto, String organizacion, String descripcion,
                               List<String> tecnologias, String fechaInicio, String fechaFin) {
        this.id = id;
        this.puesto = puesto;
        this.organizacion = organizacion;
        this.descripcion = descripcion;
        this.tecnologias = tecnologias;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getOrganizacion() {
        return organizacion;
    }

    public void setOrganizacion(String organizacion) {
        this.organizacion = organizacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<String> getTecnologias() {
        return tecnologias;
    }

    public void setTecnologias(List<String> tecnologias) {
        this.tecnologias = tecnologias;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }
}
