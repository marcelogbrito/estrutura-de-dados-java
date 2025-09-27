import collections.ExemploArrayList;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class ExemploArrayListTest {
    @Test
    void testAdicao() {
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A");
        assertEquals(1, lista.size());
        assertEquals("A", lista.get(0));
    }

    @Test
    void testRemocao() {
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.remove("A");
        assertEquals(1, lista.size());
        assertEquals("B", lista.get(0));
    }

    @Test
    void testAlteracao() {
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A");
        lista.set(0, "Z");
        assertEquals("Z", lista.get(0));
    }
}
