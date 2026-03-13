package TP1.ConditionCoverageTest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import TP1.RomanNumeral;
import TP1.RomanNumeralCorrection;
public class Exo5Test {

    @Test
    void testSimpleValues() {
        assertEquals("I", RomanNumeralCorrection.toRoman(1));
        assertEquals("II", RomanNumeralCorrection.toRoman(2));
        assertEquals("III", RomanNumeralCorrection.toRoman(3));
        assertEquals("V", RomanNumeralCorrection.toRoman(5));
    }

    @Test
    void testSubtractiveCases() {
        assertEquals("IV", RomanNumeralCorrection.toRoman(4));
        assertEquals("IX", RomanNumeralCorrection.toRoman(9));
        assertEquals("XL", RomanNumeralCorrection.toRoman(40));
        assertEquals("XC", RomanNumeralCorrection.toRoman(90));
        assertEquals("CD", RomanNumeralCorrection.toRoman(400));
        assertEquals("CM", RomanNumeralCorrection.toRoman(900));
    }

    @Test
    void testCompositeNumbers() {
        assertEquals("VIII", RomanNumeralCorrection.toRoman(8));
        assertEquals("XIII", RomanNumeralCorrection.toRoman(13));
        assertEquals("XXVII", RomanNumeralCorrection.toRoman(27));
        assertEquals("LVIII", RomanNumeralCorrection.toRoman(58));
    }

    @Test
    void testLargeNumbers() {
        assertEquals("M", RomanNumeralCorrection.toRoman(1000));
        assertEquals("MCMXCIV", RomanNumeralCorrection.toRoman(1994));
        assertEquals("MMMCMXCIX", RomanNumeralCorrection.toRoman(3999));
    }

    @Test
    void testInvalidNumbers() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(0));
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(-5));
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(4000));
    }
}