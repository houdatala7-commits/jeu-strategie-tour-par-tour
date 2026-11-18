package jeu.modele.element;

import jeu.modele.combattant.Combattant;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;
import jeu.modele.zone.Zone;
import jeu.modele.zone.ZoneCase;
import jeu.modele.zone.ZoneComposite;

/**
 * Bombe : explose au bout d'un certain nombre de tours (compte à rebours),
 * ou immédiatement si un combattant se place dessus.
 *
 * Son explosion touche sa propre case ainsi que les 8 cases voisines.
 * La zone d'effet est construite via le Pattern Composite (ZoneComposite
 * contenant plusieurs ZoneCase).
 *
 * @author MOALI & TALAMALEK
 */
public class Bombe extends Explosif {

    /** Nombre de tours restants avant explosion. */
    private int compteARebours;

    /**
     * Crée une bombe avec un compte à rebours.
     *
     * @param position    position sur la grille
     * @param visibilite  visibilité de la bombe
     * @param proprietaire propriétaire de la bombe
     * @param degats      dégâts infligés par l'explosion
     * @param delai       nombre de tours avant l'explosion automatique
     */
    public Bombe(Position position, Visibilite visibilite, Combattant proprietaire,
                 int degats, int delai) {
        super(position, visibilite, proprietaire, degats);
        this.compteARebours = delai;
    }

    /** @return le nombre de tours restants avant explosion */
    public int getCompteARebours() {
        return compteARebours;
    }

    /** @return le type de l'élément (BOMBE) */
    @Override
    public TypeElement getType() {
        return TypeElement.BOMBE;
    }

    /**
     * Déclenche l'explosion immédiatement si un combattant marche
     * sur la case de la bombe (avant la fin du compte à rebours).
     *
     * @param c combattant qui vient de marcher sur la bombe
     * @param p partie en cours
     */
    @Override
    public void surArrivee(Combattant c, Partie p) {
        exploser(p);
    }

    /**
     * Méthode appelée à chaque fin de tour.
     * Décrémente le compte à rebours et déclenche l'explosion
     * si le compteur atteint zéro.
     *
     * @param p partie en cours
     */
    @Override
    public void surFinDeTour(Partie p) {
        compteARebours--;
        if (compteARebours <= 0) {
            exploser(p);
        }
    }

    /**
     * Calcule la zone d'effet de la bombe : sa propre case, plus les
     * 8 cases voisines (murs compris).
     *
     * Utilise le Pattern Composite : un ZoneComposite regroupe plusieurs
     * ZoneCase. Le moteur de jeu n'aura plus qu'à traiter ce groupe comme
     * une seule grande zone.
     *
     * @param p partie en cours
     * @return la zone composite contenant la case et ses 8 voisines
     */
    @Override
    protected Zone zoneTouchee(Partie p) {
        ZoneComposite zone = new ZoneComposite().ajouter(new ZoneCase(getPosition()));
        for (Position voisine : p.getGrille().voisines(getPosition())) {
            zone.ajouter(new ZoneCase(voisine));
        }
        return zone;
    }
}