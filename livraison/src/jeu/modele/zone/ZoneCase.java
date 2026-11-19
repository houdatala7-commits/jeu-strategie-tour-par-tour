package jeu.modele.zone;

import jeu.modele.plateau.Position;

import java.util.List;

/**
 * Implémentation feuille du Pattern Composite : une zone réduite à
 * une seule case.
 *
 * Représente le cas le plus simple d'une zone. C'est cette classe que
 * la Mine utilise pour dire que son explosion ne touche qu'une case.
 *
 * @author MOALI & TALAMALEK
 */
public class ZoneCase implements Zone {

    /** La position unique de cette zone. */
    private final Position position;

    /**
     * Crée une zone d'une seule case.
     *
     * @param position la position de la case
     */
    public ZoneCase(Position position) {
        this.position = position;
    }

    /**
     * Renvoie une liste contenant uniquement la position de cette case.
     *
     * @return liste à un seul élément
     */
    @Override
    public List<Position> positions() {
        return List.of(position);
    }

    /**
     * Vérifie si la position testée est celle de cette case.
     *
     * @param p position à tester
     * @return true si p est égale à la position de la case
     */
    @Override
    public boolean contient(Position p) {
        return position.equals(p);
    }
}