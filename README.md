# Journal des modifications du TP

## Exercice 1 – Palindrome

**Date :** 12/03/2026

**Tests effectués avant correction :**
- `isPalindrome("kayak")` → test de palindrome simple
- `isPalindrome("Esope reste ici et se repose")` → test de phrase palindrome avec espaces
- `isPalindrome("chien")` → test non-palindrome
- `isPalindrome(null)` → test pour exception NullPointerException

**Erreurs rencontrées lors des tests :**
1. `java.lang.StringIndexOutOfBoundsException: Index -1 out of bounds for length 5`
    - La boucle dans la méthode `isPalindrome` utilise les indices `i` et `j` incorrectement (`j++` et `i--`) → cause l’accès à un index négatif.
2. `java.lang.StringIndexOutOfBoundsException: Index -1 out of bounds for length 23`
    - Même problème pour les phrases avec espaces.

**Commentaire :**
- Les tests échouent à cause de l’inversion des indices dans la boucle.
- La logique correcte doit être : `i++` et `j--` pour parcourir les caractères de gauche à droite et de droite à gauche.
  **Correction appliquée :**
- Création du fichier `PalindromeCorrection.java` avec la boucle corrigée :
```java
while (i < j) {
    if (s.charAt(i) != s.charAt(j)) {
        return false;
    }
    i++; // correction
    j--; // correction
}