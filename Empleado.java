package app;

/**
 * Representa un empleado de la empresa.
 * <p>
 * Contiene los datos básicos: nombre completo, cargo (enum {@link Cargo}) y salario.
 * Las instancias validan los valores en el constructor y en los setters según las
 * reglas de negocio (nombre con al menos dos palabras, cargo no nulo, salario >= convenio).
 */
class Empleado {

    /** Nombre completo del empleado. Debe contener al menos dos palabras. */
    private String nombre;

    /** Cargo profesional del empleado (enum {@link Cargo}). */
    private Cargo cargo;

    /** Salario del empleado (valor numérico, >= {@link ConstantesUI#CONVENIO_SALARIAL}). */
    private double salario;

    /**
     * Crea un nuevo empleado validando los parámetros.
     *
     * @param nombre nombre completo (no nulo, al menos dos palabras)
     * @param cargo  cargo profesional (no nulo)
     * @param salario salario (numérico, finito y >= convenio salarial)
     * @throws IllegalArgumentException si algún parámetro no cumple las restricciones
     */
    public Empleado(String nombre, Cargo cargo, double salario) {
        setNombre(nombre);
        setCargo(cargo);
        setSalario(salario);
    }

    /**
     * Devuelve el nombre completo del empleado.
     *
     * @return el nombre del empleado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del empleado.
     *
     * Reglas: no puede ser nulo, tras aplicar trim no puede quedar vacío y debe contener
     * al menos dos palabras separadas por espacios.
     *
     * @param nombre nombre a establecer
     * @throws IllegalArgumentException cuando el nombre es nulo o no cumple las reglas
     */
    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("Nombre inválido: nulo");
        }
        String trimmed = nombre.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Nombre inválido: debe contener al menos dos palabras.");
        }
        String[] tokens = trimmed.split("\\s+");
        if (tokens.length < 2) {
            throw new IllegalArgumentException("Nombre inválido: debe contener al menos dos palabras.");
        }
        this.nombre = trimmed;
    }

    /**
     * Devuelve el cargo del empleado.
     *
     * @return el cargo como {@link Cargo}
     */
    public Cargo getCargo() {
        return cargo;
    }

    /**
     * Establece el cargo del empleado. No puede ser nulo.
     *
     * @param cargo cargo a asignar
     * @throws IllegalArgumentException si el cargo es nulo
     */
    public void setCargo(Cargo cargo) {
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo inválido: valor no autorizado.");
        }
        this.cargo = cargo;
    }

    /**
     * Devuelve el salario actual del empleado.
     *
     * @return salario del empleado
     */
    public double getSalario() {
        return salario;
    }

    /**
     * Establece el salario del empleado.
     *
     * Reglas: debe ser un número finito y no inferior a {@link ConstantesUI#CONVENIO_SALARIAL}.
     *
     * @param salario nuevo salario
     * @throws IllegalArgumentException si el salario no es numérico/finito o es inferior al convenio
     */
    public void setSalario(double salario) {
        if (Double.isNaN(salario) || Double.isInfinite(salario)) {
            throw new IllegalArgumentException("Salario inválido: debe ser numérico y finito.");
        }
        if (salario < ConstantesUI.CONVENIO_SALARIAL) {
            throw new IllegalArgumentException("Salario inválido: debe ser >= " + ConstantesUI.CONVENIO_SALARIAL);
        }
        this.salario = salario;
    }

    /**
     * Representación textual del empleado, construida a partir de las constantes de UI.
     *
     * @return representación en texto del empleado
     */
    @Override
    public String toString() {
        return ConstantesUI.EMPLEADO_TO_STRING_INI +
            ConstantesUI.EMPLEADO_TO_STRING_NOMBRE + nombre + '\'' +
            ConstantesUI.EMPLEADO_TO_STRING_CARGO + (cargo != null ? cargo.toString() : "") + '\'' +
            ConstantesUI.EMPLEADO_TO_STRING_SALARIO + salario +
            ConstantesUI.EMPLEADO_TO_STRING_END;
    }
}
