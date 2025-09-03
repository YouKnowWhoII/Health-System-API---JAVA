package com.w1954069.csa_cw_final.exception;

// Exception for when an entity is not found
public class EntityNotFoundException extends RuntimeException {

    // Constructor
    public EntityNotFoundException(String entityType, String message) {
        super(entityType + " not found: " + message);
    }
}