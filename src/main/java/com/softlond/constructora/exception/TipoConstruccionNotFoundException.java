package com.softlond.constructora.exception;

public class TipoConstruccionNotFoundException extends RuntimeException {

    private Long id;

    public TipoConstruccionNotFoundException(Long id) {
        super("Tipo de construcción no encontrado con ID: " + id);
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }

}
