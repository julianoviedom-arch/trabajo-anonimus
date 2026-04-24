package com.mycompany.sistemanomina;

public class EmpleadoTemporal extends Empleado {
    private double salarioFijo;

    public EmpleadoTemporal(String nombre, int añosEmpresa, double salarioFijo) {
        super(nombre, añosEmpresa);
        this.salarioFijo = salarioFijo;
    }

    @Override
    public double calcularSalarioBruto() {
        // Regla: No aplican bonos ni beneficios adicionales [cite: 32]
        return salarioFijo;
    }
}