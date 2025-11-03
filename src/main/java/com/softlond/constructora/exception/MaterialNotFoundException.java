package com.softlond.constructora.exception;

public class MaterialNotFoundException extends RuntimeException {
    private final Long id;

    public MaterialNotFoundException(Long id) {
        super("Material no encontrado - ID: " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

