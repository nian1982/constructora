package com.softlond.constructora.exception;

public class CoordenadasExistentesException extends RuntimeException {

    public CoordenadasExistentesException(){
        super("Ya existe una solicitud con esas coordenadas.");
    }

}
