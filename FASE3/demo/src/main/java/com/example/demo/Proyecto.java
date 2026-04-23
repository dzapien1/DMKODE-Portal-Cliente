package com.example.demo;

public class Proyecto {
    private String nombre;
    private int progreso; // Representa el porcentaje de avance 
    private String estatus;

    public Proyecto(String nombre) {
        this.nombre = nombre;
        this.progreso = 0;
        this.estatus = "Iniciado";
    }

    public void actualizarProgreso(int nuevoProgreso) {
        if (nuevoProgreso >= 0 && nuevoProgreso <= 100) {
            this.progreso = nuevoProgreso;
        }
    }

    public int getProgreso() {
        return progreso;
    }
    
    public String getNombre() {
        return nombre;
    }
}