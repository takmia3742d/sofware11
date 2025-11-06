package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;

import java.util.List;

/**
 * Servicio para Especialidades
 * GRUPO 6 - CASO 6
 */
public interface SpecialtyService {
    
    Specialty create(Specialty specialty);
    
    Specialty update(Specialty specialty);
    
    void delete(Integer id) throws SpecialtyNotFoundException;
    
    Specialty findById(Integer id) throws SpecialtyNotFoundException;
    
    List<Specialty> findByName(String name);
    
    List<Specialty> findAll();
}