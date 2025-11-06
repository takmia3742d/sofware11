package com.tecsup.petclinic.exceptions;

/**
 * Excepción cuando no se encuentra una especialidad
 * GRUPO 6 - CASO 6
 */
public class SpecialtyNotFoundException extends Exception {
    
    private static final long serialVersionUID = 1L;

    public SpecialtyNotFoundException(String message) {
        super(message);
    }
}