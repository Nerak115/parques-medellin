package com.example;

public class ParqueExplora implements EspacioCultural {

    private String nombre;
    private String horarioApertura;
    private String horarioCierre;

    public ParqueExplora() {
        this.nombre          = "Parque Explora";
        this.horarioApertura = "8:00 AM";
        this.horarioCierre   = "6:00 PM";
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
        return "Boleta pagada (acceso al acuario requiere tiquete adicional)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Interactuando con experimentos de ciencia y tecnología...");
    }
}
