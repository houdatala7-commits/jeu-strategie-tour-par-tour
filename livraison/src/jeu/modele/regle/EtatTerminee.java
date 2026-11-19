package jeu.modele.regle;

/**
 * État d'une partie terminée (pattern State).
 *
 * Dans cet état, avancer() ne fait plus rien : la partie est finie.
 *
 * @author MOALI & TALAMALEK
 */
public class EtatTerminee implements EtatPartie {

    /**
     * Ne fait rien, la partie est finie.
     *
     * @param p la partie (ignorée)
     */
    @Override
    public void jouerTour(Partie p) {
        // partie finie : on ne fait plus rien
    }

    /**
     * La partie est terminée.
     *
     * @return toujours true
     */
    @Override
    public boolean estTerminee() {
        return true;
    }
}