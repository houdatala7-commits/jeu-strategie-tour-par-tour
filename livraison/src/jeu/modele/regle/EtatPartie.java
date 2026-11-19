package jeu.modele.regle;

/**
 * État d'une partie (pattern State).
 *
 * Le comportement de avancer() dépend de l'état courant :
 * EtatEnCours fait jouer un tour, EtatTerminee ne fait plus rien.
 * La partie délègue à son état, ce qui évite tout if (terminee) dans son code.
 *
 * @author MOALI & TALAMALEK
 */
public interface EtatPartie {

    /**
     * Joue le tour du combattant courant, si cet état le permet.
     *
     * @param p la partie sur laquelle on agit
     */
    void jouerTour(Partie p);

    /**
     * Indique si la partie est finie dans cet état.
     *
     * @return true si plus aucun tour ne peut être joué
     */
    boolean estTerminee();
}