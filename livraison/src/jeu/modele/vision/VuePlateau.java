package jeu.modele.vision;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.Parametres;

import java.util.List;

/**
 * Contrat définissant ce qu'un observateur peut voir du plateau.
 *
 * Cette interface est implémentée par deux classes :
 *   - PlateauComplet : la vue réelle, qui montre tout (fenêtre générale).
 *   - ProxyJoueur : un proxy qui filtre les éléments privés pour un
 *     joueur spécifique.
 *
 * Les robots et l'interface graphique ne dépendent que de cette
 * interface. Ils ignorent s'ils manipulent la vraie vue ou un proxy.
 *
 * @author MOALI & TALAMALEK
 */
public interface VuePlateau {

    /** @return la largeur du plateau */
    int getLargeur();

    /** @return la hauteur du plateau */
    int getHauteur();

    /**
     * Renvoie le type de la case (LIBRE ou MUR).
     *
     * @param p position de la case
     * @return le type de la case
     */
    TypeCase getType(Position p);

    /**
     * Renvoie le combattant présent sur la case, ou null s'il n'y en a pas.
     *
     * @param p position de la case
     * @return le combattant occupant, ou null
     */
    Combattant getOccupant(Position p);

    /**
     * Renvoie les éléments de la case que l'observateur a le droit de voir.
     * Un ProxyJoueur ne retournera pas les éléments privés des autres.
     *
     * @param p position de la case
     * @return liste des éléments visibles
     */
    List<ElementPlateau> getElementsVisibles(Position p);

    /** @return la liste des combattants encore en vie */
    List<Combattant> getCombattants();

    /** @return les paramètres de la partie (taille, coûts, dégâts...) */
    Parametres getParametres();

    /**
     * Vérifie si une position est à l'intérieur des limites du plateau.
     * Méthode par défaut pour éviter la duplication de code.
     *
     * @param p position à tester
     * @return true si la position est valide
     */
    default boolean estDansGrille(Position p) {
        return p.getX() >= 0 && p.getX() < getLargeur()
                && p.getY() >= 0 && p.getY() < getHauteur();
    }
}