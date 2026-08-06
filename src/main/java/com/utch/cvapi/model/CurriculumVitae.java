package com.utch.cvapi.model;

import java.util.List;

public class CurriculumVitae {

    private DatosPersonales datosPersonales;
    private List<ExperienciaLaboral> experienciaLaboral;
    private List<FormacionAcademica> formacionAcademica;
    private List<Habilidad> habilidades;

    public CurriculumVitae() {
    }

    public CurriculumVitae(DatosPersonales datosPersonales, List<ExperienciaLaboral> experienciaLaboral,
                            List<FormacionAcademica> formacionAcademica, List<Habilidad> habilidades) {
        this.datosPersonales = datosPersonales;
        this.experienciaLaboral = experienciaLaboral;
        this.formacionAcademica = formacionAcademica;
        this.habilidades = habilidades;
    }

    public DatosPersonales getDatosPersonales() {
        return datosPersonales;
    }

    public void setDatosPersonales(DatosPersonales datosPersonales) {
        this.datosPersonales = datosPersonales;
    }

    public List<ExperienciaLaboral> getExperienciaLaboral() {
        return experienciaLaboral;
    }

    public void setExperienciaLaboral(List<ExperienciaLaboral> experienciaLaboral) {
        this.experienciaLaboral = experienciaLaboral;
    }

    public List<FormacionAcademica> getFormacionAcademica() {
        return formacionAcademica;
    }

    public void setFormacionAcademica(List<FormacionAcademica> formacionAcademica) {
        this.formacionAcademica = formacionAcademica;
    }

    public List<Habilidad> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<Habilidad> habilidades) {
        this.habilidades = habilidades;
    }
}
