package jeu.modele.element;

import jeu.modele.combattant.Combattant;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

/**
 * Classe abstraite représentant tout objet posé sur une case du
 * plateau : pastille, mine ou bombe.
 * 
 * 
 * @author MOALI & TALAMALEK
 */
public abstract class ElementPlateau {

    /** Position de l'élément sur la grille. */
    private final Position position;

    /** Visibilité de l'élément (publique ou privée). */
    private final Visibilite visibilite;

    /** Combattant propriétaire (null pour un élément public, comme une pastille). */
    private final Combattant proprietaire;

    /**
     * Crée un nouvel élément.
     *
     * @param position    position sur la grille
     * @param visibilite  visibilité de l'élément
     * @param proprietaire propriétaire (obligatoire si la visibilité est PRIVEE)
     * @throws IllegalArgumentException si l'élément est PRIVEE sans propriétaire
     */
    public ElementPlateau(Position position, Visibilite visibilite, Combattant proprietaire) {
        if (visibilite == Visibilite.PRIVEE && proprietaire == null) {
            throw new IllegalArgumentException("Un élément privé doit avoir un propriétaire");
        }
        this.position = position;
        this.visibilite = visibilite;
        this.proprietaire = proprietaire;
    }

    /**
     * Crée un élément public sans propriétaire (ex : une pastille).
     *
     * @param position position sur la grille
     */
    public ElementPlateau(Position position) {
        this(position, Visibilite.PUBLIQUE, null);
    }

    /** @return la position de l'élément */
    public Position getPosition() {
        return position;
    }

    /** @return la visibilité de l'élément */
    public Visibilite getVisibilite() {
        return visibilite;
    }

    /** @return le propriétaire de l'élément, ou null s'il n'y en a pas */
    public Combattant getProprietaire() {
        return proprietaire;
    }

    /**
     * Indique si l'élément est visible par le combattant donné.
     *
     * Un élément PUBLIC est visible par tout le monde. Un élément
     * PRIVEE n'est visible que par son propriétaire.
     *
     * C'est cette méthode qui sert de point d'entrée au filtrage
     * effectué par ProxyJoueur.
     *
     * @param c combattant à tester
     * @return true si le combattant peut voir l'élément
     */
    public boolean estVisiblePour(Combattant c) {
        return visibilite == Visibilite.PUBLIQUE || proprietaire == c;
    }

    /**
     * Renvoie le type (nature) de l'élément, utile pour l'affichage.
     *
     * @return le type d'élément
     */
    public abstract TypeElement getType();

    /**
     * Appelé lorsqu'un combattant arrive sur la case de cet élément.
     * La sous-classe décide de la réaction (consommation, explosion...).
     *
     * @param c combattant qui vient d'arriver
     * @param p partie en cours (pour infliger des dégâts, retirer l'élément, etc.)
     */
    public abstract void surArrivee(Combattant c, Partie p);

    /**
     * Appelé à la fin de chaque tour. Ne fait rien par défaut
     * (seule la Bombe en a besoin pour son compte à rebours).
     *
     * @param p partie en cours
     */
    public void surFinDeTour(Partie p) {
    }
}