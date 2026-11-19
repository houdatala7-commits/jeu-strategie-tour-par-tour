package jeu.strategie;

import jeu.modele.action.Action;
import jeu.modele.combattant.Combattant;
import jeu.modele.regle.GenerateurAleatoire;
import jeu.modele.vision.VuePlateau;

/**
 * Choisit une action valide au hasard. Sert de référence pour comparer les autres robots.
 *
 * @author MOALI & TALAMALEK
 */
public class StrategieAleatoire extends StrategieRobot {

    /**
     * Choisit une action valide au hasard.
     *
     * @param vue la vue du plateau (ce que le robot voit)
     * @param moi le combattant contrôlé par la stratégie
     * @return une action valide choisie au hasard
     */
    @Override
    public Action choisir(VuePlateau vue, Combattant moi) {
        return GenerateurAleatoire.getInstance().choisir(actionsPossibles(vue, moi));
    }
}