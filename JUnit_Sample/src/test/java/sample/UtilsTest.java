package sample;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {

    @Test
    void testConcatWords() {
        assertEquals("HolaMundo", Utils.concatWords(new String[]{"Hola", "Mundo"}));
        assertEquals("", Utils.concatWords(null));
        assertEquals("", Utils.concatWords(new String[]{}));
    }

    @Test
    void testComputeFactorial() {
        assertEquals("1", Utils.computeFactorial(1));
        assertEquals("120", Utils.computeFactorial(5));
    }

    @Test
    void testComputeFactorialException() {
        assertThrows(IllegalArgumentException.class, () -> {
            Utils.computeFactorial(0);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Utils.computeFactorial(-3);
        });
    }

    @Test
    void testNormalizeWord() {
        assertEquals("hola", Utils.normalizeWord("HOLA"));
        assertNull(Utils.normalizeWord(null));
    }
}