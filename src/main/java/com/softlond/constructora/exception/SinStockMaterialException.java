package com.softlond.constructora.exception;

public class SinStockMaterialException extends RuntimeException {
    public SinStockMaterialException() {
        super("No hay suficiente stock de materiales para la solicitud.");
    }
}

