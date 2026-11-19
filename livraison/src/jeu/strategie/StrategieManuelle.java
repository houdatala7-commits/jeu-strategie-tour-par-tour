package jeu.strategie;

import jeu.modele.action.Action;
import jeu.modele.combattant.Combattant;
import jeu.modele.regle.StrategieJoueur;
import jeu.modele.vision.VuePlateau;

/**
 * Joueur humain. La fenêtre (clavier, souris) dépose l'action choisie avec setAction ;
 * la Partie la récupère à son tour. Tant que rien n'est déposé, choisir renvoie null
 * et la Partie attend.
 */
public class StrategieManuelle implements StrategieJoueur {

    private volatile Action actionEnAttente;

    /** Appelée par la vue quand le joueur a décidé. */
    public void setAction(Action action) {
        this.actionEnAttente = action;
    }

    public boolean aUneAction() {
        return actionEnAttente != null;
    }

    @Override
    public Action choisir(VuePlateau vue, Combattant moi) {
        Action a = actionEnAttente;
        actionEnAttente = null;                             // l'action n'est jouée qu'une fois
        return a;
    }
}