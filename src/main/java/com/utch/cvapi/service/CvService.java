package com.utch.cvapi.service;

import com.utch.cvapi.exception.ResourceNotFoundException;
import com.utch.cvapi.model.CurriculumVitae;
import com.utch.cvapi.model.DatosPersonales;
import com.utch.cvapi.model.ExperienciaLaboral;
import com.utch.cvapi.model.FormacionAcademica;
import com.utch.cvapi.model.Habilidad;
import com.utch.cvapi.repository.DatosPersonalesRepository;
import com.utch.cvapi.repository.ExperienciaLaboralRepository;
import com.utch.cvapi.repository.FormacionAcademicaRepository;
import com.utch.cvapi.repository.HabilidadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CvService {

    private final DatosPersonalesRepository datosPersonalesRepository;
    private final ExperienciaLaboralRepository experienciaLaboralRepository;
    private final FormacionAcademicaRepository formacionAcademicaRepository;
    private final HabilidadRepository habilidadRepository;

    public CvService(DatosPersonalesRepository datosPersonalesRepository,
                      ExperienciaLaboralRepository experienciaLaboralRepository,
                      FormacionAcademicaRepository formacionAcademicaRepository,
                      HabilidadRepository habilidadRepository) {
        this.datosPersonalesRepository = datosPersonalesRepository;
        this.experienciaLaboralRepository = experienciaLaboralRepository;
        this.formacionAcademicaRepository = formacionAcademicaRepository;
        this.habilidadRepository = habilidadRepository;
    }

    // ---------- CV completo ----------

    public CurriculumVitae obtenerCvCompleto() {
        CurriculumVitae cv = new CurriculumVitae();
        cv.setDatosPersonales(obtenerDatosPersonales());
        cv.setExperienciaLaboral(obtenerExperiencias());
        cv.setFormacionAcademica(obtenerFormaciones());
        cv.setHabilidades(obtenerHabilidades());
        return cv;
    }

    // ---------- Datos Personales ----------
    // Se asume una sola fila en la tabla (id = 1), igual que el JSON original.

    public DatosPersonales obtenerDatosPersonales() {
        return datosPersonalesRepository.findById(1)
                .orElseThrow(() -> new ResourceNotFoundException("Datos personales no encontrados"));
    }

    public DatosPersonales actualizarDatosPersonales(DatosPersonales nuevosDatos) {
        DatosPersonales existente = obtenerDatosPersonales();
        existente.setNombre(nuevosDatos.getNombre());
        existente.setPerfilProfesional(nuevosDatos.getPerfilProfesional());
        existente.setUniversidad(nuevosDatos.getUniversidad());
        existente.setNivelEstudios(nuevosDatos.getNivelEstudios());
        existente.setCorreo(nuevosDatos.getCorreo());
        existente.setTelefono(nuevosDatos.getTelefono());
        existente.setUbicacion(nuevosDatos.getUbicacion());
        existente.setGithub(nuevosDatos.getGithub());
        existente.setCertificaciones(nuevosDatos.getCertificaciones());
        return datosPersonalesRepository.save(existente);
    }

    // ---------- Experiencia Laboral ----------

    public List<ExperienciaLaboral> obtenerExperiencias() {
        return experienciaLaboralRepository.findAll();
    }

    public ExperienciaLaboral obtenerExperienciaPorId(Integer id) {
        return experienciaLaboralRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experiencia laboral con id " + id + " no encontrada"));
    }

    public ExperienciaLaboral crearExperiencia(ExperienciaLaboral nueva) {
        nueva.setId(null); // el id lo genera Postgres (SERIAL), no lo asignamos a mano
        return experienciaLaboralRepository.save(nueva);
    }

    public ExperienciaLaboral actualizarExperiencia(Integer id, ExperienciaLaboral datos) {
        ExperienciaLaboral existente = obtenerExperienciaPorId(id);
        existente.setPuesto(datos.getPuesto());
        existente.setOrganizacion(datos.getOrganizacion());
        existente.setDescripcion(datos.getDescripcion());
        existente.setTecnologias(datos.getTecnologias());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        return experienciaLaboralRepository.save(existente);
    }

    public void eliminarExperiencia(Integer id) {
        ExperienciaLaboral existente = obtenerExperienciaPorId(id);
        experienciaLaboralRepository.delete(existente);
    }

    // ---------- Formacion Academica ----------

    public List<FormacionAcademica> obtenerFormaciones() {
        return formacionAcademicaRepository.findAll();
    }

    public FormacionAcademica obtenerFormacionPorId(Integer id) {
        return formacionAcademicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formacion academica con id " + id + " no encontrada"));
    }

    public FormacionAcademica crearFormacion(FormacionAcademica nueva) {
        nueva.setId(null);
        return formacionAcademicaRepository.save(nueva);
    }

    public FormacionAcademica actualizarFormacion(Integer id, FormacionAcademica datos) {
        FormacionAcademica existente = obtenerFormacionPorId(id);
        existente.setInstitucion(datos.getInstitucion());
        existente.setNivel(datos.getNivel());
        existente.setPeriodo(datos.getPeriodo());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        existente.setEnCurso(datos.isEnCurso());
        return formacionAcademicaRepository.save(existente);
    }

    public void eliminarFormacion(Integer id) {
        FormacionAcademica existente = obtenerFormacionPorId(id);
        formacionAcademicaRepository.delete(existente);
    }

    // ---------- Habilidades ----------

    public List<Habilidad> obtenerHabilidades() {
        return habilidadRepository.findAll();
    }

    public Habilidad obtenerHabilidadPorId(Integer id) {
        return habilidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habilidad con id " + id + " no encontrada"));
    }

    public Habilidad crearHabilidad(Habilidad nueva) {
        nueva.setId(null);
        return habilidadRepository.save(nueva);
    }

    public Habilidad actualizarHabilidad(Integer id, Habilidad datos) {
        Habilidad existente = obtenerHabilidadPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        existente.setNivel(datos.getNivel());
        return habilidadRepository.save(existente);
    }

    public void eliminarHabilidad(Integer id) {
        Habilidad existente = obtenerHabilidadPorId(id);
        habilidadRepository.delete(existente);
    }
}