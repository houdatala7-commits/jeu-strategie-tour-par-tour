package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.Explosif;
import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

/**
 * Squelette commun de pose d'un explosif sur l'une des 8 cases voisines
 * du combattant.
 *
 * Implémente le Pattern Template Method : les méthodes estValide et
 * executer sont finales et définissent la séquence fixe (validation,
 * consommation de munition, ajout sur la grille). Les sous-classes ne
 * disent QUE quel explosif créer via le Factory Method creer() et
 * quelle munition consommer via typeArme().
 *
 * Ce double pattern évite toute duplication : si on ajoute un nouveau
 * type d'explosif (ex: grenade), il suffit de créer une nouvelle
 * sous-classe sans toucher au squelette.
 *
 * @author MOALI & TALAMALEK
 */
public abstract class PoserExplosif implements Action {

    /** Direction vers la case voisine où poser l'explosif. */
    private final Direction voisine;

    /** Visibilité de l'explosif posé. */
    private final Visibilite visibilite;

    /**
     * Crée une action de pose.
     *
     * @param voisine    direction vers la case cible
     * @param visibilite visibilité de l'explosif
     */
    protected PoserExplosif(Direction voisine, Visibilite visibilite) {
        this.voisine = voisine;
        this.visibilite = visibilite;
    }

    /**
     * Valide la pose : munition disponible et case cible franchissable.
     * Méthode finale pour garantir la même validation pour toutes les
     * sous-classes.
     *
     * @param c combattant qui pose
     * @param p partie en cours
     * @return true si la pose est possible
     */
    @Override
    public final boolean estValide(Combattant c, Partie p) {
        Position cible = c.getPosition().decale(voisine);
        return c.aMunition(typeArme()) && p.getGrille().estFranchissable(cible);
    }

    /**
     * Exécute la pose : consomme une munition, crée l'explosif via
     * le Factory Method creer(), et l'ajoute sur la grille.
     * Méthode finale pour garantir la même séquence.
     *
     * @param c combattant qui pose
     * @param p partie en cours
     */
    @Override
    public final void executer(Combattant c, Partie p) {
        Position cible = c.getPosition().decale(voisine);
        c.consommerMunition(typeArme());
        p.getGrille().ajouterElement(creer(cible, c, p));
    }

    /** @return la visibilité de l'explosif posé */
    protected Visibilite getVisibilite() {
        return visibilite;
    }

    /**
     * Quelle munition cette pose consomme-t-elle ?
     * Étape variable du Template Method.
     *
     * @return le type d'arme consommée
     */
    protected abstract TypeArme typeArme();

    /**
     * Fabrique l'explosif à poser (Factory Method).
     * Étape variable du Template Method.
     *
     * @param position position de l'explosif
     * @param poseur   combattant qui pose (propriétaire)
     * @param p        partie en cours (pour accéder aux paramètres)
     * @return l'explosif à poser
     */
    protected abstract Explosif creer(Position position, Combattant poseur, Partie p);
}