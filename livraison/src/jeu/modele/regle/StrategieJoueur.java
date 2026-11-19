package jeu.modele.regle;

import jeu.modele.action.Action;
import jeu.modele.combattant.Combattant;
import jeu.modele.vision.VuePlateau;

/**
 * Stratégie d'un joueur (pattern Strategy).
 *
 * Elle définit comment un combattant choisit son action. Un robot calcule son choix ;
 * un humain (StrategieManuelle) renvoie ce que la souris ou le clavier a préparé.
 * La partie traite tous les joueurs de la même façon, sans savoir qui est humain.
 *
 * @author MOALI & TALAMALEK
 */
@FunctionalInterface
public interface StrategieJoueur {

    /**
     * Choisit l'action à jouer pendant le tour du combattant.
     *
     * @param vue ce que le combattant a le droit de voir du plateau
     * @param moi le combattant qui doit jouer
     * @return l'action choisie, ou null si le joueur n'a pas encore décidé (la partie attend)
     */
    Action choisir(VuePlateau vue, Combattant moi);
}