package jeu.vue;

import jeu.modele.plateau.Direction;

/**
 * Visée à la souris.
 *
 * Traduit un glissement de souris en direction de tir : l'axe dominant l'emporte,
 * donc on ne tire jamais en diagonale. Classe utilitaire sans état, séparée de la fenêtre
 * pour pouvoir être testée sans écran.
 *
 * @author MOALI & TALAMALEK
 */
final class Visee {

    /**
     * Constructeur privé : classe utilitaire, on utilise seulement direction().
     */
    private Visee() {
    }

    /**
     * Donne la direction de tir correspondant à la position de la souris.
     * En cas d'égalité entre les deux axes, l'horizontale l'emporte.
     *
     * @param dx l'écart horizontal en pixels entre le combattant et la souris
     * @param dy l'écart vertical en pixels entre le combattant et la souris
     * @param seuilPixels en dessous de cette distance on ne vise pas
     * @return HAUT, BAS, GAUCHE ou DROITE, ou null si la souris est trop près
     */
    static Direction direction(int dx, int dy, int seuilPixels) {
        if (Math.max(Math.abs(dx), Math.abs(dy)) < seuilPixels) {
            return null;
        }
        if (Math.abs(dx) >= Math.abs(dy)) {
            return dx > 0 ? Direction.DROITE : Direction.GAUCHE;
        }
        return dy > 0 ? Direction.BAS : Direction.HAUT;
    }
}