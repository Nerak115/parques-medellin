package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Crear un ArrayList de EspacioCultural
        ArrayList<EspacioCultural> espacios = new ArrayList<>();

        // Agregar una instancia de cada lugar
        espacios.add(new JardinBotanico());
        espacios.add(new MuseoDeAntioquia());
        espacios.add(new ParqueExplora());

        // Ciclo for-each para mostrar la información de todos los lugares
        for (EspacioCultural espacio : espacios) {
            espacio.mostrarHorario();
            System.out.println("Requisito: " + espacio.obtenerRequisitosEntrada());
            espacio.realizarActividadPrincipal();
            System.out.println("--------------------------------------------------");
        }
    }
}
