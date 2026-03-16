package app;

/**
 * Enumeración de los cargos profesionales válidos en la empresa.
 *
 * Cada constante contiene una etiqueta legible (utilizada en pantalla) definida en {@link ConstantesUI}.
 */
public enum Cargo {
    /** Desarrollador */
    DESARROLLADOR(ConstantesUI.CARGO_DESARROLLADOR),

    /** Diseñadora */
    DISENADORA(ConstantesUI.CARGO_DISENADORA),

    /** Gerente */
    GERENTE(ConstantesUI.CARGO_GERENTE);

    private final String etiqueta;

    Cargo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /**
     * Etiqueta legible del cargo (para mostrar en UI).
     *
     * @return etiqueta legible
     */
    @Override
    public String toString() {
        return etiqueta;
    }
}
