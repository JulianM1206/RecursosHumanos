/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class EmpleadoPermanente extends Empleado {
    private double salarioBase;
    private double bono;

    public EmpleadoPermanente(int id, String nombre, int edad, String correo, double salarioBase, double bono) {
        super(id, nombre, edad, correo);
        this.salarioBase = salarioBase;
        this.bono = bono;
    }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    public double getBono() { return bono; }
    public void setBono(double bono) { this.bono = bono; }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }

    @Override
    public String toString() {
        return "(Permanente) " + infoBasica() + " Salario:" + calcularSalario();
    }
}