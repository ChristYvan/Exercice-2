import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre à deviner.
 *
 * Règles du jeu :
 * - L'ordinateur génère un nombre aléatoire entre 1 et 100.
 * - Le joueur a 10 essais pour deviner ce nombre.
 * - Après chaque essai, le programme indique si le nombre proposé
 *   est trop grand ou trop petit.
 * - Si le joueur trouve le nombre, il gagne.
 * - S'il épuise ses 10 essais sans trouver, il perd.
 *
 * Ce projet a été réalisé dans le cadre de l'UE Projet Informatique II (LPRGL3).
 */
public class GuessingGame {

    // Nombre maximum d'essais autorisés
    private static final int MAX_ESSAIS = 10;

    // Nombre minimum possible (inclus)
    private static final int MIN = 1;

    // Nombre maximum possible (inclus)
    private static final int MAX = 100;

    /**
     * Point d'entrée du programme.
     * Gère le déroulement complet du jeu de devinettes.
     *
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {

        // Création du générateur de nombres aléatoires
        Random random = new Random();

        // Génération du nombre secret entre MIN et MAX (inclus)
        int nombreSecret = random.nextInt(MAX) + MIN;

        // Création du scanner pour lire les entrées de l'utilisateur
        Scanner scanner = new Scanner(System.in);

        // Indicateur pour savoir si le joueur a gagné
        boolean gagne = false;

        // Affichage du message de bienvenue
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     🎮 JEU DU NOMBRE À DEVINER 🎮    ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
        System.out.println("J'ai choisi un nombre entre " + MIN + " et " + MAX + ".");
        System.out.println("Vous avez " + MAX_ESSAIS + " essais pour le trouver. Bonne chance !");
        System.out.println();

        // Boucle principale du jeu — un tour par essai
        for (int essai = 1; essai <= MAX_ESSAIS; essai++) {

            // Affichage du numéro d'essai restant
            int essaisRestants = MAX_ESSAIS - essai + 1;
            System.out.println("Essai " + essai + "/" + MAX_ESSAIS
                    + " (" + essaisRestants + " essai(s) restant(s))");
            System.out.print("👉 Votre nombre : ");

            // Lecture de la proposition du joueur
            int proposition = scanner.nextInt();

            // Comparaison de la proposition avec le nombre secret
            if (proposition == nombreSecret) {
                // Le joueur a trouvé le bon nombre
                System.out.println();
                System.out.println("🎉 BRAVO ! Vous avez trouvé le nombre " + nombreSecret
                        + " en " + essai + " essai(s) !");
                gagne = true;
                break; // On sort de la boucle immédiatement

            } else if (proposition < nombreSecret) {
                // La proposition est trop petite
                System.out.println("📈 Trop petit ! Le nombre secret est plus grand.");

            } else {
                // La proposition est trop grande
                System.out.println("📉 Trop grand ! Le nombre secret est plus petit.");
            }

            System.out.println(); // Ligne vide pour aérer l'affichage
        }

        // Message de fin selon le résultat
        if (!gagne) {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║          ❌ VOUS AVEZ PERDU !         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.println("Le nombre secret était : " + nombreSecret);
            System.out.println("Meilleure chance la prochaine fois !");
        } else {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║        🏆 FÉLICITATIONS !             ║");
            System.out.println("╚══════════════════════════════════════╝");
        }

        // Fermeture du scanner pour libérer les ressources
        scanner.close();
    }
}
