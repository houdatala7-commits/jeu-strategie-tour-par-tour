package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;

/**
 * Action qui ne fait rien : passer son tour pour économiser son énergie.
 *
 * Toujours valide, aucun effet. Sert d'action par défaut quand le
 * combattant n'a rien de mieux à faire (cas des robots bloqués, ou
 * choix délibéré de l'humain pour économiser son énergie).
 *
 * C'est l'implémentation la plus simple du Pattern Command.
 *
 * @author MOALI & TALAMALEK
 */
public class NeRienFaire implements Action {

    /**
     * Toujours valide : on peut toujours choisir de ne rien faire.
     *
     * @param c combattant
     * @param p partie
     * @return true (toujours)
     */
    @Override
    public boolean estValide(Combattant c, Partie p) {
        return true;
    }

    /**
     * Aucun effet : le combattant ne fait rien.
     *
     * @param c combattant
     * @param p partie
     */
    @Override
    public void executer(Combattant c, Partie p) {
    }
}