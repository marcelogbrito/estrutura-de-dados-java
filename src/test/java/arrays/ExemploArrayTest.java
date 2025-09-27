package arrays;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExemploArrayTest {
    @Test
    void testSubstituicao() {
        int[] numeros = {1, 2, 3};
        numeros[1] = 99;
        assertEquals(99, numeros[1]);
    }

    @Test
    void testRemocaoLogica() {
        int[] numeros = {1, 2, 3};
        numeros[2] = 0;
        assertEquals(0, numeros[2]);
    }
}
