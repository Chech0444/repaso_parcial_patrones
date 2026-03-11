package com.patrones.factoryMethod;

public class AnimalFactory {
    public static Animal crearAnimal(String tipo){
        if (tipo.equals("perro")) {
            return new Perro();
        }
        
        if (tipo.equals("gato")) {
            return new Gato();
        }

        return null;
    }
}
