package com.mycompany.sistemanomina;

import org.junit.Test;
import static org.junit.Assert.*;

public class EmpleadoAsalariadoIT {

    @Test
    public void testCalculoAsalariadoConBono() {
        // Regla: Salario 2.5M + Bono 10% (>5 años) + 1M alimentación = 3.75M bruto [cite: 16, 42]
        EmpleadoAsalariado emp = new EmpleadoAsalariado("Carlos", 6, 2500000);
        double brutoEsperado = 3750000;
        assertEquals("El cálculo del salario bruto con bono es incorrecto", brutoEsperado, emp.calcularSalarioBruto(), 0.1);
    }

    @Test
    public void testDeduccionObligatoria() {
        // Regla: Deducción del 4% sobre el bruto [cite: 35]
        EmpleadoTemporal emp = new EmpleadoTemporal("Luis", 1, 1000000);
        // Bruto: 1,000,000 -> Deducción 4%: 40,000
        assertEquals(40000, emp.calcularDeducciones(), 0.1);
    }
    
    @Test
    public void testValidacionSalarioNoNegativo() {
        // Regla: Ningún empleado puede tener un salario neto negativo [cite: 47]
        EmpleadoPorHoras emp = new EmpleadoPorHoras("Prueba", 1, 0, 0);
        assertTrue("El salario neto no debe ser menor a cero", emp.calcularSalarioNeto() >= 0);
    }
}