package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    @Test
    public void testCalcularNotaDefinitiva() {
        Estudiante e = new Estudiante("22000", "Ana", 4.0, 3.0);
        double esperado = 4.0 * 0.55 + 3.0 * 0.45;
        assertEquals(esperado, e.calcularNotaDefinitiva(), 0.01);
    }

    @Test
    public void testAprueba() {
        Estudiante e = new Estudiante("22001", "Luis", 4.0, 4.0);
        assertTrue(e.aprueba());
    }

    @Test
    public void testNoAprueba() {
        Estudiante e = new Estudiante("22002", "Carlos", 2.0, 3.0);
        assertFalse(e.aprueba());
    }

    @Test
    public void testIncrementarNotaDesarrolloNoSuperaCinco() {
        Estudiante e = new Estudiante("22003", "Maria", 4.8, 3.0);
        e.incrementarNotaDesarrollo(0.5);
        assertEquals(5.0, e.getNotaDesarrollo(), 0.01);
    }
}