package vista;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VistaTest {

    @Test
    public void testVistaSeCrea() {
        Vista v = new Vista();
        assertNotNull(v);
    }
}