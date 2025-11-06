package com.tecsup.petclinic.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

/**
 * Entidad Especialidad
 * GRUPO 6 - CASO 6
 */
@Entity
@Table(name = "specialties")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Specialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String name;
    
    private String office;
    
    @Column(name = "h_open")
    private Integer hOpen;
    
    @Column(name = "h_close")
    private Integer hClose;
    
    /**
     * Relación ManyToMany con Vet (lado inverso)
     * COMENTADO para evitar LazyInitializationException en tests
     */
    // @ManyToMany(mappedBy = "specialties", fetch = FetchType.LAZY)
    // private Set<Vet> vets = new HashSet<>();
    
    public Specialty(String name, String office, Integer hOpen, Integer hClose) {
        this.name = name;
        this.office = office;
        this.hOpen = hOpen;
        this.hClose = hClose;
    }
}