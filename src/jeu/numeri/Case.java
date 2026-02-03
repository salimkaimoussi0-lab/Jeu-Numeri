/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

public class Case {
    private int numero;
    private Integer valeur; // peut être null
    private Pion pion;

    public Case(int numero, Integer valeur) {
        this.numero = numero;
        this.valeur = valeur;
        this.pion = null;
    }

    public boolean estOccupee() {
        return pion != null;
    }

    public void poserPion(Pion pion) {
        this.pion = pion;
    }

    public void retirerPion() {
        this.pion = null;
    }

    public int getNumero() {
        return numero;
    }

    public Integer getValeur() {
        return valeur;
    }

    public Pion getPion() {
        return pion;
    }
}

