package jeu.modele.element;

import jeu.modele.combattant.Combattant;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;
import jeu.modele.zone.Zone;

/**
 * Classe mère des explosifs (mines et bombes).
 *
 * Implémente le Pattern Template Method : la méthode exploser() définit
 * le squelette d'une explosion (retirer l'élément de la grille, puis
 * infliger les dégâts). Les sous-classes n'ont plus qu'à définir QUELLE
 * zone est touchée en implémentant zoneTouchee().
 *
 * La méthode exploser() est final pour empêcher les sous-classes de
 * briser la logique anti-double-explosion (le test etaitPresent).
 *
 * @author MOALI & TALAMALEK
 */
public abstract class Explosif extends ElementPlateau {

    /** Dégâts infligés par l'explosion. */
    private final int degats;

    /**
     * Crée un explosif.
     *
     * @param position    position sur la grille
     * @param visibilite  visibilité de l'explosif
     * @param proprietaire propriétaire de l'explosif
     * @param degats      dégâts infligés par l'explosion
     */
    public Explosif(Position position, Visibilite visibilite, Combattant proprietaire, int degats) {
        super(position, visibilite, proprietaire);
        this.degats = degats;
    }

    /** @return les dégâts de l'explosion */
    public int getDegats() {
        return degats;
    }

    /**
     * Squelette de l'algorithme d'explosion (Template Method).
     *
     * Retire l'explosif de la grille (pour éviter une double explosion),
     * puis inflige les dégâts à la zone renvoyée par zoneTouchee().
     *
     * @param p partie en cours
     */
    protected final void exploser(Partie p) {
        boolean etaitPresent = p.getGrille().retirerElement(this);
        if (!etaitPresent) {
            return; // a déjà explosé : pas de double effet
        }
        p.infligerDegats(zoneTouchee(p), degats);
    }

    /**
     * Renvoie la zone impactée par l'explosion.
     * Étape variable de l'algorithme, redéfinie par les sous-classes.
     *
     * @param p partie en cours
     * @return la zone touchée
     */
    protected abstract Zone zoneTouchee(Partie p);
}