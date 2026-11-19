package jeu.config;

import jeu.modele.regle.Parametres;

import java.util.ArrayList;
import java.util.List;

/**
 * Résultat immuable du chargement d'un fichier de configuration.
 *
 * Ce DTO(Data Transfer Object) regroupe toutes les données nécessaires à la construction
 * d'une partie : paramètres de jeu, type de remplissage de la grille,
 * quantité de murs et de pastilles, graine aléatoire éventuelle et
 * liste des joueurs à créer.
 *
 * La liste des joueurs est défensivement copiée à la construction et à
 * chaque appel de getJoueurs() : un client ne peut pas corrompre l'état
 * interne de la configuration.
 * 
 * @author MOALI & TALAMALEK
 */
public class Configuration {

    /** Paramètres numériques (taille grille, coûts, dégâts, portées...). */
    private final Parametres parametres;

    /** Type de stratégie de remplissage ("aleatoire", "coins", "base"...). */
    private final String typeRemplissage;

    /** Nombre de murs à placer sur la grille. */
    private final int nbMurs;

    /** Nombre de pastilles d'énergie à placer sur la grille. */
    private final int nbPastilles;

    /** Graine du générateur aléatoire, ou null si non reproductible. */
    private final Long graine;                             

    /** Descriptions des joueurs à instancier (au moins 2). */
    private final List<DescriptionJoueur> joueurs;


    /**
     * @param parametres      paramètres numériques du jeu
     * @param typeRemplissage stratégie de remplissage de la grille
     * @param nbMurs          nombre de murs
     * @param nbPastilles     nombre de pastilles
     * @param graine          graine aléatoire (null = hasard)
     * @param joueurs         descriptions des joueurs (au moins 2)
     */
    public Configuration(Parametres parametres, String typeRemplissage, int nbMurs, int nbPastilles, Long graine, List<DescriptionJoueur> joueurs) {
        this.parametres = parametres;
        this.typeRemplissage = typeRemplissage;
        this.nbMurs = nbMurs;
        this.nbPastilles = nbPastilles;
        this.graine = graine;
        this.joueurs = new ArrayList<>(joueurs);
    }

    /** @return les paramètres numériques du jeu */
    public Parametres getParametres() { return parametres; }

    /** @return le type de stratégie de remplissage de la grille */
    public String getTypeRemplissage() { return typeRemplissage; }

    /** @return le nombre de murs à placer */
    public int getNbMurs() { return nbMurs; }

    /** @return le nombre de pastilles à placer */
    public int getNbPastilles() { return nbPastilles; }

    /** @return la graine aléatoire, ou null pour un hasard non reproductible */
    public Long getGraine() { return graine; }

    /** @return une copie défensive de la liste des joueurs */
    public List<DescriptionJoueur> getJoueurs() { return new ArrayList<>(joueurs); }
}