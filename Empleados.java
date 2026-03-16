package app;

/**
 * Clase encargada de gestionar un conjunto de {@link Empleado}.
 * <p>
 * Proporciona operaciones básicas: dar de alta, listar y aumentar salario de todos los empleados.
 */
public class Empleados {

    /**
     * Array público que contiene las referencias a los empleados.
     * <p>
     * Nota: la petición original solicitó que el atributo se llamara `lista` y fuera accesible
     * como `empleados.lista`. Para mantener ese requisito se expone como público, aunque
     * en diseño más estricto debería ser privado y accederse mediante métodos.
     */
    public Empleado[] lista;

    /** Número de empleados actualmente dados de alta en la lista. */
    private int count = 0;

    /**
     * Crea una nueva instancia con la capacidad inicial indicada.
     *
     * @param capacidad capacidad inicial del array
     */
    public Empleados(int capacidad) {
        this.lista = new Empleado[capacidad];
    }

    /**
     * Da de alta un nuevo empleado en la lista. Si el array está lleno se redimensiona.
     *
     * @param empleado empleado a añadir (se espera no nulo)
     */
    public void darAlta(Empleado empleado) {
        if (count >= lista.length) {
            // ampliar capacidad (doblar)
            Empleado[] nueva = new Empleado[lista.length * ConstantesUI.REDIMENSION_MULTIPLICADOR + ConstantesUI.REDIMENSION_OFFSET];
            System.arraycopy(lista, 0, nueva, 0, lista.length);
            lista = nueva;
        }
        lista[count++] = empleado;
    }

    /**
     * Muestra por la salida estándar el listado de empleados actualmente registrados.
     */
    public void mostrarListado() {
        for (Empleado e : lista) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    /**
     * Aumenta el salario de todos los empleados en el porcentaje indicado.
     *
     * @param porcentaje porcentaje de aumento (por ejemplo, 10 para +10%)
     */
    public void aumentarSalario(double porcentaje) {
        for (Empleado e : lista) {
            if (e != null) {
                double nuevoSalario = e.getSalario() * (1 + porcentaje / 100);
                e.setSalario(nuevoSalario);
            }
        }
    }

    /**
     * Devuelve el array subyacente de empleados.
     *
     * @return el array `lista` (puede contener elementos nulos si hay capacidad sobrante)
     */
    public Empleado[] getLista() {
        return lista;
    }
}
