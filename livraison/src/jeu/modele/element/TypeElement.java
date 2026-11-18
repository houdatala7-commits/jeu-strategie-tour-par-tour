package jeu.modele.element;

/**
 * Nature d'un élément posé sur le plateau.
 *
 * Cet enum est principalement destiné à la vue (interface graphique),
 * qui doit savoir quel dessin ou quelle icône afficher pour chaque
 * élément.
 *
 * @author MOALI & TALAMALEK
 */
public enum TypeElement {
    PASTILLE,
    MINE,
    BOMBE
}