package jeu.modele.regle;

import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;

import java.util.List;

/**
 * Stratégie de remplissage de la grille (pattern Strategy).
 *
 * Elle décide comment placer les murs et les pastilles au départ,
 * et où démarrent les joueurs. On peut changer d'algorithme
 * sans toucher à la Partie.
 *
 * @author MOALI & TALAMALEK
 */
public interface StrategieRemplissage {

    /**
     * Place les murs et les pastilles sur la grille.
     *
     * @param grille la grille à remplir
     * @param parametres les réglages du jeu (énergie d'une pastille, etc.)
     * @param nbJoueurs le nombre de combattants à placer
     * @return les positions de départ des combattants (toutes différentes et libres)
     */
    List<Position> remplir(Grille grille, Parametres parametres, int nbJoueurs);
}