package com.softlond.constructora.exception;

public class MaterialAlreadyExistsException extends RuntimeException {

    private String nombre;

    public MaterialAlreadyExistsException(String nombre){
        super("El matreial ya se encuentra registrado - MATERIAL: " + nombre);
        this.nombre = nombre;
    }

    public String getMaterial(){
        return this.nombre;
    }


}
