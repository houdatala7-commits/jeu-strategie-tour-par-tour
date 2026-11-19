package jeu.strategie;

import jeu.modele.regle.StrategieRemplissage;

/**
 * Crée la stratégie de remplissage de grille correspondant à un nom (config.xml).
 *
 * @author MOALI & TALAMALEK
 */
public final class Remplissages {

    /**
     * Constructeur privé : classe utilitaire non instanciable.
     */
    private Remplissages() {
    }

    /**
     * Crée la stratégie de remplissage correspondant au type donné.
     *
     * @param type le nom du remplissage ("aleatoire" ou "coins")
     * @param murs le nombre de murs à poser
     * @param pastilles le nombre de pastilles à poser
     * @return la stratégie de remplissage correspondante
     * @throws IllegalArgumentException si le type est inconnu
     */
    public static StrategieRemplissage creer(String type, int murs, int pastilles) {
        switch (type.toLowerCase()) {
            case "aleatoire":
                return new RemplissageAleatoire(murs, pastilles);
            case "coins":
                return new RemplissageCoins(murs, pastilles);
            default:
                throw new IllegalArgumentException("Remplissage inconnu : " + type + " (aleatoire, coins)");
        }
    }
}