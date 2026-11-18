package jeu.modele.combattant;

/**
 * Contrat de création d'un combattant (Pattern Factory Method).
 *
 * Toute fabrique doit savoir créer un combattant à partir de son id,
 * de son nom et de l'énergie de base fournie par la configuration.
 *
 * @author MOALI & TALAMALEK
 */
public interface FabriqueCombattant {

    /**
     * Crée un combattant selon les règles du profil de la fabrique.
     *
     * @param id            identifiant unique
     * @param nom           nom du joueur
     * @param energieDeBase énergie "normale" issue des paramètres
     * @return le combattant prêt à jouer
     */
    Combattant creer(int id, String nom, int energieDeBase);
}