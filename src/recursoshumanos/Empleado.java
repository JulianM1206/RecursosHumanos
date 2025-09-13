/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

/**
 *
 * @author JULIAN MUÑOZ
 */
public abstract class Empleado {
    private int id;
    private String nombre;
    private int edad;
    private String correo;
    private int departamentoId = -1; 

    public Empleado(int id, String nombre, int edad, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public int getDepartamentoId() { return departamentoId; }
    public void setDepartamentoId(int departamentoId) { this.departamentoId = departamentoId; }

    public abstract double calcularSalario();

    public String infoBasica() {
        return "ID:" + id + " Nombre:" + nombre + " Edad:" + edad + " Correo:" + correo;
    }
}