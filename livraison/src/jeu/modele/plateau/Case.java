package jeu.modele.plateau;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Une case de la grille. Elle connaît son type (libre ou mur), le combattant
 * qui l'occupe éventuellement, et les éléments posés dessus (pastille, mines, bombes).
 *
 * Invariant : une case MUR n'a ni occupant ni élément.
 * 
 * @author MOALI & TALAMALEK
 */
public class Case {

    /** Type de la case (LIBRE ou MUR). */
    private TypeCase type;

    /** Combattant occupant la case, ou null si la case est vide. */
    private Combattant occupant;

    /** Éléments posés sur la case (pastille, mine, bombe...). */
    private final List<ElementPlateau> elements = new ArrayList<>();

    /**
     * Crée une case LIBRE (cas le plus courant).
     */
    public Case() {
        this(TypeCase.LIBRE);
    }

    /**
     * Crée une case du type donné.
     *
     * @param type LIBRE ou MUR
     */
    public Case(TypeCase type) {
        this.type = type;
    }

    // ---------- Type ----------

    /** @return le type de la case */
    public TypeCase getType() {
        return type;
    }

    /**
     * Change le type de la case (utilisé au remplissage initial de la grille).
     *
     * @param type nouveau type
     * @throws IllegalStateException si on tente de transformer en MUR
     *         une case actuellement occupée ou contenant des éléments
     */
    public void setType(TypeCase type) {
        if (type == TypeCase.MUR && (occupant != null || !elements.isEmpty())) {
            throw new IllegalStateException("Impossible de construire un mur sur une case non vide");
        }
        this.type = type;
    }

    /** @return true si la case est un mur */
    public boolean estMur() {
        return type == TypeCase.MUR;
    }

    // ---------- Occupant ----------

    /** @return le combattant occupant la case, ou null si vide */
    public Combattant getOccupant() {
        return occupant;
    }

    /** @return true si un combattant occupe la case */
    public boolean estOccupee() {
        return occupant != null;
    }

    /**
     * Place (ou retire avec null) un combattant sur la case.
     *
     * @param c combattant à placer, ou null pour libérer la case
     * @throws IllegalStateException si la case est un mur, ou si elle
     *         est déjà occupée par un autre combattant
     */
    public void setOccupant(Combattant c) {
        if (c != null) {
            if (estMur()) {
                throw new IllegalStateException("Un combattant ne peut pas être sur un mur");
            }
            if (occupant != null && occupant != c) {
                throw new IllegalStateException("Case déjà occupée");
            }
        }
        this.occupant = c;
    }

    /**
     * Indique si un combattant peut s'y déplacer : ni mur, ni autre
     * combattant déjà présent.
     *
     * @return true si la case est franchissable et vide
     */
    public boolean estLibre() {
        return !estMur() && occupant == null;
    }

    /**
     * Indique si un tir peut traverser cette case.
     *
     * Un mur bloque le tir. Un combattant, en revanche, n'arrête PAS
     * le tir : il est touché, mais le projectile continue derrière lui
     * (dans la limite de la portée). C'est pourquoi cette méthode ne
     * regarde QUE le type de case, jamais l'occupant.
     *
     * @return true si un tir peut traverser la case
     */
    public boolean laissePasserLesTirs() {
        return !estMur();
    }

    // ---------- Éléments ----------

    /**
     * Renvoie la liste des éléments posés sur la case, en LECTURE SEULE.
     * Pour modifier, utiliser ajouterElement / retirerElement.
     *
     * @return une vue non modifiable de la liste des éléments
     */
    public List<ElementPlateau> getElements() {
        return Collections.unmodifiableList(elements);
    }

    /**
     * Ajoute un élément sur la case.
     *
     * @param e élément à ajouter (pastille, mine, bombe...)
     * @throws IllegalStateException si la case est un mur
     */
    public void ajouterElement(ElementPlateau e) {
        if (estMur()) {
            throw new IllegalStateException("Aucun élément sur un mur");
        }
        elements.add(e);
    }

    /**
     * Retire un élément de la case (par exemple, une pastille consommée
     * ou une mine explosée).
     *
     * @param e élément à retirer
     * @return true si l'élément était présent et a été retiré
     */
    public boolean retirerElement(ElementPlateau e) {
        return elements.remove(e);
    }

    /** @return true si au moins un élément est posé sur la case */
    public boolean contientElement() {
        return !elements.isEmpty();
    }
}