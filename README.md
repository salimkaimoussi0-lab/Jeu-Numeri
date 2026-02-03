# 🎲 Jeu Numeri - Java Implementation

Une implémentation complète en Java du jeu de société "Numeri", incluant une version console et une interface graphique (GUI). Ce projet a été réalisé dans le cadre de mon cursus ingénieur à l'EIDD.

## 🚀 Points Techniques Clés
Ce projet met en œuvre plusieurs concepts avancés de programmation :
* **Algorithme de Backtracking (Récursivité) :** Le système calcule toutes les combinaisons possibles de pions pour atteindre la somme des dés (voir `CombinaisonUtilitaire.java`).
* **Architecture MVC :** Séparation stricte entre la logique métier (`Plateau`, `Joueur`), les données et l'interface graphique Swing.
* **Programmation Orientée Objet :** Utilisation intensive de l'héritage et du polymorphisme.

## 🛠️ Stack Technique
* **Langage :** Java (JDK 8+)
* **Interface :** Swing (JFrame, JPanel personnalisé)
* **Outils :** NetBeans, Git

## 🧩 Zoom sur l'Algorithme
Le cœur du jeu réside dans la gestion des combinaisons. La méthode `explorer` utilise une approche récursive pour trouver les sous-ensembles de pions dont la somme des coefficients correspond au tirage du dé :

```java
// Extrait de la logique (CombinaisonUtilitaire.java)
private static void explorer(List<List<Pion>> resultats, List<Pion> courant, ...) {
    if (reste == 0) {
        resultats.add(new ArrayList<>(courant)); // Solution trouvée
        return;
    }
    // Appel récursif...
}
