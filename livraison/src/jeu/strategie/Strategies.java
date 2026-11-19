package jeu.strategie;

import jeu.modele.regle.StrategieJoueur;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

/**
 * Associe un nom de stratégie (config.xml) à sa création : une nouvelle instance à chaque appel.
 *
 * @author MOALI & TALAMALEK
 */
public final class Strategies {

    private static final Map<String, Supplier<StrategieJoueur>> USINES = new HashMap<>();

    static {
        USINES.put("aleatoire", StrategieAleatoire::new);
        USINES.put("chasseur", StrategieChasseur::new);
        USINES.put("humain", StrategieManuelle::new);
    }

    /**
     * Constructeur privé : classe utilitaire non instanciable.
     */
    private Strategies() {
    }

    /**
     * Crée une nouvelle stratégie correspondant au nom donné.
     *
     * @param nom le nom de la stratégie ("aleatoire", "chasseur" ou "humain")
     * @return une nouvelle instance de la stratégie correspondante
     * @throws IllegalArgumentException si le nom est inconnu
     */
    public static StrategieJoueur creer(String nom) {
        Supplier<StrategieJoueur> usine = USINES.get(nom.toLowerCase());
        if (usine == null) {
            throw new IllegalArgumentException("Stratégie inconnue : " + nom + " (stratégies : " + noms() + ")");
        }
        return usine.get();
    }

    /**
     * Renvoie les noms de toutes les stratégies disponibles.
     *
     * @return l'ensemble des noms de stratégies
     */
    public static Set<String> noms() {
        return USINES.keySet();
    }
}