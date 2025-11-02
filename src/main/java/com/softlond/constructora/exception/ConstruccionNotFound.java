package com.softlond.constructora.exception;

public class ConstruccionNotFound extends RuntimeException {
    public ConstruccionNotFound(Long id){
        super("Contruccion con encontrada - ID: " +id);
    }

}
