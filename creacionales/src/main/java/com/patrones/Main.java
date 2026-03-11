package com.patrones;

import com.patrones.factoryMethod.Animal;
import com.patrones.factoryMethod.AnimalFactory;
import com.patrones.singleton.*;;

public class Main {

    public static void main(String[] args) {

        // Singleton

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        if (s1 == s2) {
            System.out.println("Es la misma instancia");
        }

        // Factory Method

        Animal a1 = AnimalFactory.crearAnimal("perro");
        Animal a2 = AnimalFactory.crearAnimal("gato");

        a1.sonido();
        a2.sonido();

    }
}