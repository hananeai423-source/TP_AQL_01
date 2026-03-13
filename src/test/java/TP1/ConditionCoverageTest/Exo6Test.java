package TP1.ConditionCoverageTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import TP1.FizzBuzz;
public class Exo6Test {

    @Test
    public void testFizz() {
        // Divisible par 3 uniquement

        assertEquals("Fizz", FizzBuzz.fizzBuzz(9));
    }

    @Test
    public void testBuzz() {
        // Divisible par 5 uniquement
        assertEquals("Buzz", FizzBuzz.fizzBuzz(5));

    }

    @Test
    public void testFizzBuzz() {
        // Divisible par 3 et 5
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));

        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(45));
    }

    @Test
    public void testNumber() {
        // Non divisible par 3 ni 5

        assertEquals("7", FizzBuzz.fizzBuzz(7));
    }

    @Test
    public void testInvalid() {
        // Valeurs invalides (<=1) : exception attendue
        assertThrows(IllegalArgumentException.class, () -> FizzBuzz.fizzBuzz(0));
        assertThrows(IllegalArgumentException.class, () -> FizzBuzz.fizzBuzz(-5));

    }
}

