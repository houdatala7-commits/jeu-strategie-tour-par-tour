package jeu.modele.element;

/**
 * Niveau de visibilité d'un élément posé sur le plateau.
 *
 * Conformément aux règles du jeu, les explosifs (mines et bombes)
 * peuvent être visibles par tous ou uniquement par le joueur qui
 * les a posés.
 *
 * @author MOALI & TALAMALEK
 */
public enum Visibilite {
    PUBLIQUE,       // visible par tous les combattants
    PRIVEE          // visible seulement par celui qui l'a posé
}