package TP1.LineCoverageTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import TP1.Anagram;

public class Exo2Test {

    @Test
    public void testAnagramsSimple() {
        assertTrue(Anagram.isAnagram("chien", "niche"));
        assertTrue(Anagram.isAnagram("écouter", "recoute"));
    }

    @Test
    public void testAnagramsIgnoreSpacesAndCase() {
        assertTrue(Anagram.isAnagram("Dormitory", "Dirty room"));
        assertTrue(Anagram.isAnagram("Listen", "Silent"));
    }


}
