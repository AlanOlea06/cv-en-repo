package com.utch.cvapi.model;

import jakarta.validation.constraints.NotBlank;

public class FormacionAcademica {

    private Integer id;

    @NotBlank(message = "La institucion es obligatoria")
    private String institucion;

    @NotBlank(message = "El nivel es obligatorio")
    private String nivel;

    private String periodo;
    private String fechaInicio;
    private String fechaFin;
    private boolean enCurso;

    public FormacionAcademica() {
    }

    public FormacionAcademica(Integer id, String institucion, String nivel, String periodo,
                               String fechaInicio, String fechaFin, boolean enCurso) {
        this.id = id;
        this.institucion = institucion;
        this.nivel = nivel;
        this.periodo = periodo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.enCurso = enCurso;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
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

    public boolean isEnCurso() {
        return enCurso;
    }

    public void setEnCurso(boolean enCurso) {
        this.enCurso = enCurso;
    }
}
