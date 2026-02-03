/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jeu.numeri;


import jeu.numeri.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NumeriGUI extends JFrame {
    private Jeu jeu;
    private JTextArea infoArea;
    private JButton lancerDeBtn;
    private JLabel resultatDe;
    private JPanel plateauPanel;
    private int valeurDe;
    private List<Pion> pionsChoisis;
    private Map<Joueur, Color> joueurCouleurs;

    public NumeriGUI(List<String> nomsJoueurs) {
        super("Jeu Numeri - Interface Graphique");

        this.jeu = new Jeu(nomsJoueurs);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 700);
        this.setLayout(new BorderLayout());

        // Attribution de couleurs aux joueurs
        this.joueurCouleurs = new HashMap<>();
        Color[] couleurs = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.MAGENTA, Color.CYAN};
        List<Joueur> joueurs = jeu.getJoueurs();
        for (int i = 0; i < joueurs.size(); i++) {
            joueurCouleurs.put(joueurs.get(i), couleurs[i % couleurs.length]);
        }

        // Zone d'information (à droite)
        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        this.add(new JScrollPane(infoArea), BorderLayout.EAST);

        // Plateau de jeu (centre)
        plateauPanel = new JPanel();
        plateauPanel.setLayout(new GridLayout(4, 9));
        drawPlateau();
        this.add(plateauPanel, BorderLayout.CENTER);

        // Zone de contrôle (en bas)
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        lancerDeBtn = new JButton("Lancer le dé");
        lancerDeBtn.addActionListener(this::handleLancerDe);
        resultatDe = new JLabel("Résultat: -");

        controlPanel.add(lancerDeBtn);
        controlPanel.add(resultatDe);

        this.add(controlPanel, BorderLayout.SOUTH);
        this.setVisible(true);
    }

    private void drawPlateau() {
        plateauPanel.removeAll();
        List<Case> cases = jeu.getPlateau().getCases();

        for (Case c : cases) {
            JButton btn = new JButton();
            btn.setPreferredSize(new Dimension(60, 60));
            String text = "" + c.getNumero();
            if (c.getValeur() != null) text += " (" + c.getValeur() + ")";

            if (c.estOccupee()) {
                Pion pion = c.getPion();
                Joueur j = pion.getProprietaire();
                text += "\nPion: " + pion.getCoefficient();
                btn.setBackground(joueurCouleurs.get(j));
                btn.setOpaque(true);
                btn.setForeground(Color.WHITE);
            }

            btn.setText("<html><center>" + text.replace("\n", "<br>") + "</center></html>");
            btn.setEnabled(false);
            plateauPanel.add(btn);
        }

        plateauPanel.revalidate();
        plateauPanel.repaint();
    }

    private void handleLancerDe(ActionEvent e) {
        Joueur joueur = jeu.getJoueurs().get(jeu.getJoueurActuelIndex());
        appendInfo("\nTour de: " + joueur.getNom());

        valeurDe = jeu.getDe().lancer();
        resultatDe.setText("Résultat: " + valeurDe);
        appendInfo("Dé lancé: " + valeurDe);

        List<Pion> pionsDispos = joueur.getPionsDisponibles();
        List<List<Pion>> combinaisons = CombinaisonUtilitaire.combinaisonsQuiFontSomme(pionsDispos, valeurDe);

        if (combinaisons.isEmpty()) {
            appendInfo("Aucune combinaison possible.");
            prochainTour();
            return;
        }

        Object[] options = new Object[combinaisons.size()];
        for (int i = 0; i < combinaisons.size(); i++) {
            List<Pion> combo = combinaisons.get(i);
            String s = "";
            for (Pion p : combo) s += p.getCoefficient() + " ";
            options[i] = s.trim();
        }

        String selected = (String) JOptionPane.showInputDialog(this,
                "Choisis une combinaison :",
                "Choix des pions",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        if (selected == null) return;

        for (List<Pion> combo : combinaisons) {
            String test = "";
            for (Pion p : combo) test += p.getCoefficient() + " ";
            if (test.trim().equals(selected)) {
                pionsChoisis = combo;
                break;
            }
        }

        for (Pion pion : pionsChoisis) {
            appendInfo("Déplacement du pion " + pion.getCoefficient());
            jeu.getPlateau().avancerPion(pion);
        }

        drawPlateau();

        if (jeu.getPlateau().troisDernieresCasesOccupees()) {
            JOptionPane.showMessageDialog(this, "Fin du jeu !", "Terminé", JOptionPane.INFORMATION_MESSAGE);
            afficherScores();
            System.exit(0);
        }

        prochainTour();
    }

    private void prochainTour() {
        jeu.setJoueurActuelIndex((jeu.getJoueurActuelIndex() + 1) % jeu.getJoueurs().size());
    }

    private void afficherScores() {
        StringBuilder sb = new StringBuilder();
        for (Joueur joueur : jeu.getJoueurs()) {
            int score = Score.calculerScore(joueur);
            sb.append(joueur.getNom()).append(" : ").append(score).append(" points\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Scores", JOptionPane.INFORMATION_MESSAGE);
    }

    private void appendInfo(String message) {
        infoArea.append(message + "\n");
    }

    public static void main(String[] args) {
        List<String> noms = new ArrayList<>();
        int nb = Integer.parseInt(JOptionPane.showInputDialog("Combien de joueurs ?"));
        for (int i = 1; i <= nb; i++) {
            String nom = JOptionPane.showInputDialog("Nom du joueur " + i + " :");
            noms.add(nom);
        }
        new NumeriGUI(noms);
    }
}


