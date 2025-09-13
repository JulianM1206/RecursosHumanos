/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class Departamento {
    private int id;
    private String nombre;
    private List<Integer> empleadosIds;

    public Departamento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.empleadosIds = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Integer> getEmpleadosIds() { return empleadosIds; }

    public void agregarEmpleado(Empleado e) throws AsignacionException {
        if (e == null) throw new AsignacionException("Empleado nulo");
        if (empleadosIds.contains(e.getId())) {
            throw new AsignacionException("El empleado ya asignado a este departamento");
        }
        empleadosIds.add(e.getId());
        e.setDepartamentoId(this.id);
    }

    public void quitarEmpleado(Empleado e) throws AsignacionException {
        if (e == null) throw new AsignacionException("Empleado nulo");
        if (!empleadosIds.contains(e.getId())) {
            throw new AsignacionException("El empleado no pertenece a este departamento");
        }
        empleadosIds.remove(Integer.valueOf(e.getId()));
        e.setDepartamentoId(-1);
    }

    @Override
    public String toString() {
        return "Depto[" + id + "] " + nombre + " (empleados: " + empleadosIds.size() + ")";
    }
}