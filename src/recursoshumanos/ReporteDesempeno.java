/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class ReporteDesempeno {
    private Random rnd = new Random();

    public ReporteDesempeno() { }

    public String generarReporteIndividual(Empleado e) throws ReporteException {
        if (e == null) throw new ReporteException("Empleado nulo recibido en generarReporteIndividual");
        int asistencia = rnd.nextInt(21) + 80;
        int productividad = rnd.nextInt(51) + 50;
        int calidad = rnd.nextInt(41) + 60;
        double puntaje = (asistencia * 0.3) + (productividad * 0.4) + (calidad * 0.3);

        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE INDIVIDUAL\n");
        sb.append("Empleado: ").append(e.getNombre()).append(" (ID:").append(e.getId()).append(")\n");
        sb.append("Asistencia: ").append(asistencia).append("\n");
        sb.append("Productividad: ").append(productividad).append("\n");
        sb.append("Calidad: ").append(calidad).append("\n");
        sb.append(String.format("Puntaje final: %.2f\n", puntaje));
        return sb.toString();
    }

    public String generarReporteDepartamento(Departamento d, List<Empleado> listaEmpleados) throws ReporteException {
        if (d == null) throw new ReporteException("Departamento nulo recibido en generarReporteDepartamento");
        List<Empleado> empDepto = new ArrayList<>();
        for (Empleado e : listaEmpleados) {
            if (e.getDepartamentoId() == d.getId()) empDepto.add(e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DEPARTAMENTO\n");
        sb.append("Departamento: ").append(d.getNombre()).append(" (ID:").append(d.getId()).append(")\n");
        sb.append("Total empleados: ").append(empDepto.size()).append("\n\n");
        for (Empleado e : empDepto) {
            sb.append(generarReporteIndividual(e)).append("\n");
        }
        return sb.toString();
    }
}