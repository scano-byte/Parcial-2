package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import app.Cargo;
import app.Empleado;

public class EmpleadoTest {

    // Casos válidos
    @Test
    void crearEmpleado_Valido_V1() {
        Empleado e = new Empleado("Ana María", Cargo.DESARROLLADOR, 15000.0);
        assertEquals("Ana María", e.getNombre());
        assertEquals(Cargo.DESARROLLADOR, e.getCargo());
        assertEquals(15000.0, e.getSalario());
    }

    @Test
    void crearEmpleado_Valido_V2() {
        Empleado e = new Empleado("Juan Pérez", Cargo.DISENADORA, 20000.5);
        assertEquals("Juan Pérez", e.getNombre());
        assertEquals(Cargo.DISENADORA, e.getCargo());
        assertEquals(20000.5, e.getSalario());
    }

    @Test
    void crearEmpleado_Valido_V3() {
        Empleado e = new Empleado("María del Carmen", Cargo.GERENTE, 30000);
        assertEquals("María del Carmen", e.getNombre());
        assertEquals(Cargo.GERENTE, e.getCargo());
        assertEquals(30000, e.getSalario());
    }

    // Casos no válidos
    @Test
    void crearEmpleado_NoValido_N1_nombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("", Cargo.DESARROLLADOR, 18000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N2_nombreUnaPalabra() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Ana", Cargo.DISENADORA, 18000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N3_nombreSoloEspacios() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("   ", Cargo.GERENTE, 20000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N4_cargoNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Pedro García", null, 20000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N6_salarioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Laura Ruiz", Cargo.DESARROLLADOR, -1000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N7_salarioCero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Laura Ruiz", Cargo.DESARROLLADOR, 0);
        });
    }

    @Test
    void crearEmpleado_NoValido_N8_salarioInferiorConvenio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Laura Ruiz", Cargo.DESARROLLADOR, 14999.99);
        });
    }

    @Test
    void crearEmpleado_NoValido_N9_nombreNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado(null, Cargo.GERENTE, 20000);
        });
    }

    @Test
    void crearEmpleado_NoValido_N10_salarioNaN() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Ana Maria", Cargo.DISENADORA, Double.NaN);
        });
    }
}
