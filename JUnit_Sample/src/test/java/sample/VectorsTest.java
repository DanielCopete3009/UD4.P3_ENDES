package sample;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VectorsTest {

    @Test
    void testEqual() {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        assertTrue(Vectors.equal(a, b));
    }

    @Test
    void testScalarMultiplication() {
        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};

        assertEquals(32, Vectors.scalarMultiplication(a, b));
    }

    @Test
    void testScalarMultiplicationException() {
        assertThrows(IllegalArgumentException.class, () -> {
            Vectors.scalarMultiplication(null, null);
        });
    }
}