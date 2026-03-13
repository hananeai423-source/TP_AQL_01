package TP1.LineCoverageTest;



import static org.junit.jupiter.api.Assertions.*;

import TP1.BinarySearchCorrection;
import org.junit.jupiter.api.Test;
import TP1.BinarySearch;
import TP1.BinarySearchCorrection;
public class Exo3Test {

    @Test
    public void testElementPresent() {
        int[] array = {1, 3, 5, 7, 9};
        int result = BinarySearchCorrection.binarySearch(array, 5);
        assertEquals(2, result);
    }

    @Test
    public void testElementNotPresent() {
        int[] array = {1, 3, 5, 7, 9};
        int result = BinarySearchCorrection.binarySearch(array, 4);
        assertEquals(-1, result);
    }

    @Test
    public void testFirstElement() {
        int[] array = {1, 3, 5, 7, 9};
        int result = BinarySearchCorrection.binarySearch(array, 1);
        assertEquals(0, result);
    }

    @Test
    public void testLastElement() {
        int[] array = {1, 3, 5, 7, 9};
        int result = BinarySearchCorrection.binarySearch(array, 9);
        assertEquals(4, result);
    }

    @Test
    public void testSingleElementArray() {
        int[] array = {5};
        int result = BinarySearchCorrection.binarySearch(array, 5);
        assertEquals(0, result);
    }

    @Test
    public void testEmptyArray() {
        int[] array = {};
        int result = BinarySearchCorrection.binarySearch(array, 5);
        assertEquals(-1, result);
    }

    @Test
    public void testNullArray() {
        assertThrows(NullPointerException.class, () -> {
            BinarySearchCorrection.binarySearch(null, 5);
        });
    }
}