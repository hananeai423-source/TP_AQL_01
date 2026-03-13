package TP1.ConditionCoverageTest;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import TP1.Palindrome;
import TP1.PalindromeCorrection;
public class Exo1Test {
    @Test
    void testNullString() {
        assertThrows(NullPointerException.class, () -> {
            PalindromeCorrection.isPalindrome(null);
        });
    }

    @Test
    void testPalindromeSimple() {
        assertTrue(PalindromeCorrection.isPalindrome("kayak"));
    }

    @Test
    void testNotPalindrome() {
        assertFalse(PalindromeCorrection.isPalindrome("happy"));
    }

    @Test
    void testPhrasePalindrome() {
        assertTrue(PalindromeCorrection.isPalindrome("Esope reste ici et se repose"));
    }

}