package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;

/**
 * Contrat d'une action réalisable par un combattant pendant son tour.
 *
 * Chaque action du jeu (déplacement,tir, pose de bombe, etc.)
 * est encapsulée sous forme d'objet. La Partie manipule des Action 
 * sans connaître leur type exact, ce qui évite les gros switch et 
 * facilite l'ajout de nouvelles actions.
 *
 * @author MOALI & TALAMALEK
 */
public interface Action {

    /**
     * Vérifie si l'action est réalisable dans l'état actuel du jeu
     * (munitions suffisantes, case libre, dans la grille...).
     *
     * @param c combattant qui souhaite réaliser l'action
     * @param p partie en cours
     * @return true si l'action est possible
     */
    boolean estValide(Combattant c, Partie p);

    /**
     * Applique les effets de l'action.
     * À n'appeler que si estValide a renvoyé true.
     *
     * @param c combattant qui réalise l'action
     * @param p partie en cours
     */
    void executer(Combattant c, Partie p);

    /**
     * Renvoie un nom lisible de l'action, utilisé pour le journal.
     * Par défaut, le nom simple de la classe.
     *
     * @return description textuelle de l'action
     */
    default String description() {
        return getClass().getSimpleName();
    }
}