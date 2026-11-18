package jeu.modele.element;

import jeu.modele.combattant.Combattant;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;
import jeu.modele.zone.Zone;
import jeu.modele.zone.ZoneCase;

/**
 * Mine : explose quand un combattant se place sur sa case.
 * Son explosion ne touche que sa propre case.
 *
 * @author MOALI & TALAMALEK
 */
public class Mine extends Explosif {

    /**
     * Crée une mine.
     *
     * @param position    position sur la grille
     * @param visibilite  visibilité de la mine (publique ou privée)
     * @param proprietaire propriétaire de la mine (obligatoire si privée)
     * @param degats      dégâts infligés par l'explosion
     */
    public Mine(Position position, Visibilite visibilite, Combattant proprietaire, int degats) {
        super(position, visibilite, proprietaire, degats);
    }

    /** @return le type de l'élément (MINE) */
    @Override
    public TypeElement getType() {
        return TypeElement.MINE;
    }

    /**
     * Déclenche l'explosion immédiatement dès qu'un combattant
     * arrive sur la case de la mine.
     *
     * @param c combattant qui vient de marcher sur la mine
     * @param p partie en cours
     */
    @Override
    public void surArrivee(Combattant c, Partie p) {
        exploser(p);
    }

    /**
     * La mine ne touche qu'une seule case : la sienne.
     *
     * @param p partie en cours
     * @return une zone ne contenant que la case de la mine
     */
    @Override
    protected Zone zoneTouchee(Partie p) {
        return new ZoneCase(getPosition());
    }
}