package jeu.modele.plateau;


/**
 * Type d'une case de la grille.
 *
 * Soit LIBRE (case normale, franchissable), soit MUR (case
 * infranchissable par les combattants et les tirs, conformément
 * aux règles du jeu).
 *
 * @author MOALI & TALAMALEK
 */
public enum TypeCase {
    LIBRE,
    MUR
}