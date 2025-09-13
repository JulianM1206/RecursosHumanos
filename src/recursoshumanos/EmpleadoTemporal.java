/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class EmpleadoTemporal extends Empleado {
    private double pagoPorHora;
    private int horasTrabajadas;

    public EmpleadoTemporal(int id, String nombre, int edad, String correo, double pagoPorHora, int horasTrabajadas) {
        super(id, nombre, edad, correo);
        this.pagoPorHora = pagoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getPagoPorHora() { return pagoPorHora; }
    public void setPagoPorHora(double pagoPorHora) { this.pagoPorHora = pagoPorHora; }
    public int getHorasTrabajadas() { return horasTrabajadas; }
    public void setHorasTrabajadas(int horasTrabajadas) { this.horasTrabajadas = horasTrabajadas; }

    @Override
    public double calcularSalario() {
        return pagoPorHora * horasTrabajadas;
    }

    @Override
    public String toString() {
        return "(Temporal) " + infoBasica() + " Salario:" + calcularSalario();
    }
}