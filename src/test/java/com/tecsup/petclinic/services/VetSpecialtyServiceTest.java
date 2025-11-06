package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.entities.Vet;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la relación Vet-Specialty (vet_specialties)
 * GRUPO 6 - CASO 6
 * 
 * Casos de prueba:
 * 1. Asignación de especialidades a veterinarios
 * 2. Búsqueda de especialidades por veterinario
 * 3. Búsqueda de veterinarios por especialidad
 * 4. Eliminación de la relación veterinario-especialidad
 * 5. Verificación de veterinario con múltiples especialidades
 * 6. Verificación de especialidad con múltiples veterinarios
 */
@SpringBootTest
@Slf4j
public class VetSpecialtyServiceTest {

    @Autowired
    private VetService vetService;

    @Autowired
    private SpecialtyService specialtyService;

    /**
     * TEST 1: Asignar una nueva especialidad a un veterinario
     * Veterinario: James Carter (ID: 1) - sin especialidades inicialmente
     * Especialidad: radiology (ID: 1)
     */
    @Test
    @Transactional
    @Rollback
    public void testAssignSpecialtyToVet() {
        log.info("===== TEST 1: Asignar especialidad a veterinario =====");
        
        try {
            // Arrange: Obtener veterinario sin especialidades
            Integer vetId = 1;  // James Carter
            Vet vet = vetService.findById(vetId);
            assertNotNull(vet, "El veterinario debe existir");
            log.info("Veterinario: {} {}", vet.getFirstName(), vet.getLastName());
            
            // Obtener especialidad
            Integer specialtyId = 1;  // radiology
            Specialty specialty = specialtyService.findById(specialtyId);
            assertNotNull(specialty, "La especialidad debe existir");
            log.info("Especialidad: {}", specialty.getName());
            
            // Contar especialidades iniciales
            int initialCount = vet.getSpecialties().size();
            log.info("Especialidades iniciales: {}", initialCount);
            
            // Act: Asignar especialidad al veterinario
            vet.getSpecialties().add(specialty);
            vetService.update(vet);
            log.info("Especialidad asignada exitosamente");
            
            // Assert: Verificar que se asignó correctamente
            Vet updatedVet = vetService.findById(vetId);
            assertEquals(initialCount + 1, updatedVet.getSpecialties().size(),
                    "Debe tener una especialidad más");
            
            boolean hasSpecialty = updatedVet.getSpecialties().stream()
                    .anyMatch(s -> s.getId().equals(specialtyId));
            assertTrue(hasSpecialty, "El veterinario debe tener la especialidad asignada");
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testAssignSpecialtyToVet: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }

    /**
     * TEST 2: Buscar todas las especialidades de un veterinario específico
     * Veterinario: Helen Leary (ID: 2) - tiene radiology (ID: 1)
     */
    @Test
    @Transactional
    @Rollback
    public void testFindSpecialtiesByVet() {
        log.info("===== TEST 2: Buscar especialidades por veterinario =====");
        
        try {
            // Arrange
            Integer vetId = 2;  // Helen Leary
            
            // Act: Obtener veterinario con sus especialidades
            Vet vet = vetService.findById(vetId);
            assertNotNull(vet, "El veterinario debe existir");
            
            Set<Specialty> specialties = vet.getSpecialties();
            log.info("Veterinario: {} {}", vet.getFirstName(), vet.getLastName());
            log.info("Especialidades encontradas: {}", specialties.size());
            
            // Assert: Verificar que tiene especialidades
            assertNotNull(specialties, "Las especialidades no deben ser null");
            assertTrue(specialties.size() > 0, "Debe tener al menos una especialidad");
            
            // Verificar que tiene radiology
            boolean hasRadiology = specialties.stream()
                    .anyMatch(s -> s.getName().equalsIgnoreCase("radiology"));
            assertTrue(hasRadiology, "Helen Leary debe tener la especialidad radiology");
            
            // Mostrar especialidades
            specialties.forEach(s -> 
                log.info("  - Especialidad: {} (ID: {})", s.getName(), s.getId())
            );
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testFindSpecialtiesByVet: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }

    /**
     * TEST 3: Buscar todos los veterinarios que tienen una especialidad específica
     * Especialidad: surgery (ID: 2) - Linda Douglas y Rafael Ortega
     */
    @Test
    @Transactional
    @Rollback
    public void testFindVetsBySpecialty() {
        log.info("===== TEST 3: Buscar veterinarios por especialidad =====");
        
        try {
            // Arrange
            Integer specialtyId = 2;  // surgery
            Specialty specialty = specialtyService.findById(specialtyId);
            assertNotNull(specialty, "La especialidad debe existir");
            log.info("Especialidad buscada: {}", specialty.getName());
            
            // Act: Buscar todos los veterinarios
            List<Vet> allVets = vetService.findAll();
            
            // Filtrar veterinarios que tienen esta especialidad
            List<Vet> vetsWithSpecialty = allVets.stream()
                    .filter(vet -> vet.getSpecialties().stream()
                            .anyMatch(s -> s.getId().equals(specialtyId)))
                    .toList();
            
            log.info("Veterinarios con {}: {}", specialty.getName(), vetsWithSpecialty.size());
            
            // Assert: Verificar que se encontraron veterinarios
            assertNotNull(vetsWithSpecialty, "La lista no debe ser null");
            assertTrue(vetsWithSpecialty.size() > 0, 
                    "Debe haber al menos un veterinario con surgery");
            
            // Verificar que Linda Douglas (ID: 3) está en la lista
            boolean hasLindaDouglas = vetsWithSpecialty.stream()
                    .anyMatch(v -> v.getId().equals(3));
            assertTrue(hasLindaDouglas, "Linda Douglas debe tener la especialidad surgery");
            
            // Mostrar veterinarios encontrados
            vetsWithSpecialty.forEach(vet ->
                log.info("  - Vet: {} {} (ID: {})", 
                    vet.getFirstName(), vet.getLastName(), vet.getId())
            );
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testFindVetsBySpecialty: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }

    /**
     * TEST 4: Eliminar la relación entre un veterinario y una especialidad
     * Veterinario: Linda Douglas (ID: 3) - tiene surgery y dentistry
     * Se eliminará: dentistry (ID: 3)
     */
    @Test
    @Transactional
    @Rollback
    public void testRemoveSpecialtyFromVet() {
        log.info("===== TEST 4: Eliminar especialidad de veterinario =====");
        
        try {
            // Arrange: Obtener veterinario con múltiples especialidades
            Integer vetId = 3;  // Linda Douglas
            Integer specialtyIdToRemove = 3;  // dentistry
            
            Vet vet = vetService.findById(vetId);
            assertNotNull(vet, "El veterinario debe existir");
            log.info("Veterinario: {} {}", vet.getFirstName(), vet.getLastName());
            
            // Contar especialidades iniciales
            int initialCount = vet.getSpecialties().size();
            log.info("Especialidades iniciales: {}", initialCount);
            assertTrue(initialCount > 0, "Debe tener especialidades para eliminar");
            
            // Verificar que tiene la especialidad a eliminar
            boolean hasSpecialty = vet.getSpecialties().stream()
                    .anyMatch(s -> s.getId().equals(specialtyIdToRemove));
            assertTrue(hasSpecialty, "El veterinario debe tener dentistry");
            
            // Act: Eliminar la especialidad
            vet.getSpecialties().removeIf(s -> s.getId().equals(specialtyIdToRemove));
            vetService.update(vet);
            log.info("Especialidad dentistry eliminada");
            
            // Assert: Verificar que se eliminó correctamente
            Vet updatedVet = vetService.findById(vetId);
            assertEquals(initialCount - 1, updatedVet.getSpecialties().size(),
                    "Debe tener una especialidad menos");
            
            boolean stillHasSpecialty = updatedVet.getSpecialties().stream()
                    .anyMatch(s -> s.getId().equals(specialtyIdToRemove));
            assertFalse(stillHasSpecialty, 
                    "El veterinario NO debe tener dentistry después de eliminarla");
            
            log.info("Especialidades restantes: {}", updatedVet.getSpecialties().size());
            updatedVet.getSpecialties().forEach(s ->
                log.info("  - {}", s.getName())
            );
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testRemoveSpecialtyFromVet: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }

    /**
     * TEST 5: Verificar que un veterinario puede tener múltiples especialidades
     * Veterinario: Linda Douglas (ID: 3) - tiene surgery y dentistry
     */
    @Test
    @Transactional
    @Rollback
    public void testVetWithMultipleSpecialties() {
        log.info("===== TEST 5: Veterinario con múltiples especialidades =====");
        
        try {
            // Arrange & Act
            Integer vetId = 3;  // Linda Douglas
            Vet vet = vetService.findById(vetId);
            assertNotNull(vet, "El veterinario debe existir");
            
            Set<Specialty> specialties = vet.getSpecialties();
            log.info("Veterinario: {} {}", vet.getFirstName(), vet.getLastName());
            log.info("Total de especialidades: {}", specialties.size());
            
            // Assert: Verificar que tiene múltiples especialidades
            assertTrue(specialties.size() >= 2, 
                    "Linda Douglas debe tener al menos 2 especialidades");
            
            // Verificar especialidades específicas
            boolean hasSurgery = specialties.stream()
                    .anyMatch(s -> s.getName().equalsIgnoreCase("surgery"));
            boolean hasDentistry = specialties.stream()
                    .anyMatch(s -> s.getName().equalsIgnoreCase("dentistry"));
            
            assertTrue(hasSurgery, "Debe tener surgery");
            assertTrue(hasDentistry, "Debe tener dentistry");
            
            // Mostrar todas las especialidades
            specialties.forEach(s ->
                log.info("  - {} (Office: {})", s.getName(), s.getOffice())
            );
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testVetWithMultipleSpecialties: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }

    /**
     * TEST 6: Verificar que una especialidad puede estar asignada a múltiples veterinarios
     * Especialidad: surgery (ID: 2) - Linda Douglas y Rafael Ortega
     */
    @Test
    @Transactional
    @Rollback
    public void testSpecialtyWithMultipleVets() {
        log.info("===== TEST 6: Especialidad con múltiples veterinarios =====");
        
        try {
            // Arrange
            Integer specialtyId = 2;  // surgery
            Specialty specialty = specialtyService.findById(specialtyId);
            assertNotNull(specialty, "La especialidad debe existir");
            log.info("Especialidad: {}", specialty.getName());
            
            // Act: Buscar todos los veterinarios con esta especialidad
            List<Vet> allVets = vetService.findAll();
            long count = allVets.stream()
                    .filter(vet -> vet.getSpecialties().stream()
                            .anyMatch(s -> s.getId().equals(specialtyId)))
                    .count();
            
            log.info("Veterinarios con {}: {}", specialty.getName(), count);
            
            // Assert: Verificar que hay múltiples veterinarios
            assertTrue(count >= 2, 
                    "La especialidad surgery debe estar asignada a al menos 2 veterinarios");
            
            // Listar veterinarios
            allVets.stream()
                    .filter(vet -> vet.getSpecialties().stream()
                            .anyMatch(s -> s.getId().equals(specialtyId)))
                    .forEach(vet ->
                        log.info("  - {} {} (ID: {})", 
                            vet.getFirstName(), vet.getLastName(), vet.getId())
                    );
            
            log.info("✓ Test completado exitosamente");
            
        } catch (Exception e) {
            log.error("Error en testSpecialtyWithMultipleVets: {}", e.getMessage());
            fail("La prueba falló: " + e.getMessage());
        }
    }
}