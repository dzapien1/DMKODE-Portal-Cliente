package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ProyectoTest {

    @Test
    public void testActualizarProgreso() {
        Proyecto dmkodeProject = new Proyecto("Sistema Centralizado");
        dmkodeProject.actualizarProgreso(50);
        
        // Verifica que el progreso sea realmente 50% 
        assertEquals(50, dmkodeProject.getProgreso(), "El progreso debe ser 50");
    }
}