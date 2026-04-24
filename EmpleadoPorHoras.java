package com.mycompany.sistemanomina;

/**
 * Gestiona el pago por horas y recargos por tiempo extra.
 */
public class EmpleadoPorHoras extends Empleado {
    private double tarifaHora;
    private double horasTrabajadas;

    public EmpleadoPorHoras(String nombre, int años, double tarifa, double horas) {
        super(nombre, años);
        this.tarifaHora = tarifa;
        // Validación: Horas no pueden ser negativas. [cite: 48]
        this.horasTrabajadas = Math.max(0, horas);
    }

    @Override
    public double calcularSalarioBruto() {
        if (horasTrabajadas <= 40) {
            return horasTrabajadas * tarifaHora;
        } else {
            // Regla: Horas extra (>40) pagadas a 1.5x. [cite: 19]
            double extras = horasTrabajadas - 40;
            return (40 * tarifaHora) + (extras * tarifaHora * 1.5);
        }
    }
}