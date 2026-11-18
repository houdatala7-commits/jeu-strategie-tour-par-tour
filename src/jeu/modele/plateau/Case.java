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
 */
public class Case {

    private TypeCase type;
    private Combattant occupant;                       // null si aucun combattant
    private final List<ElementPlateau> elements = new ArrayList<>();

    public Case() {
        this(TypeCase.LIBRE);
    }

    public Case(TypeCase type) {
        this.type = type;
    }

    // ---------- Type ----------

    public TypeCase getType() {
        return type;
    }

    /**
     * Change le type de la case (utilisé au remplissage initial de la grille).
     * @throws IllegalStateException si on veut transformer en mur une case non vide
     */
    public void setType(TypeCase type) {
        if (type == TypeCase.MUR && (occupant != null || !elements.isEmpty())) {
            throw new IllegalStateException("Impossible de construire un mur sur une case non vide");
        }
        this.type = type;
    }

    public boolean estMur() {
        return type == TypeCase.MUR;
    }

    // ---------- Occupant ----------

    public Combattant getOccupant() {
        return occupant;
    }

    public boolean estOccupee() {
        return occupant != null;
    }

    /**
     * Place (ou retire avec null) un combattant sur la case.
     * @throws IllegalStateException si la case est un mur ou déjà occupée par un autre combattant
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

    /** Un combattant peut s'y déplacer : ni mur, ni autre combattant. */
    public boolean estLibre() {
        return !estMur() && occupant == null;
    }

    /** Un tir la traverse : tout sauf un mur (un combattant ne l'arrête pas, il est touché). */
    public boolean laissePasserLesTirs() {
        return !estMur();
    }

    // ---------- Éléments ----------

    /** Vue en lecture seule : on modifie uniquement via ajouterElement / retirerElement. */
    public List<ElementPlateau> getElements() {
        return Collections.unmodifiableList(elements);
    }

    public void ajouterElement(ElementPlateau e) {
        if (estMur()) {
            throw new IllegalStateException("Aucun élément sur un mur");
        }
        elements.add(e);
    }

    public boolean retirerElement(ElementPlateau e) {
        return elements.remove(e);
    }

    public boolean contientElement() {
        return !elements.isEmpty();
    }
}