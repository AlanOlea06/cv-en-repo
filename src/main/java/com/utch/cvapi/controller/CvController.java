package com.utch.cvapi.controller;

import com.utch.cvapi.model.CurriculumVitae;
import com.utch.cvapi.model.DatosPersonales;
import com.utch.cvapi.model.ExperienciaLaboral;
import com.utch.cvapi.model.FormacionAcademica;
import com.utch.cvapi.model.Habilidad;
import com.utch.cvapi.service.CvService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

/*
Recursos:
- /api/cv                        -> CV completo
- /api/cv/datos-personales       -> GET, PUT
- /api/cv/experiencia            -> GET, POST
- /api/cv/experiencia/{id}       -> GET, PUT, DELETE
- /api/cv/educacion              -> GET, POST
- /api/cv/educacion/{id}         -> GET, PUT, DELETE
- /api/cv/habilidades            -> GET, POST
- /api/cv/habilidades/{id}       -> GET, PUT, DELETE
*/
@RestController
@RequestMapping("/api/cv")
public class CvController {

    private final CvService cvService;

    public CvController(CvService cvService) {
        this.cvService = cvService;
    }

    // ================== CV completo ==================

    @GetMapping
    public ResponseEntity<CurriculumVitae> obtenerCvCompleto() {
        return ResponseEntity.ok(cvService.obtenerCvCompleto());
    }

    // ================== Datos Personales ==================

    @GetMapping("/datos-personales")
    public ResponseEntity<DatosPersonales> obtenerDatosPersonales() {
        return ResponseEntity.ok(cvService.obtenerDatosPersonales());
    }

    @PutMapping("/datos-personales")
    public ResponseEntity<DatosPersonales> actualizarDatosPersonales(@Valid @RequestBody DatosPersonales datos) {
        return ResponseEntity.ok(cvService.actualizarDatosPersonales(datos));
    }

    // ================== Experiencia Laboral ==================

    @GetMapping("/experiencia")
    public ResponseEntity<List<ExperienciaLaboral>> obtenerExperiencias() {
        return ResponseEntity.ok(cvService.obtenerExperiencias());
    }

    @GetMapping("/experiencia/{id}")
    public ResponseEntity<ExperienciaLaboral> obtenerExperiencia(@PathVariable Integer id) {
        return ResponseEntity.ok(cvService.obtenerExperienciaPorId(id));
    }

    @PostMapping("/experiencia")
    public ResponseEntity<ExperienciaLaboral> crearExperiencia(@Valid @RequestBody ExperienciaLaboral nueva) {
        ExperienciaLaboral creada = cvService.crearExperiencia(nueva);
        URI ubicacion = URI.create("/api/cv/experiencia/" + creada.getId());
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/experiencia/{id}")
    public ResponseEntity<ExperienciaLaboral> actualizarExperiencia(@PathVariable Integer id,
                                                                     @Valid @RequestBody ExperienciaLaboral datos) {
        return ResponseEntity.ok(cvService.actualizarExperiencia(id, datos));
    }

    @DeleteMapping("/experiencia/{id}")
    public ResponseEntity<Void> eliminarExperiencia(@PathVariable Integer id) {
        cvService.eliminarExperiencia(id);
        return ResponseEntity.noContent().build();
    }

    // ================== Formacion Academica ==================

    @GetMapping("/educacion")
    public ResponseEntity<List<FormacionAcademica>> obtenerFormaciones() {
        return ResponseEntity.ok(cvService.obtenerFormaciones());
    }

    @GetMapping("/educacion/{id}")
    public ResponseEntity<FormacionAcademica> obtenerFormacion(@PathVariable Integer id) {
        return ResponseEntity.ok(cvService.obtenerFormacionPorId(id));
    }

    @PostMapping("/educacion")
    public ResponseEntity<FormacionAcademica> crearFormacion(@Valid @RequestBody FormacionAcademica nueva) {
        FormacionAcademica creada = cvService.crearFormacion(nueva);
        URI ubicacion = URI.create("/api/cv/educacion/" + creada.getId());
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/educacion/{id}")
    public ResponseEntity<FormacionAcademica> actualizarFormacion(@PathVariable Integer id,
                                                                    @Valid @RequestBody FormacionAcademica datos) {
        return ResponseEntity.ok(cvService.actualizarFormacion(id, datos));
    }

    @DeleteMapping("/educacion/{id}")
    public ResponseEntity<Void> eliminarFormacion(@PathVariable Integer id) {
        cvService.eliminarFormacion(id);
        return ResponseEntity.noContent().build();
    }

    // ================== Habilidades ==================

    @GetMapping("/habilidades")
    public ResponseEntity<List<Habilidad>> obtenerHabilidades() {
        return ResponseEntity.ok(cvService.obtenerHabilidades());
    }

    @GetMapping("/habilidades/{id}")
    public ResponseEntity<Habilidad> obtenerHabilidad(@PathVariable Integer id) {
        return ResponseEntity.ok(cvService.obtenerHabilidadPorId(id));
    }

    @PostMapping("/habilidades")
    public ResponseEntity<Habilidad> crearHabilidad(@Valid @RequestBody Habilidad nueva) {
        Habilidad creada = cvService.crearHabilidad(nueva);
        URI ubicacion = URI.create("/api/cv/habilidades/" + creada.getId());
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/habilidades/{id}")
    public ResponseEntity<Habilidad> actualizarHabilidad(@PathVariable Integer id,
                                                           @Valid @RequestBody Habilidad datos) {
        return ResponseEntity.ok(cvService.actualizarHabilidad(id, datos));
    }

    @DeleteMapping("/habilidades/{id}")
    public ResponseEntity<Void> eliminarHabilidad(@PathVariable Integer id) {
        cvService.eliminarHabilidad(id);
        return ResponseEntity.noContent().build();
    }
}
