package jeu;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;
import jeu.strategie.StrategieManuelle;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Le jeu une fois assemblé.
 *
 * Il contient la partie et, pour chaque joueur humain, la StrategieManuelle
 * dans laquelle sa fenêtre dépose les actions choisies.
 *
 * @author MOALI & TALAMALEK
 */
public class Jeu {

    private final Partie partie;
    private final Map<Combattant, StrategieManuelle> humains;

    /**
     * Crée le jeu.
     *
     * @param partie la partie prête à jouer
     * @param humains les combattants humains avec leur stratégie manuelle
     */
    public Jeu(Partie partie, Map<Combattant, StrategieManuelle> humains) {
        this.partie = partie;
        this.humains = new LinkedHashMap<>(humains);
    }

    /**
     * Donne la partie.
     *
     * @return la partie
     */
    public Partie getPartie() {
        return partie;
    }

    /**
     * Donne les joueurs humains.
     *
     * @return une copie de la table combattant humain vers sa stratégie manuelle (vide s'il n'y en a pas)
     */
    public Map<Combattant, StrategieManuelle> getHumains() {
        return new LinkedHashMap<>(humains);
    }
}