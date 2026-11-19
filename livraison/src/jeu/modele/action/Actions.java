package jeu.modele.action;

import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.regle.Parametres;

/**
 * Fabrique statique des actions du jeu (Simple Factory).
 *
 * Fournit des méthodes utilitaires pour créer des actions prêtes à
 * l'emploi, avec leur éventuel décorateur de coût en énergie déjà
 * appliqué (pour le déplacement et le bouclier).
 *
 * Masque la complexité de la construction (par exemple, le fait que
 * Deplacement doit être enveloppé dans ActionAvecCout) au reste du
 * code.
 *
 * @author MOALI & TALAMALEK
 */
public final class Actions {

    /** Constructeur privé : classe utilitaire. */
    private Actions() {
    }

    /**
     * Crée une action de déplacement, avec son coût en énergie.
     *
     * @param d      direction du déplacement
     * @param params paramètres de la partie (pour lire le coût)
     * @return l'action prête à l'emploi
     */
    public static Action deplacer(Direction d, Parametres params) {
        return new ActionAvecCout(new Deplacement(d), params.getCoutDeplacement());
    }

    /**
     * Crée une action d'activation du bouclier, avec son coût en énergie.
     *
     * @param params paramètres de la partie (pour lire le coût)
     * @return l'action prête à l'emploi
     */
    public static Action activerBouclier(Parametres params) {
        return new ActionAvecCout(new Bouclier(), params.getCoutBouclier());
    }

    /**
     * Crée une action de pose de mine (coût payé en munitions, pas
     * en énergie : pas de décorateur ici).
     *
     * @param voisine direction vers la case cible
     * @param v       visibilité de la mine
     * @return l'action prête à l'emploi
     */
    public static Action poserMine(Direction voisine, Visibilite v) {
        return new PoserMine(voisine, v);
    }

    /**
     * Crée une action de pose de bombe (coût payé en munitions).
     *
     * @param voisine direction vers la case cible
     * @param v       visibilité de la bombe
     * @return l'action prête à l'emploi
     */
    public static Action poserBombe(Direction voisine, Visibilite v) {
        return new PoserBombe(voisine, v);
    }

    /**
     * Crée une action de tir (coût payé en munitions).
     *
     * @param d direction du tir
     * @return l'action prête à l'emploi
     */
    public static Action tirer(Direction d) {
        return new Tir(d);
    }

    /**
     * Crée une action qui ne fait rien (économiser son énergie).
     *
     * @return l'action prête à l'emploi
     */
    public static Action attendre() {
        return new NeRienFaire();
    }
}