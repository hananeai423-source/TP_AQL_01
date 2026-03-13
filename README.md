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
## Exercice 2 – Anagram

**Date :** 13/03/2026

**Tests effectués avant correction :**
- `isAnagram("chien","niche")` → test simple d’anagramme
- `isAnagram("Dormitory","Dirty room")` → test d’anagramme avec espaces et casse différente
- `isAnagram("chat","chien")` → test non-anagramme
- `isAnagram(null,"test")` → test pour exception NullPointerException

**Erreurs rencontrées lors des tests avant correction :**
1. `java.lang.StringIndexOutOfBoundsException: Index 7 out of bounds for length 7`
2. `java.lang.StringIndexOutOfBoundsException: Index 0 out of bounds for length 0`
3. `java.lang.StringIndexOutOfBoundsException: Index 9 out of bounds for length 9`
4. `java.lang.StringIndexOutOfBoundsException: Index 5 out of bounds for length 5`

> **Cause :**
- La boucle de comptage dans `Anagram.java` utilise `i <= s1.length()` au lieu de `i < s1.length()`.  
- Les caractères non alphabétiques (espaces, accents, ponctuation) ne sont pas filtrés, ce qui provoque parfois des index hors limites.

**Correction appliquée :**
- Création du fichier `AnagramCorrection.java` avec :  
  - Boucle corrigée : `for (int i = 0; i < s1.length(); i++)`  
  - Suppression des caractères non alphabétiques et normalisation des accents"le code corrigé prend on consédiration les lettres avec accent par example :é,à "


        ## Exercice 3 – BinarySearch

**Date  :** 13/03/2026

### Tests effectués avant correction
Les tests unitaires suivants ont été exécutés :

- Recherche d’un élément présent dans le tableau  
  Exemple : binarySearch([1,3,5,7,9],5)

- Recherche d’un élément absent  
  Exemple : binarySearch([1,3,5,7,9],4)

- Recherche du premier élément  
  Exemple : binarySearch([1,3,5,7,9],1)

- Recherche du dernier élément  
  Exemple : binarySearch([1,3,5,7,9],9)

- Tableau avec un seul élément

- Tableau vide

- Tableau null (exception attendue)

### Erreurs rencontrées avant correction

Lors de l’exécution des tests, l’erreur suivante a été observée :

org.opentest4j.AssertionFailedError  
Expected : 4  
Actual   : -1

Cette erreur apparaît lors du test de recherche du **dernier élément du tableau**.

### Cause du problème

La boucle de recherche binaire dans le code original est :

```
while (low < high)
```

Cette condition empêche la vérification du dernier indice possible lorsque `low == high`.  
Dans certains cas, l’algorithme sort de la boucle sans vérifier la dernière position, ce qui provoque le retour `-1` même si l’élément est présent.

### Correction appliquée

Création du fichier **BinarySearchCorrection.java** avec la modification suivante :

```
while (low <= high)
```

Cette correction permet de vérifier également le cas où `low` est égal à `high`, garantissant que tous les indices possibles du tableau sont testés.

### Résultat après correction

Après la correction :

- Tous les tests unitaires passent correctement.
- La recherche fonctionne pour :
  - élément présent
  - élément absent
  - premier élément
  - dernier élément
  - tableau à un seul élément
  - tableau vide
  - tableau null (exception).
## Exercice 4 – QuadraticEquation

**Date :** 13/03/2026

### Description
La classe `QuadraticEquation` contient une méthode `solve` qui permet de résoudre une équation du second degré de la forme :

ax² + bx + c = 0

La méthode retourne :
- un tableau contenant les racines réelles de l’équation
- un tableau de taille 1 si l’équation possède une seule racine
- `null` s’il n’existe aucune racine réelle
- une exception si `a = 0`

---

### Tests effectués avant correction

Les tests unitaires suivants ont été exécutés :

1. **Deux solutions réelles**
```
solve(1, -3, 2)
```
racines attendues : 2 et 1

2. **Une seule solution**
```
solve(1, 2, 1)
```
racine attendue : -1

3. **Aucune solution réelle**
```
solve(1, 0, 1)
```
résultat attendu : `null`

4. **Coefficient invalide**
```
solve(0, 2, 1)
```
exception attendue : `IllegalArgumentException`

---

### Analyse du code

Le calcul du discriminant est correct :

```
double delta = (b * b) - (4 * a * c);
```

Les trois cas mathématiques sont bien traités :

- `delta < 0` → aucune racine
- `delta == 0` → une seule racine
- `delta > 0` → deux racines

Cependant, une **faiblesse dans le code** a été identifiée.

---

### Problème identifié

La condition suivante est utilisée :

```
if (delta == 0)
```

Or `delta` est une valeur de type **double**.  
Comparer directement des nombres flottants avec `==` peut produire des erreurs à cause des **approximations numériques**.

Dans certains cas, `delta` peut être très proche de zéro sans être exactement égal à zéro.

Exemple :

```
delta = 0.0000000001
```

Dans ce cas, le programme considère `delta > 0` alors que mathématiquement il devrait être considéré comme nul.

---

### Correction appliquée

Création du fichier :

```
QuadraticEquationCorrection.java
```

La condition `delta == 0` a été remplacée par une comparaison avec une tolérance :

```
double epsilon = 1e-9;

if (Math.abs(delta) < epsilon) {
return new double[]{-b / (2 * a)};
}
```

Cette modification permet de gérer correctement les erreurs de précision des nombres flottants.

---

### Résultat après correction

Après l’application de la correction :

- tous les tests unitaires passent correctement
- les trois cas mathématiques sont correctement traités
- la méthode est plus robuste face aux erreurs de précision

---
