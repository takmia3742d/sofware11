package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.Vet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para Veterinarios
 * GRUPO 6 - CASO 6
 */
@Repository
public interface VetRepository extends JpaRepository<Vet, Integer> {
    
    List<Vet> findByFirstName(String firstName);
    
    List<Vet> findByLastName(String lastName);
    
    List<Vet> findByActive(Boolean active);
}