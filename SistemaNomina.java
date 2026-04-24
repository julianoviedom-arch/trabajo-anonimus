package com.mycompany.sistemanomina;

import java.util.ArrayList;
import java.util.List;

public class SistemaNomina {

    public static void main(String[] args) {
        // Lista para manejar diferentes tipos de empleados (Polimorfismo)
        List<Empleado> nomina = new ArrayList<>();

        // 1. Empleado Asalariado: > 5 años, recibe bono 10% y bono alimentación [cite: 14, 16, 42]
        nomina.add(new EmpleadoAsalariado("Carlos Ruiz", 6, 2500000));

        // 2. Empleado por Horas: 45 horas (5 extras), tarifa $50.000 [cite: 17, 19]
        nomina.add(new EmpleadoPorHoras("Juan Perez", 2, 50000, 45));

        // 3. Empleado por Comisión: Ventas > $20M, recibe bono 3% y bono alimentación [cite: 22, 28, 42]
        nomina.add(new EmpleadoComision("Ana Gomez", 7, 1200000, 25000000));

        // 4. Empleado Temporal: Salario fijo, sin beneficios [cite: 29, 32]
        nomina.add(new EmpleadoTemporal("Luis Torres", 1, 1800000));

        System.out.println("--- REPORTE DE NÓMINA CIPA ---");
        for (Empleado emp : nomina) {
            System.out.println("----------------------------------");
            System.out.println("Empleado: " + emp.nombre);
            System.out.println("Salario Bruto: $" + emp.calcularSalarioBruto());
            System.out.println("Deducciones (4%): -$" + emp.calcularDeducciones());
            System.out.println("Salario Neto: $" + emp.calcularSalarioNeto());
        }
        System.out.println("----------------------------------");
    }
}