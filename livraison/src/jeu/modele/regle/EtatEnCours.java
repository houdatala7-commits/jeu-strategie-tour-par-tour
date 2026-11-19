package jeu.modele.regle;

/**
 * État d'une partie en cours (pattern State).
 *
 * Dans cet état, avancer() fait réellement jouer le tour du combattant courant.
 *
 * @author MOALI & TALAMALEK
 */
public class EtatEnCours implements EtatPartie {

    /**
     * Fait jouer le tour du combattant courant.
     *
     * @param p la partie sur laquelle on agit
     */
    @Override
    public void jouerTour(Partie p) {
        p.executerTour();
    }

    /**
     * La partie est encore en cours.
     *
     * @return toujours false
     */
    @Override
    public boolean estTerminee() {
        return false;
    }
}