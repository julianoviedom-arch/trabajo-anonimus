package com.mycompany.sistemanomina;

public class EmpleadoComision extends Empleado {
    private double salarioBase;
    private double ventas;

    public EmpleadoComision(String nombre, int años, double base, double ventas) {
        super(nombre, años);
        this.salarioBase = base;
        // Validación: Ventas no pueden ser menores a $0 [cite: 50]
        this.ventas = Math.max(0, ventas);
    }

    @Override
    public double calcularSalarioBruto() {
        double total = salarioBase + (ventas * 0.05); // Supongamos 5% comisión estándar [cite: 27]
        if (ventas > 20000000) {
            total += ventas * 0.03; // Bono adicional del 3% 
        }
        total += 1000000; // Bono alimentación por ser permanente [cite: 41, 42]
        return total;
    }
}