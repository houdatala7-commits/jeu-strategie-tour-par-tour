package jeu.modele.regle;

import jeu.modele.combattant.Combattant;

/**
 * Ce qui vient de se passer dans la partie.
 *
 * Un événement est envoyé aux écouteurs (pattern Observer) et alimente
 * le journal de la fenêtre générale.
 *
 * @author MOALI & TALAMALEK
 */
public class Evenement {

    private final Combattant acteur;        // peut être null (match nul)
    private final String message;

    /**
     * Crée un événement.
     *
     * @param acteur le combattant concerné, ou null si aucun (fin de tour, match nul)
     * @param message le texte à afficher dans le journal
     */
    public Evenement(Combattant acteur, String message) {
        this.acteur = acteur;
        this.message = message;
    }

    /**
     * Donne le combattant concerné par l'événement.
     *
     * @return le combattant, ou null s'il n'y en a pas
     */
    public Combattant getActeur() {
        return acteur;
    }

    /**
     * Donne le texte de l'événement.
     *
     * @return le message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Représente l'événement par son message.
     *
     * @return le message de l'événement
     */
    @Override
    public String toString() {
        return message;
    }
}