package jeu.config;

/**
 * Description brute d'un joueur telle qu'elle apparaît dans le fichier XML.
 *
 * Ce DTO(Data Transfer Object) ne contient que des chaînes de caractères : les noms de profil et
 * de stratégie ne sont pas encore résolus en objets métier. C'est {@code Assembleur}
 * qui consultera les fabriques et les stratégies pour transformer cette description
 * en véritable Combattant et Controleur.
 * 
 * @author MOALI & TALAMALEK
 */
public class DescriptionJoueur {

    /** Nom affiché du joueur (ex. "Alice", "Robot1"). */
    private final String nom;

    /** Identifiant du profil à instancier (ex. "champion", "equilibre", "tank"). */
    private final String profil;

    /** Identifiant du contrôleur à associer (ex. "humain", "aleatoire", "chasseur"). */
    private final String strategie;

    /**
     * @param nom       nom affiché du joueur
     * @param profil    identifiant du profil (utilisé par la fabrique)
     * @param strategie identifiant du type de contrôleur
     */
    public DescriptionJoueur(String nom, String profil, String strategie) {
        this.nom = nom;
        this.profil = profil;
        this.strategie = strategie;
    }

    /** @return le nom affiché du joueur */
    public String getNom() { return nom; }

    /** @return l'identifiant du profil (fabrique à utiliser) */
    public String getProfil() { return profil; }

    /** @return l'identifiant du type de contrôleur (humain ou robot) */
    public String getStrategie() { return strategie; }
}