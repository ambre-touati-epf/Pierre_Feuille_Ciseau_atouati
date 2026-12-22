/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projet_java;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author amtou
 */
public class Projet_Java {
    private static final String[] CHOIX_POSSIBLES = {"pierre", "feuille", "ciseaux"};
    private static final int NOMBRE_MANCHES = 3;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean rejouer;

        System.out.println("=== Bienvenue dans Pierre - Feuille - Ciseaux ===");

        do {
            jouerPartie(scanner, random);

            System.out.print("\nVoulez-vous rejouer une partie ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            rejouer = reponse.equals("o") || reponse.equals("oui");
        } while (rejouer);

        System.out.println("Merci d'avoir joué. À bientôt !");
        scanner.close();
    }

    private static void jouerPartie(Scanner scanner, Random random) {
        int scoreJoueur = 0;
        int scoreOrdinateur = 0;
        int egalites = 0;

        for (int manche = 1; manche <= NOMBRE_MANCHES; manche++) {
            System.out.println("\n--- Manche " + manche + " / " + NOMBRE_MANCHES + " ---");
            String joueur = demanderChoixJoueur(scanner);
            String ordinateur = CHOIX_POSSIBLES[random.nextInt(CHOIX_POSSIBLES.length)];

            System.out.println("L'ordinateur a choisi : " + ordinateur);
            int resultat = determinerGagnant(joueur, ordinateur);

            if (resultat == 0) {
                System.out.println("Égalité !");
                egalites++;
            } else if (resultat > 0) {
                System.out.println("Vous gagnez cette manche !");
                scoreJoueur++;
            } else {
                System.out.println("L'ordinateur gagne cette manche !");
                scoreOrdinateur++;
            }
        }

        afficherBilan(scoreJoueur, scoreOrdinateur, egalites);
    }

    private static String demanderChoixJoueur(Scanner scanner) {
        while (true) {
            System.out.print("Entrez votre choix (pierre, feuille, ciseaux) : ");
            String saisie = scanner.nextLine().trim().toLowerCase();
            if (saisie.equals("pierre") || saisie.equals("feuille") || saisie.equals("ciseaux")) {
                return saisie;
            }
            System.out.println("Entrée invalide. Choisissez entre pierre, feuille ou ciseaux.");
        }
    }

    
    private static int determinerGagnant(String joueur, String ordinateur) {
        if (joueur.equals(ordinateur)) {
            return 0;
        }
        boolean joueurGagne = (joueur.equals("pierre") && ordinateur.equals("ciseaux"))
                || (joueur.equals("feuille") && ordinateur.equals("pierre"))
                || (joueur.equals("ciseaux") && ordinateur.equals("feuille"));
        return joueurGagne ? 1 : -1;
    }

    
    private static void afficherBilan(int scoreJoueur, int scoreOrdinateur, int egalites) {
        System.out.println("\n=== Résultat final ===");
        System.out.println("Score joueur : " + scoreJoueur);
        System.out.println("Score ordinateur : " + scoreOrdinateur);
        System.out.println("Égalités : " + egalites);

        if (scoreJoueur > scoreOrdinateur) {
            System.out.println("Victoire finale : vous avez gagné !");
        } else if (scoreOrdinateur > scoreJoueur) {
            System.out.println("Défaite : l'ordinateur a gagné.");
        } else {
            System.out.println("Match nul sur l'ensemble de la partie.");
        }
    }
}
    

