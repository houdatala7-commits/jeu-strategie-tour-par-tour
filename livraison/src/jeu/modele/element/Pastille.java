package jeu.modele.element;

import jeu.modele.combattant.Combattant;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

/**
 * Pastille d'énergie.
 *
 * Quand un combattant arrive sur sa case, la pastille lui donne
 * immédiatement son énergie puis se retire de la grille (elle est
 * consommée). Elle est toujours publique et n'a pas de propriétaire :
 * c'est un bonus neutre que tous les joueurs peuvent voir.
 *
 * La Pastille ne redéfinit pas surFinDeTour : elle n'a aucun
 * comportement à exécuter en fin de tour, elle attend simplement
 * qu'un combattant passe sur sa case.
 *
 * @author MOALI & TALAMALEK
 */
public class Pastille extends ElementPlateau {

    /** Quantité d'énergie rendue au combattant qui la ramasse. */
    private final int energie;

    /**
     * Crée une pastille d'énergie.
     * Le constructeur simplifié de ElementPlateau (visibilité PUBLIQUE,
     * sans propriétaire) est utilisé : une pastille est toujours
     * publique et n'appartient à personne.
     *
     * @param position position de la pastille sur la grille
     * @param energie  quantité d'énergie à donner
     */
    public Pastille(Position position, int energie) {
        super(position);
        this.energie = energie;
    }

    /** @return la quantité d'énergie rendue par cette pastille */
    public int getEnergie() {
        return energie;
    }

    /** @return le type de l'élément (PASTILLE) */
    @Override
    public TypeElement getType() {
        return TypeElement.PASTILLE;
    }

    /**
     * Donne l'énergie au combattant qui vient d'arriver sur la case,
     * puis retire la pastille de la grille (elle est consommée et ne
     * peut pas être ramassée deux fois).
     *
     * @param c combattant qui vient de marcher sur la pastille
     * @param p partie en cours
     */
    @Override
    public void surArrivee(Combattant c, Partie p) {
        c.gagnerEnergie(energie);
        p.getGrille().retirerElement(this);
    }
}