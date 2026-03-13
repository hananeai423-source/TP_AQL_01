# Journal des modifications du TP

## Exercice 1 – Palindrome

**Date :** 12/03/2026

### Tests effectués avant correction
- `isPalindrome("kayak")` → test de palindrome simple
- `isPalindrome("Esope reste ici et se repose")` → test de phrase palindrome avec espaces
- `isPalindrome("chien")` → test non-palindrome
- `isPalindrome(null)` → test pour exception `NullPointerException`

### Erreurs rencontrées lors des tests
1. `java.lang.StringIndexOutOfBoundsException: Index -1 out of bounds for length 5`
    - La boucle dans la méthode `isPalindrome` utilise les indices `i` et `j` incorrectement (`j++` et `i--`), provoquant l’accès à un index négatif.
2. `java.lang.StringIndexOutOfBoundsException: Index -1 out of bounds for length 23`
    - Même problème pour les phrases avec espaces.

### Correction appliquée
- Création du fichier `PalindromeCorrection.java` avec la boucle corrigée :

```java
while (i < j) {
    if (s.charAt(i) != s.charAt(j)) {
        return false;
    }
    i++; // correction
    j--; // correction
}
```

---

## Exercice 2 – Anagram

**Date :** 13/03/2026

### Tests effectués avant correction
- `isAnagram("chien","niche")` → test simple d’anagramme
- `isAnagram("Dormitory","Dirty room")` → test avec espaces et casse différente
- `isAnagram("chat","chien")` → test non-anagramme
- `isAnagram(null,"test")` → test pour exception `NullPointerException`

### Erreurs rencontrées avant correction
1. `java.lang.StringIndexOutOfBoundsException: Index 7 out of bounds for length 7`
2. `java.lang.StringIndexOutOfBoundsException: Index 0 out of bounds for length 0`
3. `java.lang.StringIndexOutOfBoundsException: Index 9 out of bounds for length 9`
4. `java.lang.StringIndexOutOfBoundsException: Index 5 out of bounds for length 5`

**Cause :**
- La boucle de comptage dans `Anagram.java` utilise `i <= s1.length()` au lieu de `i < s1.length()`.
- Les caractères non alphabétiques et les lettres accentuées ne sont pas correctement filtrés, provoquant parfois des index hors limites.

### Correction appliquée
- Création du fichier `AnagramCorrection.java` avec :
    - Boucle corrigée : `for (int i = 0; i < s1.length(); i++)`
    - Suppression des caractères non alphabétiques et normalisation des accents (exemple : é, à).

---

## Exercice 3 – BinarySearch

**Date :** 13/03/2026

### Tests effectués avant correction
- Recherche d’un élément présent : `binarySearch([1,3,5,7,9],5)`
- Recherche d’un élément absent : `binarySearch([1,3,5,7,9],4)`
- Recherche du premier élément : `binarySearch([1,3,5,7,9],1)`
- Recherche du dernier élément : `binarySearch([1,3,5,7,9],9)`
- Tableau avec un seul élément
- Tableau vide
- Tableau null (exception attendue)

### Erreur rencontrée
```
org.opentest4j.AssertionFailedError  
Expected : 4  
Actual   : -1
```
- Cette erreur apparaît lors du test du dernier élément du tableau.

### Cause
- La condition `while (low < high)` empêche de vérifier le dernier indice (`low == high`).
- La boucle sort avant d’examiner la dernière position, ce qui retourne `-1` même si l’élément est présent.

### Correction appliquée
- Création du fichier `BinarySearchCorrection.java` avec :

```java
while (low <= high)
```

### Résultat après correction
- Tous les tests passent correctement pour tous les cas : élément présent, absent, premier, dernier, tableau vide, tableau null.

---

## Exercice 4 – QuadraticEquation

**Date :** 13/03/2026

### Description
La méthode `solve` résout l’équation `ax² + bx + c = 0`.
- Retourne un tableau contenant les racines réelles.
- Tableau de taille 1 si racine unique.
- `null` si aucune racine réelle.
- Exception si `a = 0`.

### Problème identifié
- La comparaison `if (delta == 0)` est incorrecte pour les doubles à cause des approximations numériques.
- Exemple : `delta = 0.0000000001` considéré comme différent de zéro.

### Correction appliquée
- Création du fichier `QuadraticEquationCorrection.java` avec :

```java
double epsilon = 1e-9;
if (Math.abs(delta) < epsilon) {
    return new double[]{-b / (2 * a)};
}
```

### Résultat après correction
- Tous les tests passent.
- Cas à deux racines, une racine, et aucune racine sont correctement traités.
- Méthode robuste face aux erreurs de précision.

---

## Exercice 5 – RomanNumeral

**Date :** 13/03/2026

### Description
La méthode `toRoman` convertit un entier positif en chiffre romain.
- Symboles utilisés : I, V, X, L, C, D, M
- Cas de soustraction : IV, IX, XL, XC, CD, CM

### Problèmes avant correction
1. Boucle `for` : `i <= symbols.length` → `ArrayIndexOutOfBoundsException`
2. Boucle `while` : `n > values[i]` → certaines valeurs exactes ignorées (5, 10, 50…)
3. Résultats incorrects pour certains nombres (ex : 8)

### Correction appliquée
- Création du fichier `RomanNumeralCorrection.java` :

```java
for (int i = 0; i < symbols.length; i++) {
    while (n >= values[i]) {
        sb.append(symbols[i]);
        n -= values[i];
    }
}
```

### Résultat après correction
- Tous les tests passent.
- Conversion correcte pour tous les nombres de 1 à 3999.
- Exceptions levées pour n < 1 ou n > 3999.

| n    | Roman     |
|------|-----------|
| 1    | I         |
| 4    | IV        |
| 8    | VIII      |
| 9    | IX        |
| 58   | LVIII     |
| 1994 | MCMXCIV   |
| 3999 | MMMCMXCIX |
## Exercice 6 – FizzBuzz

**Date :** 13/03/2026

### Description
La méthode `fizzBuzz` renvoie :
- "Fizz" si divisible par 3,
- "Buzz" si divisible par 5,
- "FizzBuzz" si divisible par 3 et 5,
- sinon le nombre lui-même sous forme de chaîne.  
  Elle lance une exception si n <= 1.

### Tests effectués
- Valeurs multiples de 3
- Valeurs multiples de 5
- Valeurs multiples de 3 et 5
- Valeurs non multiples de 3 ni 5
- Valeurs invalides <= 1 (exception attendue)

### Résultat
- Aucun bug détecté
- Tous les tests passent correctement