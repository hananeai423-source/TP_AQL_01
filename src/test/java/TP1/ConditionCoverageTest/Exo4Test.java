package TP1.ConditionCoverageTest;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import TP1.QuadraticEquation;
import TP1.QuadraticEquationCorrection;
public class Exo4Test {

    @Test
    public void testTwoSolutions() {
        double[] result = QuadraticEquationCorrection.solve(1, -3, 2);
        assertNotNull(result);
        assertEquals(2, result.length);
        assertEquals(2.0, result[0], 0.0001);
        assertEquals(1.0, result[1], 0.0001);
    }

    @Test
    public void testOneSolution() {
        double[] result = QuadraticEquationCorrection.solve(1, 2, 1);
        assertNotNull(result);
        assertEquals(1, result.length);
        assertEquals(-1.0, result[0], 0.0001);
    }

    @Test
    public void testNoSolution() {
        double[] result = QuadraticEquationCorrection.solve(1, 0, 1);
        assertNull(result);
    }

    @Test
    public void testInvalidA() {
        assertThrows(IllegalArgumentException.class, () -> {
            QuadraticEquationCorrection.solve(0, 2, 1);
        });
    }
}