package app;

import java.util.Scanner;

public class SistemaGestionEmpleados {

    public static void main(String[] args) {
        // Crear estructura de gestión de empleados con capacidad inicial
        Empleados empleados = new Empleados(ConstantesUI.CAPACIDAD_INICIAL);

    // Dar de alta los 3 empleados (usar el nuevo método darAlta)
    empleados.darAlta(new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 50000));
    empleados.darAlta(new Empleado("María López", Cargo.DISENADORA, 45000));
    empleados.darAlta(new Empleado("Pedro García", Cargo.GERENTE, 60000));

        Scanner scanner = new Scanner(System.in);
        System.out.print(ConstantesUI.PETICION_PORCENTAJE);
        double porcentaje = scanner.nextDouble();

        // Usar el método de la clase Empleados
        empleados.aumentarSalario(porcentaje);

        System.out.println(ConstantesUI.TITULO_LISTA_EMPLEADOS);
        empleados.mostrarListado();

        scanner.close();
    }
}
