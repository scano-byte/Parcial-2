package app;

public final class ConstantesUI {
    private ConstantesUI() {}

    public static final String PETICION_PORCENTAJE = "Introduzca el porcentaje de aumento de salario: ";
    public static final String TITULO_LISTA_EMPLEADOS = "Lista de Empleados:";

    // Formato toString de Empleado
    public static final String EMPLEADO_TO_STRING_INI = "Empleado{";
    public static final String EMPLEADO_TO_STRING_NOMBRE = "nombre='";
    public static final String EMPLEADO_TO_STRING_CARGO = ", cargo='";
    public static final String EMPLEADO_TO_STRING_SALARIO = ", salario=";
    public static final String EMPLEADO_TO_STRING_END = "}";

    // Valores por defecto / números mágicos
    public static final int CAPACIDAD_INICIAL = 3;
    public static final int REDIMENSION_MULTIPLICADOR = 2;
    public static final int REDIMENSION_OFFSET = 1;

    // Convenio salarial mínimo aceptable
    public static final double CONVENIO_SALARIAL = 15000.0;

    // Etiquetas para cargos (usadas en pantalla)
    public static final String CARGO_DESARROLLADOR = "Desarrollador";
    public static final String CARGO_DISENADORA = "Diseñadora";
    public static final String CARGO_GERENTE = "Gerente";
}
