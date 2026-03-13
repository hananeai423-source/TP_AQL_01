package TP1.BranchCoverageTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import TP1.Palindrome;
public class Exo1Test {
    @Test
    void testNullString() {
        assertThrows(NullPointerException.class, () -> {
            Palindrome.isPalindrome(null);
        });
    }

    @Test
    void testPalindromeSimple() {
        assertTrue(Palindrome.isPalindrome("kayak"));
    }

    @Test
    void testNotPalindrome() {
        assertFalse(Palindrome.isPalindrome("happy"));
    }

    @Test
    void testPhrasePalindrome() {
        assertTrue(Palindrome.isPalindrome("Esope reste ici et se repose"));
    }

}
