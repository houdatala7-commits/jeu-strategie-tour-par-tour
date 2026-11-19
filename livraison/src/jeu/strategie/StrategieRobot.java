package jeu.strategie;

import jeu.modele.action.Action;
import jeu.modele.action.Actions;
import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.Parametres;
import jeu.modele.regle.StrategieJoueur;
import jeu.modele.vision.VuePlateau;

import java.util.ArrayList;
import java.util.List;

/**
 * Parent des robots : regroupe ce qui est commun (lister les actions valides,
 * repérer un ennemi dans sa ligne de tir). Chaque robot ne code que sa décision.
 *
 * @author MOALI & TALAMALEK
 */
public abstract class StrategieRobot implements StrategieJoueur {

    /**
     * Indique si une case est libre : dans la grille, pas un mur, personne dessus.
     *
     * @param vue la vue du plateau
     * @param p la position à vérifier
     * @return true si la case est libre
     */
    protected boolean estLibre(VuePlateau vue, Position p) {
        return vue.estDansGrille(p) && vue.getType(p) != TypeCase.MUR && vue.getOccupant(p) == null;
    }

    /**
     * Liste toutes les actions que le robot peut jouer maintenant
     * (« ne rien faire » comprise).
     *
     * @param vue la vue du plateau
     * @param moi le combattant contrôlé par la stratégie
     * @return la liste des actions valides
     */
    protected List<Action> actionsPossibles(VuePlateau vue, Combattant moi) {
        Parametres params = vue.getParametres();
        List<Action> res = new ArrayList<>();
        res.add(Actions.attendre());

        for (Direction d : Direction.orthogonales()) {
            if (estLibre(vue, moi.getPosition().decale(d)) && moi.getEnergie() > params.getCoutDeplacement()) {
                res.add(Actions.deplacer(d, params));
            }
            if (moi.aMunition(TypeArme.TIR)) {
                res.add(Actions.tirer(d));
            }
        }
        for (Direction d : Direction.values()) {
            Position cible = moi.getPosition().decale(d);
            if (vue.estDansGrille(cible) && vue.getType(cible) != TypeCase.MUR) {
                if (moi.aMunition(TypeArme.MINE)) {
                    res.add(Actions.poserMine(d, Visibilite.PRIVEE));
                }
                if (moi.aMunition(TypeArme.BOMBE)) {
                    res.add(Actions.poserBombe(d, Visibilite.PRIVEE));
                }
            }
        }
        if (!moi.estProtege() && moi.getEnergie() > params.getCoutBouclier()) {
            res.add(Actions.activerBouclier(params));
        }
        return res;
    }

    /**
     * Renvoie la direction dans laquelle un ennemi est à portée de tir
     * (sans mur entre les deux), ou null s'il n'y en a pas.
     *
     * @param vue la vue du plateau
     * @param moi le combattant contrôlé par la stratégie
     * @return la direction de l'ennemi aligné, ou null s'il n'y en a pas
     */
    protected Direction directionEnnemiAligne(VuePlateau vue, Combattant moi) {
        int portee = vue.getParametres().getPorteeTir();
        for (Direction d : Direction.orthogonales()) {
            Position p = moi.getPosition();
            for (int i = 1; i <= portee; i++) {
                p = p.decale(d);
                if (!vue.estDansGrille(p) || vue.getType(p) == TypeCase.MUR) {
                    break;                                  // le tir s'arrête
                }
                if (vue.getOccupant(p) != null) {
                    return d;
                }
            }
        }
        return null;
    }
}