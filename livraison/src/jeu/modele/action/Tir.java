package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;
import jeu.modele.zone.Zone;
import jeu.modele.zone.ZoneCase;
import jeu.modele.zone.ZoneComposite;

/**
 * Action de tir dans l'une des 4 directions orthogonales
 * (GAUCHE/DROITE pour l'horizontal, HAUT/BAS pour le vertical).
 *
 * Le tir touche toutes les cases traversées jusqu'à la portée
 * maximale (paramètres), en s'arrêtant devant un mur ou le bord de la
 * grille. Les combattants présents sur ces cases subissent tous les
 * dégâts de tir (un combattant n'arrête pas le projectile, il le
 * prend).
 *
 * @author MOALI & TALAMALEK
 */
public class Tir implements Action {

    /** Direction du tir (doit être orthogonale). */
    private final Direction direction;

    /**
     * Crée une action de tir.
     *
     * @param direction direction du tir
     */
    public Tir(Direction direction) {
        this.direction = direction;
    }

    /**
     * Valide le tir : direction orthogonale et au moins une munition
     * de type TIR disponible.
     *
     * @param c combattant qui tire
     * @param p partie en cours
     * @return true si le tir est possible
     */
    @Override
    public boolean estValide(Combattant c, Partie p) {
        return direction.estOrthogonale() && c.aMunition(TypeArme.TIR);
    }

    /**
     * Exécute le tir : consomme une munition, calcule la zone touchée
     * et inflige les dégâts de tir à tous les combattants de la zone.
     *
     * @param c combattant qui tire
     * @param p partie en cours
     */
    @Override
    public void executer(Combattant c, Partie p) {
        c.consommerMunition(TypeArme.TIR);
        p.infligerDegats(zoneTouchee(c, p), p.getParametres().getDegatsTir());
    }

    /**
     * Calcule la zone touchée par le tir : toutes les cases franchissables
     * à partir de la position du tireur, dans la direction du tir, jusqu'à
     * la portée maximale. S'arrête devant un mur ou le bord de la grille.
     *
     * @param c combattant qui tire
     * @param p partie en cours
     * @return zone composite contenant les cases traversées
     */
    public Zone zoneTouchee(Combattant c, Partie p) {
        Grille g = p.getGrille();
        ZoneComposite zone = new ZoneComposite();
        Position courante = c.getPosition();
        for (int i = 1; i <= p.getParametres().getPorteeTir(); i++) {
            courante = courante.decale(direction);
            if (!g.estFranchissable(courante)) {
                break; // bord de grille ou mur : le tir s'arrête
            }
            zone.ajouter(new ZoneCase(courante));
        }
        return zone;
    }
}