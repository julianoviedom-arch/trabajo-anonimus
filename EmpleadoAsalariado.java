package com.mycompany.sistemanomina;

/**
 * Representa empleados con salario fijo y beneficios por antigüedad.
 */
public class EmpleadoAsalariado extends Empleado {
    private double salarioFijo;

    public EmpleadoAsalariado(String nombre, int añosEmpresa, double salarioFijo) {
        super(nombre, añosEmpresa);
        this.salarioFijo = salarioFijo;
    }

    @Override
    public double calcularSalarioBruto() {
        double total = salarioFijo;
        
        // Regla: Bono del 10% si lleva > 5 años. [cite: 16]
        if (this.añosEmpresa > 5) {
            total += salarioFijo * 0.10;
        }
        
        // Regla: Bono Alimentación mensual para permanentes. [cite: 42]
        total += 1000000;
        
        return total;
    }
}