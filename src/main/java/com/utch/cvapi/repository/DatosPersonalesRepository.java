package com.utch.cvapi.repository;

import com.utch.cvapi.model.DatosPersonales;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DatosPersonalesRepository extends JpaRepository<DatosPersonales, Integer> {
}