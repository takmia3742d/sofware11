package com.tecsup.petclinic.exceptions;

/**
 * Excepción cuando no se encuentra un veterinario
 * GRUPO 6 - CASO 6
 */
public class VetNotFoundException extends Exception {
    
    private static final long serialVersionUID = 1L;

    public VetNotFoundException(String message) {
        super(message);
    }
}