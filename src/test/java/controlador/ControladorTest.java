package controlador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControladorTest {

    @Test
    public void testControladorSeCreaCorrectamente() {
        Controlador c = new Controlador();
        assertNotNull(c);
    }
}