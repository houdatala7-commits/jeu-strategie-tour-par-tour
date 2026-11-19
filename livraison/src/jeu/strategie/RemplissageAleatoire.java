package jeu.strategie;

import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.regle.GenerateurAleatoire;

import java.util.ArrayList;
import java.util.List;

/**
 * Joueurs, murs et pastilles tous placés au hasard.
 *
 * @author MOALI & TALAMALEK
 */
public class RemplissageAleatoire extends RemplissageBase {

    /**
     * Construit un remplissage aléatoire.
     *
     * @param nbMurs le nombre de murs à poser
     * @param nbPastilles le nombre de pastilles à poser
     */
    public RemplissageAleatoire(int nbMurs, int nbPastilles) {
        super(nbMurs, nbPastilles);
    }

    /**
     * Choisit les départs au hasard parmi toutes les cases de la grille.
     *
     * @param grille la grille à remplir
     * @param nbJoueurs le nombre de joueurs
     * @return la liste des positions de départ
     */
    @Override
    protected List<Position> choisirDeparts(Grille grille, int nbJoueurs) {
        List<Position> toutes = toutesLesPositions(grille);
        GenerateurAleatoire.getInstance().melanger(toutes);
        return new ArrayList<>(toutes.subList(0, nbJoueurs));
    }
}