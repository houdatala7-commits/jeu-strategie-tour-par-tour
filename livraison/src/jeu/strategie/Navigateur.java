package jeu.strategie;

import jeu.modele.element.ElementPlateau;
import jeu.modele.element.TypeElement;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.vision.VuePlateau;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Recherche du plus court chemin par parcours en largeur (BFS).
 * Il travaille sur une VuePlateau : un robot ne planifie donc qu'avec ce qu'il voit
 * (il évite les mines et bombes qu'il voit, pas celles des adversaires qu'il ne voit pas).
 *
 * @author MOALI & TALAMALEK
 */
public class Navigateur {

    /**
     * Cherche la case la plus proche qui vérifie "but" et renvoie le PREMIER pas
     * à faire pour s'en approcher, ou null si aucune n'est atteignable.
     * Les murs, les combattants et les pièges visibles sont des obstacles,
     * sauf une case-but occupée (on peut « arriver » sur un ennemi).
     *
     * @param vue la vue du plateau (ce que le robot voit)
     * @param depart la position de départ
     * @param but le prédicat qui décrit la case recherchée
     * @return le premier pas vers la case la plus proche, ou null si aucune n'est atteignable
     */
    public Direction premierPas(VuePlateau vue, Position depart, Predicate<Position> but) {
        Map<Position, Direction> premierPasVers = new HashMap<>();
        Set<Position> vus = new HashSet<>();
        Deque<Position> file = new ArrayDeque<>();
        vus.add(depart);
        file.add(depart);

        while (!file.isEmpty()) {
            Position courant = file.poll();
            for (Direction d : Direction.orthogonales()) {
                Position suivant = courant.decale(d);
                if (vus.contains(suivant) || !vue.estDansGrille(suivant)
                        || vue.getType(suivant) == TypeCase.MUR || estDangereuse(vue, suivant)) {
                    continue;
                }
                vus.add(suivant);
                Direction premier = courant.equals(depart) ? d : premierPasVers.get(courant);
                if (but.test(suivant)) {
                    return premier;
                }
                if (vue.getOccupant(suivant) != null) {
                    continue;                               // obstacle  on ne passe pas à travers
                }
                premierPasVers.put(suivant, premier);
                file.add(suivant);
            }
        }
        return null;
    }

    /**
     * Indique si une mine ou une bombe visible se trouve sur la case.
     *
     * @param vue la vue du plateau
     * @param p la position à vérifier
     * @return true si la case contient une mine ou une bombe visible
     */
    private boolean estDangereuse(VuePlateau vue, Position p) {
        for (ElementPlateau e : vue.getElementsVisibles(p)) {
            if (e.getType() == TypeElement.MINE || e.getType() == TypeElement.BOMBE) {
                return true;
            }
        }
        return false;
    }
}