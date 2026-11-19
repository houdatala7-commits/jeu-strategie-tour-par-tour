Doc simple
Voici la documentation simple dans le même style :

java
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
J'ai ajouté l'auteur dans l'en-tête et complété les javadocs de setAction, aUneAction et choisir avec @param et @return. Envoie la classe suivante.

Il semble que tu m'aies renvoyé StrategieRobot, que j'ai déjà documentée. Peux-tu m'envoyer la classe suivante à documenter ?

Voici la documentation simple dans le même style :

java
package jeu.strategie;

import jeu.modele.action.Action;
import jeu.modele.action.Actions;
import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.ElementPlateau;
import jeu.modele.element.TypeElement;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.regle.GenerateurAleatoire;
import jeu.modele.vision.VuePlateau;

import java.util.function.Predicate;

/**
 * Robot plus fin. Ordre de décision :
 * 1. un ennemi est à portée dans une ligne ou une colonne : il tire ;
 * 2. son énergie est basse (moins de la moitié) : il va à la pastille la plus proche ;
 * 3. sinon il avance vers l'ennemi le plus proche (BFS, il évite les pièges qu'il voit) ;
 * 4. sinon il joue une action valide au hasard.
 *
 * @author MOALI & TALAMALEK
 */
public class StrategieChasseur extends StrategieRobot {

    private final Navigateur navigateur = new Navigateur();

    /**
     * Choisit l'action du robot selon l'ordre de décision décrit plus haut.
     *
     * @param vue la vue du plateau (ce que le robot voit)
     * @param moi le combattant contrôlé par la stratégie
     * @return l'action choisie
     */
    @Override
    public Action choisir(VuePlateau vue, Combattant moi) {
        Direction tir = directionEnnemiAligne(vue, moi);
        if (tir != null && moi.aMunition(TypeArme.TIR)) {
            return Actions.tirer(tir);
        }

        boolean faible = moi.getEnergie() < vue.getParametres().getEnergieInitiale() / 2;
        if (faible) {
            Action versPastille = aller(vue, moi, p -> contientPastille(vue, p));
            if (versPastille != null) {
                return versPastille;
            }
        }

        Action versEnnemi = aller(vue, moi, p -> estEnnemi(vue, moi, p));
        if (versEnnemi != null) {
            return versEnnemi;
        }
        return GenerateurAleatoire.getInstance().choisir(actionsPossibles(vue, moi));
    }

    /**
     * Fait un pas vers la case-but la plus proche, ou renvoie null si c'est impossible ou inutile.
     *
     * @param vue la vue du plateau
     * @param moi le combattant contrôlé par la stratégie
     * @param but le prédicat qui décrit la case recherchée
     * @return l'action de déplacement vers le but, ou null si impossible ou inutile
     */
    private Action aller(VuePlateau vue, Combattant moi, Predicate<Position> but) {
        Direction d = navigateur.premierPas(vue, moi.getPosition(), but);
        if (d == null
                || !estLibre(vue, moi.getPosition().decale(d))
                || moi.getEnergie() <= vue.getParametres().getCoutDeplacement()) {
            return null;
        }
        return Actions.deplacer(d, vue.getParametres());
    }

    /**
     * Indique si la case est occupée par un autre combattant que moi.
     *
     * @param vue la vue du plateau
     * @param moi le combattant contrôlé par la stratégie
     * @param p la position à vérifier
     * @return true si la case contient un ennemi
     */
    private boolean estEnnemi(VuePlateau vue, Combattant moi, Position p) {
        Combattant c = vue.getOccupant(p);
        return c != null && c != moi;
    }

    /**
     * Indique si une pastille visible se trouve sur la case.
     *
     * @param vue la vue du plateau
     * @param p la position à vérifier
     * @return true si la case contient une pastille visible
     */
    private boolean contientPastille(VuePlateau vue, Position p) {
        for (ElementPlateau e : vue.getElementsVisibles(p)) {
            if (e.getType() == TypeElement.PASTILLE) {
                return true;
            }
        }
        return false;
    }
}
J'ai ajouté l'auteur dans l'en-tête et complété les javadocs de choisir, aller, estEnnemi et contientPastille avec @param et @return. Envoie la classe suivante.


