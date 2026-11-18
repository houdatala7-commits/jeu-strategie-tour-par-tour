package jeu.modele.vision;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.Parametres;

import java.util.ArrayList;
import java.util.List;

/**
 * Proxy de vision pour un joueur spécifique.
 *
 * Implémente la même interface que PlateauComplet (VuePlateau) mais
 * filtre les éléments privés qui n'appartiennent pas au joueur
 * observateur. Le reste (taille, murs, occupants) est délégué au
 * plateau réel.
 *
 * Principe : aucune duplication de données. Un seul plateau réel
 * partagé, et un proxy léger par joueur qui contrôle l'accès.
 *
 * @author MOALI & TALAMALEK
 */
public class ProxyJoueur implements VuePlateau {

    /** La vue réelle vers laquelle on délègue. */
    private final VuePlateau reel;

    /** Le joueur à travers les yeux duquel on observe. */
    private final Combattant joueur;

    /**
     * Crée un proxy de vision.
     *
     * @param reel   la vue réelle (souvent un PlateauComplet)
     * @param joueur le combattant qui observe
     */
    public ProxyJoueur(VuePlateau reel, Combattant joueur) {
        this.reel = reel;
        this.joueur = joueur;
    }

    /**
     * Renvoie UNIQUEMENT les éléments visibles par ce joueur.
     * Filtre via ElementPlateau.estVisiblePour(joueur).
     *
     * @param p position de la case
     * @return liste des éléments visibles pour ce joueur
     */
    @Override
    public List<ElementPlateau> getElementsVisibles(Position p) {
        List<ElementPlateau> visibles = new ArrayList<>();
        for (ElementPlateau e : reel.getElementsVisibles(p)) {
            if (e.estVisiblePour(joueur)) {
                visibles.add(e);
            }
        }
        return visibles;
    }

    @Override
    public int getLargeur() {
        return reel.getLargeur();
    }

    @Override
    public int getHauteur() {
        return reel.getHauteur();
    }

    @Override
    public TypeCase getType(Position p) {
        return reel.getType(p);
    }

    @Override
    public Combattant getOccupant(Position p) {
        return reel.getOccupant(p);
    }

    @Override
    public List<Combattant> getCombattants() {
        return reel.getCombattants();
    }

    @Override
    public Parametres getParametres() {
        return reel.getParametres();
    }
}