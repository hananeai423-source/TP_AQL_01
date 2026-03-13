package TP1.ConditionCoverageTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import TP1.Anagram;
import TP1.AnagramCorrection;
public class Exo2Test {

    @Test
    public void testAnagramsSimple() {
        assertTrue(AnagramCorrection.isAnagram("chien", "niche"));
        assertTrue(AnagramCorrection.isAnagram("écouter", "recoute"));
    }

    @Test
    public void testAnagramsIgnoreSpacesAndCase() {
        assertTrue(AnagramCorrection.isAnagram("Dormitory", "Dirty room"));
        assertTrue(AnagramCorrection.isAnagram("Listen", "Silent"));
    }

    @Test
    public void testNotAnagrams() {
        assertFalse(AnagramCorrection.isAnagram("chien", "chat"));
        assertFalse(AnagramCorrection.isAnagram("bonjour", "bonsoir"));
    }

    @Test
    public void testEmptyStrings() {
        assertTrue(AnagramCorrection.isAnagram("", ""));
    }

    @Test
    public void testNullStrings() {
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram(null, "test"));
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram("test", null));
    }
}