package jeu.modele.plateau;

/**
 * Coordonnée (x, y) d'une case sur la grille.
 *
 * Classe immuable : une position ne change jamais. Pour "se déplacer",
 * on crée une nouvelle Position via decale(Direction) et on laisse
 * l'ancienne intacte. Ce choix évite les effets de bord : une méthode
 * ne peut pas déplacer un combattant à son insu.
 *
 * Convention d'axes : x = colonne (0 à gauche, croît vers la droite),
 * y = ligne (0 en haut, croît vers le bas).
 *
 * L'égalité est définie par valeur (equals/hashCode) : deux Position
 * de mêmes coordonnées sont égales, ce qui permet d'utiliser Position
 * comme clé de HashMap ou élément de HashSet.
 * 
 * @author MOALI & TALAMALEK 
 */
public class Position {

    /** Colonne (0 = à gauche). */
    private final int x;

    /** Ligne (0 = en haut). */
    private final int y;

    /**
     * Crée une nouvelle position.
     *
     * @param x colonne
     * @param y ligne
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /** @return la colonne */
    public int getX() {
        return x;
    }

    /** @return la ligne */
    public int getY() {
        return y;
    }

    /**
     * Renvoie une NOUVELLE position, voisine de celle-ci dans la
     * direction donnée. La position courante n'est pas modifiée.
     *
     * @param d direction du décalage
     * @return la position voisine
     */
    public Position decale(Direction d) {
        return new Position(x + d.getDx(), y + d.getDy());
    }

    /**
     * Distance "à pied" (Manhattan) entre cette position et une autre :
     * somme des écarts horizontaux et verticaux.
     *
     * @param autre position cible
     * @return nombre de déplacements orthogonaux pour rejoindre l'autre
     */
    public int distanceManhattan(Position autre) {
        return Math.abs(x - autre.x) + Math.abs(y - autre.y);
    }

    /**
     * Deux positions sont égales si elles ont les mêmes coordonnées.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return x == p.x && y == p.y;
    }

    /**
     * Hash cohérent avec equals, pour usage dans HashMap/HashSet.
     */
    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    /** Représentation lisible, ex. "(2,1)". */
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}