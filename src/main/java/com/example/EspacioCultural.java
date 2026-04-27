package com.example;

public interface EspacioCultural {

    /**
     * Imprime a qué hora abre y cierra el lugar.
     */
    void mostrarHorario();

    /**
     * Devuelve qué se necesita para entrar.
     * Ej: "Documento original", "Boleta pagada", "Entrada libre"
     */
    String obtenerRequisitosEntrada();

    /**
     * Imprime qué se hace en el lugar.
     * Ej: "Ver el Orquideórama", "Interactuar con experimentos"
     */
    void realizarActividadPrincipal();
}
