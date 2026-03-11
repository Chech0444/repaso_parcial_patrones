package com.patrones.singleton;

public class Singleton {

    // instancia única
    private static Singleton instancia;

    // constructor privado
    private Singleton() {
        System.out.println("Se creó el objeto Singleton");
    }

    // método para obtener la instancia
    public static Singleton getInstance() {
        if (instancia == null) {
            instancia = new Singleton();
        }
        return instancia;
    }

}
