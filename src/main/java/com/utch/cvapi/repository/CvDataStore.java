package com.utch.cvapi.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.utch.cvapi.model.CurriculumVitae;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/**
 * "Base de datos" del CV basada en un archivo JSON en disco (data/cv-data.json).
 * Sigue el mismo patron usado en proyectos previos (VoluntApp / ChamApp):
 * un archivo JSON como fuente de verdad, con IDs autoincrementales por lista.
 *
 * Al iniciar por primera vez, si data/cv-data.json no existe, se copian los
 * datos semilla desde src/main/resources/cv-data-seed.json.
 */
@Component
public class CvDataStore {

    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = DATA_DIR + "/cv-data.json";

    private final ObjectMapper objectMapper;
    private final ReentrantLock lock = new ReentrantLock();
    private CurriculumVitae curriculumVitae;

    public CvDataStore() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        cargarDatos();
    }

    private void cargarDatos() {
        lock.lock();
        try {
            File archivo = new File(DATA_FILE);
            if (archivo.exists()) {
                curriculumVitae = objectMapper.readValue(archivo, CurriculumVitae.class);
            } else {
                ClassPathResource semilla = new ClassPathResource("cv-data-seed.json");
                curriculumVitae = objectMapper.readValue(semilla.getInputStream(), CurriculumVitae.class);
                guardarDatos();
            }
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar el archivo de datos del CV", e);
        } finally {
            lock.unlock();
        }
    }

    public void guardarDatos() {
        lock.lock();
        try {
            File dir = new File(DATA_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            objectMapper.writeValue(new File(DATA_FILE), curriculumVitae);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo guardar el archivo de datos del CV", e);
        } finally {
            lock.unlock();
        }
    }

    public CurriculumVitae getCurriculumVitae() {
        return curriculumVitae;
    }
}
