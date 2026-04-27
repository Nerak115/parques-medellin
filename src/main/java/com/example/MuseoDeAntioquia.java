package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    private String nombre;
    private String horarioApertura;
    private String horarioCierre;

    public MuseoDeAntioquia() {
        this.nombre          = "Museo de Antioquia";
        this.horarioApertura = "10:00 AM";
        this.horarioCierre   = "5:30 PM";
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void mostrarHorario() {
        System.out.println("Lugar: " + nombre);
        System.out.println("Horario: " + horarioApertura + " - " + horarioCierre);
    }

    @Override
    public String obtenerRequisitosEntrada() {
        return "Boleta pagada (descuento para estudiantes con carné)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Recorriendo las obras de Fernando Botero y colecciones permanentes...");
    }
}
