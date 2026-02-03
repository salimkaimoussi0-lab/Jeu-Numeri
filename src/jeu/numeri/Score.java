/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

public class Score {

    public static int calculerScore(Joueur joueur) {
        int score = 0;
        for (Pion pion : joueur.getPions()) {
            Case c = pion.getPosition();
            if (c != null && c.getValeur() != null) {
                score += pion.getCoefficient() * c.getValeur();
            }
        }
        return score;
    }
}

