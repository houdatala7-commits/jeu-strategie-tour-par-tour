package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;

/**
 * Action d'activation du bouclier.
 *
 * Le bouclier protège des tirs et des explosions subis jusqu'au
 * prochain tour du combattant. L'action n'est valide que si le
 * bouclier n'est pas déjà actif (pas d'empilement inutile).
 *
 * La désactivation est gérée par le moteur du jeu en fin de tour
 * du combattant (voir Partie).
 *
 * @author MOALI & TALAMALEK
 */
public class Bouclier implements Action {

    /**
     * Le bouclier ne peut être activé que s'il n'est pas déjà actif.
     *
     * @param c combattant qui active le bouclier
     * @param p partie en cours
     * @return true si le bouclier peut être activé
     */
    @Override
    public boolean estValide(Combattant c, Partie p) {
        return !c.estProtege();
    }

    /**
     * Active le bouclier du combattant.
     *
     * @param c combattant qui active le bouclier
     * @param p partie en cours
     */
    @Override
    public void executer(Combattant c, Partie p) {
        c.activerBouclier();
    }
}