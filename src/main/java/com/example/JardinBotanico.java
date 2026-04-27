package com.example;

public class JardinBotanico implements EspacioCultural {

    private String nombre;
    private String horarioApertura;
    private String horarioCierre;

    public JardinBotanico() {
        this.nombre          = "Jardín Botánico";
        this.horarioApertura = "9:00 AM";
        this.horarioCierre   = "4:30 PM";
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
        return "Entrada libre (algunos eventos requieren registro)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Caminando por el Bosque Tropical...");
    }
}
