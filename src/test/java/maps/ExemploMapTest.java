package maps;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

public class ExemploMapTest {
    @Test
    void testPutAndGet() {
        HashMap<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Um");
        assertEquals("Um", mapa.get(1));
    }

    @Test
    void testRemocao() {
        HashMap<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Um");
        mapa.remove(1);
        assertNull(mapa.get(1));
    }
}
