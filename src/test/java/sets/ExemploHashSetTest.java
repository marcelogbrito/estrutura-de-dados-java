package sets;

import org.junit.jupiter.api.Test;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

public class ExemploHashSetTest {
    @Test
    void testAdicaoSemDuplicidade() {
        HashSet<String> set = new HashSet<>();
        set.add("A");
        set.add("A");
        assertEquals(1, set.size());
    }

    @Test
    void testRemocao() {
        HashSet<String> set = new HashSet<>();
        set.add("A");
        set.remove("A");
        assertFalse(set.contains("A"));
    }
}
