package com.softlond.constructora.exception;

public class ConstruccionNotFound extends RuntimeException {

    private Long id;

    public ConstruccionNotFound(Long id) {
        super("Contruccion con encontrada - ID: " + id);
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }

}
