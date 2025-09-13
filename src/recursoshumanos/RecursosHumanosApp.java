/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class RecursosHumanosApp {
    private static List<Empleado> empleados = new ArrayList<>();
    private static List<Departamento> departamentos = new ArrayList<>();
    private static int nextEmpleadoId = 1;
    private static int nextDepartamentoId = 1;
    private static ReporteDesempeno reporte = new ReporteDesempeno();

    public static void main(String[] args) {

        empleados.add(new EmpleadoPermanente(nextEmpleadoId++, "Mariana Cortez", 28, "marianac@gmail.com", 1200, 150));
        empleados.add(new EmpleadoTemporal(nextEmpleadoId++, "Sebastian Amaya", 22, "sebastiana@gmail.com", 8.5, 160));

        departamentos.add(new Departamento(nextDepartamentoId++, "Recursos Humanos"));
        departamentos.add(new Departamento(nextDepartamentoId++, "TI"));

        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            String linea = sc.nextLine();
            int op;
            try {
                op = Integer.parseInt(linea);
            } catch (NumberFormatException ex) {
                System.out.println("Por favor escribe un numero valido");
                continue;
            }

            try {
                switch (op) {
                    case 1: listarEmpleados(); break;
                    case 2: crearEmpleado(sc); break;
                    case 3: eliminarEmpleado(sc); break;
                    case 4: listarDepartamentos(); break;
                    case 5: crearDepartamento(sc); break;
                    case 6: asignarEmpleado(sc); break;
                    case 7: generarReporteIndividual(sc); break;
                    case 8: generarReporteDepartamento(sc); break;
                    case 9: salir = true; break;
                    default: System.out.println("Opcion no valida");
                }
            } catch (Exception ex) {
                System.out.println("ERROR: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
            }
        }
        sc.close();
        System.out.println("Adios");
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENU RECURSOS HUMANOS ---");
        System.out.println("1. Listar empleados");
        System.out.println("2. Crear empleado");
        System.out.println("3. Eliminar empleado");
        System.out.println("4. Listar departamentos");
        System.out.println("5. Crear departamento");
        System.out.println("6. Asignar empleado a departamento");
        System.out.println("7. Generar reporte individual");
        System.out.println("8. Generar reporte departamento");
        System.out.println("9. Salir");
        System.out.print("Elige una opcion: ");
    }

    private static void listarEmpleados() {
        System.out.println(" Empleados ");
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados");
            return;
        }
        for (Empleado e : empleados) {
            System.out.println(e.toString());
        }
    }

    private static void crearEmpleado(Scanner sc) {
        try {
            System.out.print("Tipo (1=Permanente, 2=Temporal): ");
            int tipo = Integer.parseInt(sc.nextLine());

            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Edad: "); int edad = Integer.parseInt(sc.nextLine());
            System.out.print("Correo: "); String correo = sc.nextLine();

            if (tipo == 1) {
                System.out.print("Salario base: "); double sb = Double.parseDouble(sc.nextLine());
                System.out.print("Bono: "); double bono = Double.parseDouble(sc.nextLine());
                empleados.add(new EmpleadoPermanente(nextEmpleadoId++, nombre, edad, correo, sb, bono));
            } else if (tipo == 2) {
                System.out.print("Pago por hora: "); double ph = Double.parseDouble(sc.nextLine());
                System.out.print("Horas trabajadas: "); int hrs = Integer.parseInt(sc.nextLine());
                empleados.add(new EmpleadoTemporal(nextEmpleadoId++, nombre, edad, correo, ph, hrs));
            } else {
                System.out.println("Tipo invalido - El empleado no fue creado");
                return;
            }
            System.out.println("Empleado creado correctamente");
        } catch (NumberFormatException ex) {
            System.out.println("Entrada invalida");
        }
    }

    private static void eliminarEmpleado(Scanner sc) {
        try {
            System.out.print("ID del empleado a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            Empleado e = buscarEmpleadoPorId(id);
            if (e == null) {
                System.out.println("No existe empleado con ID " + id);
                return;
            }
            empleados.remove(e);
            for (Departamento d : departamentos) {
                if (d.getEmpleadosIds().contains(id)) {
                    try {
                        d.quitarEmpleado(e);
                    } catch (AsignacionException ex) {
                    }
                }
            }
            System.out.println("Empleado eliminado.");
        } catch (NumberFormatException ex) {
            System.out.println("ID invalido");
        }
    }

    private static void listarDepartamentos() {
        System.out.println(" Departamentos ");
        if (departamentos.isEmpty()) {
            System.out.println("No hay departamentos registrados");
            return;
        }
        for (Departamento d : departamentos) {
            System.out.println(d.toString());
        }
    }

    private static void crearDepartamento(Scanner sc) {
        System.out.print("Nombre departamento: ");
        String nombre = sc.nextLine();
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio");
            return;
        }
        departamentos.add(new Departamento(nextDepartamentoId++, nombre.trim()));
        System.out.println("Departamento creado");
    }

    private static void asignarEmpleado(Scanner sc) {
        try {
            System.out.print("ID empleado: "); int idEmp = Integer.parseInt(sc.nextLine());
            System.out.print("ID departamento: "); int idDept = Integer.parseInt(sc.nextLine());
            Empleado e = buscarEmpleadoPorId(idEmp);
            if (e == null) {
                System.out.println("Empleado no encontrado con ID " + idEmp);
                return;
            }
            Departamento d = buscarDepartamentoPorId(idDept);
            if (d == null) {
                System.out.println("Departamento no encontrado con ID " + idDept);
                return;
            }
            d.agregarEmpleado(e);
            System.out.println("Empleado asignado al departamento");
        } catch (NumberFormatException ex) {
            System.out.println("Por favor escribe numeros validos para los ID");
        } catch (AsignacionException ex) {
            System.out.println("No se puede asignar: " + ex.getMessage());
        }
    }

    private static void generarReporteIndividual(Scanner sc) {
        try {
            System.out.print("ID empleado para reporte: ");
            int id = Integer.parseInt(sc.nextLine());
            Empleado e = buscarEmpleadoPorId(id);
            if (e == null) {
                System.out.println("Empleado no encontrado con ID " + id);
                return;
            }
            String r = reporte.generarReporteIndividual(e);
            System.out.println(r);
        } catch (NumberFormatException ex) {
            System.out.println("ID invalido");
        } catch (ReporteException rex) {
            System.out.println("Error al generar reporte: " + rex.getMessage());
        }
    }

    private static void generarReporteDepartamento(Scanner sc) {
        try {
            System.out.print("ID departamento para reporte: ");
            int id = Integer.parseInt(sc.nextLine());
            Departamento d = buscarDepartamentoPorId(id);
            if (d == null) {
                System.out.println("Departamento no encontrado con ID " + id);
                return;
            }
            String r = reporte.generarReporteDepartamento(d, empleados);
            System.out.println(r);
        } catch (NumberFormatException ex) {
            System.out.println("ID invalido");
        } catch (ReporteException rex) {
            System.out.println("Error al generar reporte: " + rex.getMessage());
        }
    }

    private static Empleado buscarEmpleadoPorId(int id) {
        for (Empleado e : empleados) if (e.getId() == id) return e;
        return null;
    }

    private static Departamento buscarDepartamentoPorId(int id) {
        for (Departamento d : departamentos) if (d.getId() == id) return d;
        return null;
    }
}