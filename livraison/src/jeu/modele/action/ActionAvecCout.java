package jeu.modele.action;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;

/**
 * Décorateur d'action qui ajoute un coût en énergie (Pattern Decorator).
 *
 * Enveloppe une action existante sans en modifier la classe. Le coût
 * est payé avant l'action elle-même ; si le combattant meurt du coût,
 * l'action décorée n'est pas exécutée.
 *
 * Grâce à ce décorateur, on peut rendre une action payante (ou
 * gratuite) sans dupliquer les classes Deplacement ou Bouclier.
 *
 * @author MOALI & TALAMALEK
 */
public class ActionAvecCout implements Action {

    /** L'action à décorer. */
    private final Action decoree;

    /** Le coût en énergie de l'action. */
    private final int cout;

    /**
     * Crée un décorateur de coût.
     *
     * @param decoree action à envelopper
     * @param cout    coût en énergie à faire payer au combattant
     */
    public ActionAvecCout(Action decoree, int cout) {
        this.decoree = decoree;
        this.cout = cout;
    }

    /**
     * La validité de l'action ne dépend pas du coût ici.
     * On délègue directement à l'action décorée.
     *
     * @param c combattant
     * @param p partie
     * @return la validité de l'action décorée
     */
    @Override
    public boolean estValide(Combattant c, Partie p) {
        return decoree.estValide(c, p);
    }

    /**
     * Fait payer le coût, puis exécute l'action décorée si le
     * combattant est toujours vivant.
     *
     * @param c combattant
     * @param p partie
     */
    @Override
    public void executer(Combattant c, Partie p) {
        c.perdreEnergie(cout);
        if (c.estVivant()) {
            decoree.executer(c, p);
        }
    }

    /** Délègue la description à l'action décorée. */
    @Override
    public String description() {
        return decoree.description();
    }
}