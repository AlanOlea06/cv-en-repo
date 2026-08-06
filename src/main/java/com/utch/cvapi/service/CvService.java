package com.utch.cvapi.service;

import com.utch.cvapi.exception.ResourceNotFoundException;
import com.utch.cvapi.model.CurriculumVitae;
import com.utch.cvapi.model.DatosPersonales;
import com.utch.cvapi.model.ExperienciaLaboral;
import com.utch.cvapi.model.FormacionAcademica;
import com.utch.cvapi.model.Habilidad;
import com.utch.cvapi.repository.CvDataStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CvService {

    private final CvDataStore dataStore;

    public CvService(CvDataStore dataStore) {
        this.dataStore = dataStore;
    }

    // ---------- CV completo ----------

    public CurriculumVitae obtenerCvCompleto() {
        return dataStore.getCurriculumVitae();
    }

    // ---------- Datos Personales ----------

    public DatosPersonales obtenerDatosPersonales() {
        return dataStore.getCurriculumVitae().getDatosPersonales();
    }

    public DatosPersonales actualizarDatosPersonales(DatosPersonales nuevosDatos) {
        dataStore.getCurriculumVitae().setDatosPersonales(nuevosDatos);
        dataStore.guardarDatos();
        return nuevosDatos;
    }

    // ---------- Experiencia Laboral ----------

    public List<ExperienciaLaboral> obtenerExperiencias() {
        return dataStore.getCurriculumVitae().getExperienciaLaboral();
    }

    public ExperienciaLaboral obtenerExperienciaPorId(Integer id) {
        return obtenerExperiencias().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Experiencia laboral con id " + id + " no encontrada"));
    }

    public ExperienciaLaboral crearExperiencia(ExperienciaLaboral nueva) {
        List<ExperienciaLaboral> lista = obtenerExperiencias();
        int nuevoId = lista.stream().mapToInt(ExperienciaLaboral::getId).max().orElse(0) + 1;
        nueva.setId(nuevoId);
        lista.add(nueva);
        dataStore.guardarDatos();
        return nueva;
    }

    public ExperienciaLaboral actualizarExperiencia(Integer id, ExperienciaLaboral datos) {
        ExperienciaLaboral existente = obtenerExperienciaPorId(id);
        existente.setPuesto(datos.getPuesto());
        existente.setOrganizacion(datos.getOrganizacion());
        existente.setDescripcion(datos.getDescripcion());
        existente.setTecnologias(datos.getTecnologias());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        dataStore.guardarDatos();
        return existente;
    }

    public void eliminarExperiencia(Integer id) {
        ExperienciaLaboral existente = obtenerExperienciaPorId(id);
        obtenerExperiencias().remove(existente);
        dataStore.guardarDatos();
    }

    // ---------- Formacion Academica ----------

    public List<FormacionAcademica> obtenerFormaciones() {
        return dataStore.getCurriculumVitae().getFormacionAcademica();
    }

    public FormacionAcademica obtenerFormacionPorId(Integer id) {
        return obtenerFormaciones().stream()
                .filter(f -> f.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Formacion academica con id " + id + " no encontrada"));
    }

    public FormacionAcademica crearFormacion(FormacionAcademica nueva) {
        List<FormacionAcademica> lista = obtenerFormaciones();
        int nuevoId = lista.stream().mapToInt(FormacionAcademica::getId).max().orElse(0) + 1;
        nueva.setId(nuevoId);
        lista.add(nueva);
        dataStore.guardarDatos();
        return nueva;
    }

    public FormacionAcademica actualizarFormacion(Integer id, FormacionAcademica datos) {
        FormacionAcademica existente = obtenerFormacionPorId(id);
        existente.setInstitucion(datos.getInstitucion());
        existente.setNivel(datos.getNivel());
        existente.setPeriodo(datos.getPeriodo());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        existente.setEnCurso(datos.isEnCurso());
        dataStore.guardarDatos();
        return existente;
    }

    public void eliminarFormacion(Integer id) {
        FormacionAcademica existente = obtenerFormacionPorId(id);
        obtenerFormaciones().remove(existente);
        dataStore.guardarDatos();
    }

    // ---------- Habilidades ----------

    public List<Habilidad> obtenerHabilidades() {
        return dataStore.getCurriculumVitae().getHabilidades();
    }

    public Habilidad obtenerHabilidadPorId(Integer id) {
        return obtenerHabilidades().stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Habilidad con id " + id + " no encontrada"));
    }

    public Habilidad crearHabilidad(Habilidad nueva) {
        List<Habilidad> lista = obtenerHabilidades();
        int nuevoId = lista.stream().mapToInt(Habilidad::getId).max().orElse(0) + 1;
        nueva.setId(nuevoId);
        lista.add(nueva);
        dataStore.guardarDatos();
        return nueva;
    }

    public Habilidad actualizarHabilidad(Integer id, Habilidad datos) {
        Habilidad existente = obtenerHabilidadPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        existente.setNivel(datos.getNivel());
        dataStore.guardarDatos();
        return existente;
    }

    public void eliminarHabilidad(Integer id) {
        Habilidad existente = obtenerHabilidadPorId(id);
        obtenerHabilidades().remove(existente);
        dataStore.guardarDatos();
    }
}
