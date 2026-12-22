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

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Bienvenue dans Pierre-Feuille-Ciseaux !");
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] choixPossibles = {"pierre", "feuille", "ciseaux"};
        int nombreManches = 3;
        int scoreJoueur = 0;
        int scoreOrdinateur = 0;
        int egalites = 0;
        System.out.println("=== Pierre - Feuille - Ciseaux ===");
        System.out.print("Entrez votre choix (pierre, feuille, ciseaux) : ");
        String joueur = scanner.nextLine().trim().toLowerCase();
for (int manche = 1; manche <= nombreManches; manche++) {
            System.out.println("\n--- Manche " + manche + " ---");
            boolean saisieValide = false;

            while (!saisieValide) {
                System.out.print("Entrez votre choix (pierre, feuille, ciseaux) : ");
                joueur = scanner.nextLine().trim().toLowerCase();
                if (joueur.equals("pierre") || joueur.equals("feuille") || joueur.equals("ciseaux")) {
                    saisieValide = true;
                } else {
                    System.out.println("Choix invalide. Veuillez saisir pierre, feuille ou ciseaux.");
                }
            }
}
        String ordinateur = choixPossibles[random.nextInt(choixPossibles.length)];
        System.out.println("L'ordinateur a choisi : " + ordinateur);

        if (joueur.equals(ordinateur)) {
            System.out.println("Égalité !");
        } else if ((joueur.equals("pierre") && ordinateur.equals("ciseaux"))
                || (joueur.equals("feuille") && ordinateur.equals("pierre"))
                || (joueur.equals("ciseaux") && ordinateur.equals("feuille"))) {
            System.out.println("Vous gagnez cette manche !");
            scoreJoueur++;
        } else {
            System.out.println("L'ordinateur gagne cette manche !");
            scoreOrdinateur++;
        }

      System.out.println("\n=== Résultat final ===");
        System.out.println("Score joueur : " + scoreJoueur);
        System.out.println("Score ordinateur : " + scoreOrdinateur);
        System.out.println("Égalités : " + egalites);

        if (scoreJoueur > scoreOrdinateur) {
            System.out.println("Félicitations, vous remportez la partie !");
        } else if (scoreOrdinateur > scoreJoueur) {
            System.out.println("L'ordinateur remporte la partie.");
        } else {
            System.out.println("La partie se termine sur une égalité.");
        }
        scanner.close();
   
    }
}
    

