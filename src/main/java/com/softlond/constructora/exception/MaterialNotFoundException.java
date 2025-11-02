package com.softlond.constructora.exception;

public class MaterialNotFoundException extends RuntimeException {
    public MaterialNotFoundException(Long id) {
        super("Material no encontrado - ID: " + id);
    }
}

