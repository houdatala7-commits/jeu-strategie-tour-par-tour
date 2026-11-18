package jeu.modele.plateau;

import java.util.ArrayList;
import java.util.List;

/**
 * Les 8 directions possibles autour d'une case, chacune portant son
 * vecteur de décalage (dx, dy).
 *
 * Les déplacements d'une case et les tirs n'autorisent que les 4
 * directions orthogonales (HAUT, BAS, GAUCHE, DROITE), conformément
 * aux règles du jeu. La pose de mines et de bombes autorise les 8
 * directions (les 8 cases voisines).
 *
 * Convention d'axes : y=0 en haut, y croît vers le bas. HAUT a donc
 * dy=-1 et BAS a dy=+1.
 * 
 * @author MOALI & TALAMALEK 
 */
public enum Direction {

    HAUT(0, -1),
    BAS(0, 1),
    GAUCHE(-1, 0),
    DROITE(1, 0),
    HAUT_GAUCHE(-1, -1),
    HAUT_DROITE(1, -1),
    BAS_GAUCHE(-1, 1),
    BAS_DROITE(1, 1);

    /** Décalage appliqué à la colonne x. */
    private final int dx;

    /** Décalage appliqué à la ligne y. */
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** @return le décalage sur x */
    public int getDx() {
        return dx;
    }

    /** @return le décalage sur y */
    public int getDy() {
        return dy;
    }

    /**
     * Indique si cette direction est orthogonale (pas de diagonale).
     *
     * @return true pour HAUT, BAS, GAUCHE, DROITE
     */
    public boolean estOrthogonale() {
        return dx == 0 || dy == 0;
    }

    /**
     * Renvoie les 4 directions autorisées pour un déplacement ou un tir.
     * Chaque appel crée une nouvelle liste : le retour peut être modifié
     * sans risque pour les autres appelants.
     *
     * @return une liste contenant HAUT, BAS, GAUCHE, DROITE
     */
    public static List<Direction> orthogonales() {
        List<Direction> res = new ArrayList<>();
        for (Direction d : values()) {
            if (d.estOrthogonale()) {
                res.add(d);
            }
        }
        return res;
    }
}