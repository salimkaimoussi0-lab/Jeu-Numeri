/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

import java.util.*;

public class Joueur {
    private String nom;
    private List<Pion> pions;
    private Plateau plateau;

    public Joueur(String nom, Plateau plateau) {
        this.nom = nom;
        this.plateau = plateau;
        this.pions = new ArrayList<>();
        Case depart = plateau.getCaseDepart();
        for (int coef = 1; coef <= 6; coef++) {
            Pion pion = new Pion(coef, this, depart);
            pions.add(pion);
            depart.poserPion(pion);
        }
    }

    public String getNom() {
        return nom;
    }

    public List<Pion> getPions() {
        return pions;
    }

    public List<Pion> getPionsDisponibles() {
        List<Pion> libres = new ArrayList<>();
        for (Pion p : pions) {
            if (p.getPosition() != null) {
                libres.add(p);
            }
        }
        return libres;
    }

    public List<List<Pion>> getCombinaisonsPossibles(int somme) {
        List<Pion> disponibles = getPionsDisponibles();
        return CombinaisonUtilitaire.combinaisonsQuiFontSomme(disponibles, somme);
    }
}

