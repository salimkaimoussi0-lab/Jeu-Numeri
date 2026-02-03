/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;


import java.util.*;

public class Plateau {
    private static final int NB_CASES = 34; // de -3 à 30
    private List<Case> cases;

    public Plateau() {
        this.cases = new ArrayList<>();
        int position = -3;
        for (int i = 0; i < NB_CASES; i++) {
            Integer valeur = getValeurCase(position);
            cases.add(new Case(position, valeur));
            position += 1;
        }
    }

    private Integer getValeurCase(int pos) {
        if (pos % 2 == 0 && pos > 0) {
            return pos;
        }
        return null;
    }

    public Case getCaseDepart() {
        return cases.get(0);
    }

    public Case getProchaineCaseLibre(Case depart) {
        int index = cases.indexOf(depart);
        for (int i = index + 1; i < cases.size(); i++) {
            if (!cases.get(i).estOccupee()) {
                return cases.get(i);
            }
        }
        return null;
    }

    public void avancerPion(Pion pion) {
        Case actuelle = pion.getPosition();
        Case destination = getProchaineCaseLibre(actuelle);
        if (destination != null) {
            actuelle.retirerPion();
            destination.poserPion(pion);
            pion.setPosition(destination);
        }
    }

    public boolean troisDernieresCasesOccupees() {
        int total = cases.size();
        return cases.get(total - 1).estOccupee()
            && cases.get(total - 2).estOccupee()
            && cases.get(total - 3).estOccupee();
    }

    public List<Case> getCases() {
        return cases;
    }
}



