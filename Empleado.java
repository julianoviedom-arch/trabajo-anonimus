package com.mycompany.sistemanomina;

/**
 * Clase abstracta que define la estructura base para todos los empleados.
 * Aplica el principio de Abierto/Cerrado (SOLID) al permitir extensiones.
 */
public abstract class Empleado {
    protected String nombre;
    protected int añosEmpresa;

    public Empleado(String nombre, int añosEmpresa) {
        this.nombre = nombre;
        this.añosEmpresa = añosEmpresa;
    }

    /**
     * Calcula el salario bruto según el tipo de contrato.
     * @return monto total antes de deducciones.
     */
    public abstract double calcularSalarioBruto();

    /**
     * Calcula las deducciones obligatorias (Salud y Pensión 4%). [cite: 35]
     */
    public double calcularDeducciones() {
        return calcularSalarioBruto() * 0.04;
    }

    /**
     * Calcula el salario final a pagar.
     * Validación: El salario neto nunca puede ser negativo. [cite: 47]
     */
    public double calcularSalarioNeto() {
        double neto = calcularSalarioBruto() - calcularDeducciones();
        return Math.max(0, neto);
    }
}