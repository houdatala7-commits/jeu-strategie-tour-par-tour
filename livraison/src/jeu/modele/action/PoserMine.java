package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.Explosif;
import jeu.modele.element.Mine;
import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

/**
 * Action de pose d'une mine.
 *
 * Seule particularité par rapport au squelette : consomme une munition
 * de type MINE et crée une Mine avec les dégâts d'explosion configurés.
 *
 * @author MOALI & TALAMALEK
 */
public class PoserMine extends PoserExplosif {

    /**
     * Crée une action de pose de mine.
     *
     * @param voisine    direction vers la case cible
     * @param visibilite visibilité de la mine
     */
    public PoserMine(Direction voisine, Visibilite visibilite) {
        super(voisine, visibilite);
    }

    /**
     * Consomme une munition de type MINE.
     *
     * @return TypeArme.MINE
     */
    @Override
    protected TypeArme typeArme() {
        return TypeArme.MINE;
    }

    /**
     * Crée la mine à poser sur la case cible.
     *
     * @param position position de la mine
     * @param poseur   combattant qui pose (propriétaire)
     * @param p        partie en cours (pour les paramètres)
     * @return la mine prête à être posée
     */
    @Override
    protected Explosif creer(Position position, Combattant poseur, Partie p) {
        return new Mine(position, getVisibilite(), poseur, p.getParametres().getDegatsExplosion());
    }
}