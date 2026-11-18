package jeu.modele.vision;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.Parametres;
import jeu.modele.regle.Partie;

import java.util.ArrayList;
import java.util.List;

/**
 * Vue complète du plateau (RealSubject dans le pattern Proxy).
 *
 * Montre absolument tout, y compris les mines et bombes privées.
 * Utilisée pour la fenêtre d'affichage générale et comme cible
 * de délégation pour les ProxyJoueur.
 *
 * @author MOALI & TALAMALEK
 */
public class PlateauComplet implements VuePlateau {

    /** La partie dont on observe le plateau. */
    private final Partie partie;

    /**
     * Crée une vue complète.
     *
     * @param partie la partie à observer
     */
    public PlateauComplet(Partie partie) {
        this.partie = partie;
    }

    @Override
    public int getLargeur() {
        return partie.getGrille().getLargeur();
    }

    @Override
    public int getHauteur() {
        return partie.getGrille().getHauteur();
    }

    @Override
    public TypeCase getType(Position p) {
        return partie.getGrille().getCase(p).getType();
    }

    @Override
    public Combattant getOccupant(Position p) {
        return partie.getCombattantEn(p);
    }

    @Override
    public List<ElementPlateau> getElementsVisibles(Position p) {
        // On renvoie une copie pour ne pas exposer la liste interne de la grille
        return new ArrayList<>(partie.getGrille().getElementsEn(p));
    }

    @Override
    public List<Combattant> getCombattants() {
        return partie.getCombattantsVivants();
    }

    @Override
    public Parametres getParametres() {
        return partie.getParametres();
    }
}