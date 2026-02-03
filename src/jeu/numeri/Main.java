/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;


import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Bienvenue dans le jeu Numeri !");
        
        // Demande du nombre de joueurs
        int nbJoueurs = 0;
        while (nbJoueurs < 1 || nbJoueurs > 10) {
            System.out.print("Combien de joueurs ? (1 à 10) : ");
            if (scanner.hasNextInt()) {
                nbJoueurs = scanner.nextInt();
                scanner.nextLine(); // consomme le retour à la ligne
            } else {
                System.out.println("Veuillez entrer un nombre entier.");
                scanner.next(); // ignorer l'entrée invalide
            }
        }

        // Saisie des noms
        List<String> nomsJoueurs = new ArrayList<>();
        for (int i = 1; i <= nbJoueurs; i++) {
            String nom = "";
            while (nom.isEmpty()) {
                System.out.print("Nom du joueur " + i + " : ");
                nom = scanner.nextLine().trim();
            }
            nomsJoueurs.add(nom);
        }

        // Création du jeu (mode manuel)
        Jeu jeu = new Jeu(nomsJoueurs);
        jeu.lancerPartie(); // ICI : tu gères tout toi-même dans Jeu.java (valeur du dé, choix, déplacement, etc.)

        scanner.close();
    }
}





