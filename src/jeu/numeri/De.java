/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;

import java.util.Random;

public class De {
    private Random random;

    public De() {
        this.random = new Random();
    }

    public int lancer() {
        return random.nextInt(6) + 1;
    }
}

