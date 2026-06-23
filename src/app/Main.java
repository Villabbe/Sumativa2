package app;

import java.util.ArrayList;
import model.Empleado;
import service.Gestion;
import util.LectorEmpleados;

public class Main {

    public static void main(String[] args) {

        Gestion gestion = new Gestion();
        LectorEmpleados lector = new LectorEmpleados();

        //CARGA DE DATOS DESDE ARCHIVO TXT
        lector.cargarEmpleados("resources/colaboradores.txt", gestion);

        System.out.println("=== LLANQUIHUE TOUR EMPLEADOS ===");
        System.out.println("Empleados cargados: " + gestion.listarEmpleados().size());

        System.out.println();

        //------------------------------ Listar empleados
        System.out.println("=== LISTADO DE EMPLEADOS ===");
        for (Empleado empleado : gestion.listarEmpleados()) {
            System.out.println(empleado);
            System.out.println();
        }

        System.out.println();

        //------------------------------ Filtrar empleados por cargo
        System.out.println("=== FILTRO POR CARGO ===");
        ArrayList<Empleado> empleadosFiltrados = gestion.filtrarEmpleadosPorCargo("Guia Turistico");

        if (empleadosFiltrados.size() > 0) {
            for (Empleado empleado : empleadosFiltrados) {
                System.out.println(empleado);
                System.out.println();
            }
        } else {
            System.out.println("No se encontraron empleados con ese cargo.");
        }
    }
}
