package com.softlond.constructora.exception;

public class ConstruccionAlreadyExistsException extends RuntimeException {

    private final String tipo;

    public ConstruccionAlreadyExistsException(String tipo) {
        super("La construcción con el tipo '" + tipo + "' ya está registrada.");
        this.tipo = tipo;
    }

    public String getTipo() {
        return this.tipo;
    }
}
