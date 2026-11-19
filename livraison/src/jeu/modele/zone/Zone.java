package jeu.modele.zone;

import jeu.modele.plateau.Position;

import java.util.List;

/**
 * Représente un ensemble de positions sur la grille (Pattern Composite).
 *
 * Une Zone peut être une simple case (ZoneCase) ou un assemblage
 * d'autres zones (ZoneComposite), qui peuvent elles-mêmes être des
 * composites. Grâce à cette interface commune, le moteur du jeu
 * manipule une seule case ou un groupe de cases de manière totalement
 * identique.
 *
 * @author MOALI & TALAMALEK
 */
public interface Zone {

    /**
     * Renvoie toutes les positions contenues dans la zone, sans doublon.
     *
     * @return liste des positions
     */
    List<Position> positions();

    /**
     * Indique si la position donnée fait partie de la zone.
     *
     * @param p position à tester
     * @return true si la position est dans la zone
     */
    boolean contient(Position p);
}