package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.Bombe;
import jeu.modele.element.Explosif;
import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.regle.Partie;

/**
 * Action de pose d'une bombe.
 *
 * Seule particularité par rapport au squelette : consomme une munition
 * de type BOMBE et crée une Bombe avec les dégâts et le délai
 * configurés.
 *
 * @author MOALI & TALAMALEK
 */
public class PoserBombe extends PoserExplosif {

    /**
     * Crée une action de pose de bombe.
     *
     * @param voisine    direction vers la case cible
     * @param visibilite visibilité de la bombe
     */
    public PoserBombe(Direction voisine, Visibilite visibilite) {
        super(voisine, visibilite);
    }

    /**
     * Consomme une munition de type BOMBE.
     *
     * @return TypeArme.BOMBE
     */
    @Override
    protected TypeArme typeArme() {
        return TypeArme.BOMBE;
    }

    /**
     * Crée la bombe à poser sur la case cible. Contrairement à la mine,
     * la bombe a besoin d'un paramètre supplémentaire : le délai avant
     * explosion.
     *
     * @param position position de la bombe
     * @param poseur   combattant qui pose (propriétaire)
     * @param p        partie en cours (pour les paramètres)
     * @return la bombe prête à être posée
     */
    @Override
    protected Explosif creer(Position position, Combattant poseur, Partie p) {
        return new Bombe(position, getVisibilite(), poseur, p.getParametres().getDegatsExplosion(), p.getParametres().getDelaiBombe());
    }
}