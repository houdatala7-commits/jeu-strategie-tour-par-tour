package jeu.modele.combattant;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Registre associant un nom de profil (écrit dans config.xml) à sa
 * fabrique de combattant correspondante.
 *
 * Implémente une Factory of Factories : le reste du code peut récupérer
 * une fabrique par son nom sans connaître la classe exacte.
 *
 * Le dictionnaire est rempli une seule fois via le bloc d'initialisation
 * statique, ce qui rend l'ajout de nouveaux profils simple (une seule
 * ligne à ajouter).
 *
 * @author MOALI & TALAMALEK
 */
public final class Profils {

    /** Dictionnaire des fabriques indexées par nom de profil. */
    private static final Map<String, FabriqueCombattant> FABRIQUES = new HashMap<>();

    static {
        FABRIQUES.put("equilibre", new FabriqueEquilibre());
        FABRIQUES.put("tank", new FabriqueTank());
        FABRIQUES.put("sniper", new FabriqueSniper());
        FABRIQUES.put("poseur", new FabriquePoseur());
        FABRIQUES.put("champion", new Fabriquechamp());
    }

    /** Constructeur privé : classe utilitaire non instanciable. */
    private Profils() {
    }

    /**
     * Renvoie la fabrique correspondant au nom de profil.
     *
     * @param nom nom du profil (insensible à la casse)
     * @return la fabrique de combattant
     * @throws IllegalArgumentException si le profil est inconnu
     */
    public static FabriqueCombattant obtenir(String nom) {
        FabriqueCombattant f = FABRIQUES.get(nom.toLowerCase());
        if (f == null) {
            throw new IllegalArgumentException("Profil inconnu : " + nom + " (profils : " + noms() + ")");
        }
        return f;
    }

    /** @return l'ensemble des noms de profils disponibles */
    public static Set<String> noms() {
        return FABRIQUES.keySet();
    }
}