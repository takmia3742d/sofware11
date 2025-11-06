package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para Especialidades
 * GRUPO 6 - CASO 6
 */
@Repository
public interface SpecialtyRepository extends JpaRepository<Specialty, Integer> {
    
    List<Specialty> findByName(String name);
}