package jeu.controleur;

import jeu.modele.action.Action;
import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;
import jeu.strategie.StrategieManuelle;

/**
 * Gère le joueur humain.
 * Il reçoit l'action choisie dans l'interface, vérifie qu'elle est possible, la donne
 * à la stratégie manuelle du joueur, puis joue le tour.
 * Il n'utilise pas Swing, donc on peut le tester sans interface graphique.
 *
 * @author TALMALEK & MOALI
 */
public class ControleurHumain {

    /** La partie en cours. */
    private final Partie partie;

    /** Le combattant dirigé par l'humain. */
    private final Combattant joueur;

    /** La stratégie qui garde l'action choisie par l'humain. */
    private final StrategieManuelle strategie;

    /** Le contrôleur qui joue le tour une fois l'action choisie. */
    private final ControleurPartie controleurPartie;

    /**
     * Crée le contrôleur du joueur humain.
     *
     * @param partie           la partie en cours
     * @param joueur           le combattant dirigé par l'humain
     * @param strategie        la stratégie manuelle de ce combattant
     * @param controleurPartie le contrôleur qui fait avancer la partie
     */
    public ControleurHumain(Partie partie, Combattant joueur, StrategieManuelle strategie, ControleurPartie controleurPartie) {
        this.partie = partie;
        this.joueur = joueur;
        this.strategie = strategie;
        this.controleurPartie = controleurPartie;
    }

    /**
     * Essaie de jouer l'action demandée par le joueur.
     * On vérifie dans l'ordre : la partie n'est pas finie, le joueur est encore en vie,
     * c'est son tour, et l'action est possible (pas de mur, de bord ou de case occupée,
     * assez de munitions). Si tout est bon, l'action est jouée.
     *
     * @param action l'action choisie par le joueur
     * @return null si l'action a été jouée, sinon le message d'erreur à afficher
     */
    public String jouer(Action action) {
        if (partie.estTerminee()) {
            return "La partie est terminée";
        }
        if (!joueur.estVivant()) {
            return "Vous êtes éliminé";
        }
        Combattant courant = partie.getJoueurCourant();
        if (courant != joueur) {
            return "Ce n'est pas votre tour (au tour de " + courant.getNom() + ")";
        }
        if (!action.estValide(joueur, partie)) {
            return "Action impossible ici (mur, bord, case occupée ou plus de munitions)";
        }
        strategie.setAction(action);
        controleurPartie.suivant();
        return null;
    }
}