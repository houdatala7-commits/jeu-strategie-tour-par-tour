package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

import java.util.ArrayList;

/**
 * Action de déplacement d'une case dans l'une des 4 directions
 * orthogonales (HAUT, BAS, GAUCHE, DROITE).
 *
 * L'action est valide si la direction est orthogonale, si la case
 * d'arrivée est dans la grille, non-mur et libre de tout occupant.
 *
 * À l'exécution, la case d'origine est libérée, la case d'arrivée est
 * occupée, la position du combattant est mise à jour, puis les effets
 * des éléments posés sur la case d'arrivée sont déclenchés
 * (surArrivee) : une pastille est ramassée, une mine explose.
 *
 * @author MOALI & TALAMALEK
 */
public class Deplacement implements Action {

    /** Direction du déplacement. */
    private final Direction direction;

    /**
     * Crée une action de déplacement.
     *
     * @param direction direction du déplacement
     */
    public Deplacement(Direction direction) {
        this.direction = direction;
    }

    /**
     * Vérifie que le déplacement est possible.
     * Conditions : direction orthogonale, case d'arrivée dans la
     * grille, non-mur, et non-occupée.
     *
     * @param c combattant qui se déplace
     * @param p partie en cours
     * @return true si le déplacement est possible
     */
    @Override
    public boolean estValide(Combattant c, Partie p) {
        if (!direction.estOrthogonale()) {
            return false; // pas de diagonale pour se déplacer
        }
        Position destination = c.getPosition().decale(direction);
        Grille g = p.getGrille();
        return g.estFranchissable(destination) && g.getCase(destination).estLibre();
    }

    /**
     * Exécute le déplacement : libère l'ancienne case, occupe la
     * nouvelle, met à jour la position du combattant, puis déclenche
     * les effets des éléments sur la case d'arrivée.
     *
     * Une copie de la liste des éléments est utilisée pour éviter une
     * ConcurrentModificationException quand un élément se retire de la
     * grille pendant son propre surArrivee.
     *
     * @param c combattant qui se déplace
     * @param p partie en cours
     */
    @Override
    public void executer(Combattant c, Partie p) {
        Grille g = p.getGrille();
        Position destination = c.getPosition().decale(direction);

        g.getCase(c.getPosition()).setOccupant(null);
        g.getCase(destination).setOccupant(c);
        c.setPosition(destination);

        // Copie de la liste : un élément (mine, pastille) se retire de la case pendant la boucle.
        for (ElementPlateau e : new ArrayList<>(g.getElementsEn(destination))) {
            e.surArrivee(c, p);
        }
    }
}