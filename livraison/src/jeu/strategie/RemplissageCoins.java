package jeu.strategie;

import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.regle.GenerateurAleatoire;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Les joueurs démarrent dans les coins (équitable) ; murs et pastilles au hasard.
 *
 * @author MOALI & TALAMALEK
 */
public class RemplissageCoins extends RemplissageBase {

    /**
     * Construit un remplissage par les coins.
     *
     * @param nbMurs le nombre de murs à poser
     * @param nbPastilles le nombre de pastilles à poser
     */
    public RemplissageCoins(int nbMurs, int nbPastilles) {
        super(nbMurs, nbPastilles);
    }

    /**
     * Choisit les départs dans les coins, puis au hasard s'il y a plus de joueurs que de coins.
     *
     * @param grille la grille à remplir
     * @param nbJoueurs le nombre de joueurs
     * @return la liste des positions de départ
     */
    @Override
    protected List<Position> choisirDeparts(Grille grille, int nbJoueurs) {
        int l = grille.getLargeur() - 1;
        int h = grille.getHauteur() - 1;
        Set<Position> coins = new LinkedHashSet<>(List.of(
                new Position(0, 0), new Position(l, h), new Position(l, 0), new Position(0, h)));

        List<Position> departs = new ArrayList<>(coins);
        if (departs.size() > nbJoueurs) {
            return new ArrayList<>(departs.subList(0, nbJoueurs));
        }
        // Plus de joueurs que de coins : les suivants sont placés au hasard.
        List<Position> autres = toutesLesPositions(grille);
        autres.removeAll(departs);
        GenerateurAleatoire.getInstance().melanger(autres);
        departs.addAll(autres.subList(0, nbJoueurs - departs.size()));
        return departs;
    }
}