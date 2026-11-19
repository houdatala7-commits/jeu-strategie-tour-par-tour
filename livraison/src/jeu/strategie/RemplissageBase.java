package jeu.strategie;

import jeu.modele.element.Pastille;
import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.GenerateurAleatoire;
import jeu.modele.regle.Parametres;
import jeu.modele.regle.StrategieRemplissage;

import java.util.ArrayList;
import java.util.List;

/**
 * Squelette commun : choisir les départs, puis poser murs et pastilles au hasard
 * sur les cases restantes. Seule la façon de choisir les départs change.
 * Note : des murs aléatoires peuvent isoler une zone ; c'est une limite assumée.
 *
 * @author MOALI & TALAMALEK
 */
public abstract class RemplissageBase implements StrategieRemplissage {

    private final int nbMurs;
    private final int nbPastilles;

    /**
     * Construit un remplissage avec un nombre fixé de murs et de pastilles.
     *
     * @param nbMurs le nombre de murs à poser
     * @param nbPastilles le nombre de pastilles à poser
     */
    protected RemplissageBase(int nbMurs, int nbPastilles) {
        this.nbMurs = nbMurs;
        this.nbPastilles = nbPastilles;
    }

    /**
     * Remplit la grille : choisit les départs, puis pose murs et pastilles au hasard
     * sur les cases restantes.
     *
     * @param grille la grille à remplir
     * @param parametres les paramètres de la partie
     * @param nbJoueurs le nombre de joueurs
     * @return la liste des positions de départ
     * @throws IllegalArgumentException si trop d'objets par rapport au nombre de cases
     */
    @Override
    public final List<Position> remplir(Grille grille, Parametres parametres, int nbJoueurs) {
        int total = grille.getLargeur() * grille.getHauteur();
        if (nbJoueurs + nbMurs + nbPastilles > total) {
            throw new IllegalArgumentException("Trop d'objets (" + (nbJoueurs + nbMurs + nbPastilles)
                    + ") pour " + total + " cases");
        }
        List<Position> departs = choisirDeparts(grille, nbJoueurs);

        List<Position> libres = toutesLesPositions(grille);
        libres.removeAll(departs);
        GenerateurAleatoire.getInstance().melanger(libres);

        for (int i = 0; i < nbMurs; i++) {
            grille.getCase(libres.get(i)).setType(TypeCase.MUR);
        }
        for (int i = 0; i < nbPastilles; i++) {
            grille.ajouterElement(new Pastille(libres.get(nbMurs + i), parametres.getEnergiePastille()));
        }
        return departs;
    }

    /**
     * L'étape qui change : où démarrent les joueurs ?
     *
     * @param grille la grille à remplir
     * @param nbJoueurs le nombre de joueurs
     * @return la liste des positions de départ
     */
    protected abstract List<Position> choisirDeparts(Grille grille, int nbJoueurs);

    /**
     * Renvoie toutes les positions de la grille.
     *
     * @param grille la grille
     * @return la liste de toutes les positions
     */
    protected List<Position> toutesLesPositions(Grille grille) {
        List<Position> res = new ArrayList<>();
        for (int y = 0; y < grille.getHauteur(); y++) {
            for (int x = 0; x < grille.getLargeur(); x++) {
                res.add(new Position(x, y));
            }
        }
        return res;
    }
}