package jeu.strategie;

import jeu.modele.action.Action;
import jeu.modele.combattant.Combattant;
import jeu.modele.regle.StrategieJoueur;
import jeu.modele.vision.VuePlateau;

/**
 * Joueur humain. La fenêtre (clavier, souris) dépose l'action choisie avec setAction ;
 * la Partie la récupère à son tour. Tant que rien n'est déposé, choisir renvoie null
 * et la Partie attend.
 *
 * @author MOALI & TALAMALEK
 */
public class StrategieManuelle implements StrategieJoueur {

    private volatile Action actionEnAttente;

    /**
     * Dépose l'action choisie par le joueur. Appelée par la vue quand le joueur a décidé.
     *
     * @param action l'action choisie par le joueur
     */
    public void setAction(Action action) {
        this.actionEnAttente = action;
    }

    /**
     * Indique si une action a été déposée et attend d'être jouée.
     *
     * @return true si une action est en attente
     */
    public boolean aUneAction() {
        return actionEnAttente != null;
    }

    /**
     * Récupère l'action en attente (une seule fois) et la vide.
     *
     * @param vue la vue du plateau
     * @param moi le combattant contrôlé par la stratégie
     * @return l'action déposée, ou null si aucune action n'est en attente
     */
    @Override
    public Action choisir(VuePlateau vue, Combattant moi) {
        Action a = actionEnAttente;
        actionEnAttente = null;                             // l'action n'est jouée qu'une fois
        return a;
    }
}