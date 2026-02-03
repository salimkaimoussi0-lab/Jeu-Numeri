/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jeu.numeri;


import java.util.*;

public class Jeu {
    private List<Joueur> joueurs;
    private Plateau plateau;
    private De de;
    private int joueurActuelIndex;
    private boolean termine;
    private Scanner scanner;

    public Jeu(List<String> nomsJoueurs) {
        this.plateau = new Plateau();
        this.joueurs = new ArrayList<>();
        for (String nom : nomsJoueurs) {
            joueurs.add(new Joueur(nom, plateau));
        }
        this.de = new De();
        this.joueurActuelIndex = 0;
        this.termine = false;
        this.scanner = new Scanner(System.in);
    }

    public void lancerPartie() {
        while (!termine) {
            Joueur joueur = joueurs.get(joueurActuelIndex);
            System.out.println("\n Tour de " + joueur.getNom());
            afficherPions(joueur);

            System.out.print("Appuie sur Entrée pour lancer le dé...");
            scanner.nextLine(); // Attente du joueur

            int valeur = de.lancer();
            System.out.println("️ Dé lancé : " + valeur);

            List<Pion> pionsDispos = joueur.getPionsDisponibles();
            List<List<Pion>> combinaisons = CombinaisonUtilitaire.combinaisonsQuiFontSomme(pionsDispos, valeur);

            if (combinaisons.isEmpty()) {
                System.out.println(" Aucune combinaison possible pour " + valeur);
            } else {
                System.out.println(" Combinaisons possibles :");
                for (int i = 0; i < combinaisons.size(); i++) {
                    System.out.print((i + 1) + ". ");
                    for (Pion p : combinaisons.get(i)) {
                        System.out.print(p.getCoefficient() + " ");
                    }
                    System.out.println();
                }

                System.out.print("Choisis une combinaison (numéro) : ");
                int choix = demanderChoix(1, combinaisons.size());
                List<Pion> pionsChoisis = combinaisons.get(choix - 1);

                System.out.println(" Déplacement des pions un par un.");
                for (Pion pion : pionsChoisis) {
                    System.out.println("Déplacement du pion " + pion.getCoefficient());
                    plateau.avancerPion(pion);
                }
            }

            // 🔁 Nouvelle condition de fin : 3 dernières cases du plateau occupées
            if (plateau.troisDernieresCasesOccupees()) {
                termine = true;
            } else {
                joueurActuelIndex = (joueurActuelIndex + 1) % joueurs.size();
            }
        }

        afficherScores();
    }

    private void afficherPions(Joueur joueur) {
        System.out.println("Tes pions :");
        for (Pion p : joueur.getPions()) {
            String pos = (p.getPosition() != null) ? String.valueOf(p.getPosition().getNumero()) : "hors plateau";
            System.out.println(" - Coefficient " + p.getCoefficient() + " | Position : " + pos);
        }
    }

    private int demanderChoix(int min, int max) {
        int choix;
        do {
            while (!scanner.hasNextInt()) scanner.next();
            choix = scanner.nextInt();
            scanner.nextLine(); // consommer le retour ligne
        } while (choix < min || choix > max);
        return choix;
    }

    private void afficherScores() {
        System.out.println("\n Partie terminée ! Scores :");
        Map<Joueur, Integer> scores = new HashMap<>();
        for (Joueur joueur : joueurs) {
            int score = Score.calculerScore(joueur);
            scores.put(joueur, score);
            System.out.println(joueur.getNom() + " : " + score + " points");
        }

        Joueur gagnant = Collections.max(scores.entrySet(), Map.Entry.comparingByValue()).getKey();
        System.out.println(" Gagnant : " + gagnant.getNom());
    }

    // 📦 Getters pour l'interface graphique
    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    public int getJoueurActuelIndex() {
        return joueurActuelIndex;
    }

    public void setJoueurActuelIndex(int index) {
        this.joueurActuelIndex = index;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public De getDe() {
        return de;
    }
}






