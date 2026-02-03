/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

public class Pion {
    private int coefficient;
    private Joueur proprietaire;
    private Case position;

    public Pion(int coefficient, Joueur proprietaire, Case position) {
        this.coefficient = coefficient;
        this.proprietaire = proprietaire;
        this.position = position;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public Joueur getProprietaire() {
        return proprietaire;
    }

    public Case getPosition() {
        return position;
    }

    public void setPosition(Case position) {
        this.position = position;
    }
}

