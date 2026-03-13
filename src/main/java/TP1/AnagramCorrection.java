package TP1;

import java.text.Normalizer;

public class AnagramCorrection {

    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) {
            throw new NullPointerException("Strings must not be null");
        }

        // Normaliser pour conserver les accents correctement
        s1 = Normalizer.normalize(s1, Normalizer.Form.NFC);
        s2 = Normalizer.normalize(s2, Normalizer.Form.NFC);

        // Ignorer la casse et les espaces
        s1 = s1.toLowerCase().replaceAll("\\s+", "");
        s2 = s2.toLowerCase().replaceAll("\\s+", "");

        if (s1.length() != s2.length()) {
            return false;
        }

        // Compter les caractères via un tableau assez grand pour tous les caractères Unicode de base
        int[] count = new int[65536]; // taille pour tous les char Unicode
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}