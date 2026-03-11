package modelo;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class RegistroEstudiantesTest {

    @Test
    public void testRegistrarEstudiante() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        Estudiante e = new Estudiante("21500", "Juan", 4.0, 3.5);
        registro.registrarEstudiante(e);

        assertEquals(1, registro.getLista().size());
    }

    @Test
    public void testObtenerOrdenadosPorDefinitiva() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        registro.registrarEstudiante(new Estudiante("21501", "Ana", 2.0, 2.0)); // baja
        registro.registrarEstudiante(new Estudiante("21502", "Luis", 5.0, 5.0)); // alta
        registro.registrarEstudiante(new Estudiante("21503", "Pedro", 3.0, 3.0)); // media

        ArrayList<Estudiante> ordenados = registro.obtenerOrdenadosPorDefinitiva();

        assertTrue(
            ordenados.get(0).calcularNotaDefinitiva()
            <= ordenados.get(1).calcularNotaDefinitiva()
        );

        assertTrue(
            ordenados.get(1).calcularNotaDefinitiva()
            <= ordenados.get(2).calcularNotaDefinitiva()
        );
    }

    @Test
    public void testFiltrarPorNota() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        registro.registrarEstudiante(new Estudiante("21501", "Ana", 2.0, 2.0)); // < 3.5
        registro.registrarEstudiante(new Estudiante("21502", "Luis", 5.0, 5.0)); // > 3.5

        ArrayList<Estudiante> filtrados = registro.filtrarPorNota(3.5);

        assertEquals(1, filtrados.size());
        assertEquals("Luis", filtrados.get(0).getNombre());
    }

    @Test
    public void testIncrementarNotaDesarrollo() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        Estudiante e = new Estudiante("21501", "Ana", 4.8, 3.0);
        registro.registrarEstudiante(e);

        registro.incrementarNotaDesarrollo(0.5);

        // No debe pasar de 5.0
        assertEquals(5.0, e.getNotaDesarrollo());
    }

    @Test
    public void testModificarNotas() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        registro.registrarEstudiante(new Estudiante("21501", "Ana", 3.0, 3.0));

        boolean modificado = registro.modificarNotas("21501", 4.5, 4.0);

        assertTrue(modificado);

        Estudiante e = registro.getLista().get(0);
        assertEquals(4.5, e.getNotaDesarrollo());
        assertEquals(4.0, e.getNotaMatematica());
    }

    @Test
    public void testModificarNotasCodigoInexistente() {

        RegistroEstudiantes registro = new RegistroEstudiantes();

        boolean resultado = registro.modificarNotas("99999", 4.0, 4.0);

        assertFalse(resultado);
    }
}