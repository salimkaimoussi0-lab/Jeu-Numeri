/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

import java.util.*;

public class CombinaisonUtilitaire {

    public static List<List<Pion>> combinaisonsQuiFontSomme(List<Pion> pions, int somme) {
        List<List<Pion>> resultats = new ArrayList<>();
        explorer(resultats, new ArrayList<>(), pions, somme, 0);
        return resultats;
    }

    private static void explorer(List<List<Pion>> resultats, List<Pion> courant,
                                 List<Pion> pions, int reste, int index) {
        if (reste == 0) {
            resultats.add(new ArrayList<>(courant));
            return;
        }
        if (reste < 0 || index >= pions.size()) return;

        for (int i = index; i < pions.size(); i++) {
            Pion pion = pions.get(i);
            if (!courant.contains(pion)) {
                courant.add(pion);
                explorer(resultats, courant, pions, reste - pion.getCoefficient(), i + 1);
                courant.remove(courant.size() - 1);
            }
        }
    }
}

