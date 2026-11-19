package jeu.modele.regle;

/**
 * Bean de configuration numérique du modèle de jeu.
 *
 * Regroupe tous les réglages chiffrés du jeu (taille de la grille, coûts
 * des actions, dégâts, portées, délais) avec des valeurs par défaut
 * saines. Il est rempli une fois au démarrage par le package jeu.config
 * (via ConfigHandler), puis lu en lecture seule par le reste du modèle.
 *
 * c'est le sac de constantes modifiables qui alimente toutes les règles du jeu 
 * (combattants, actions, éléments), et qui est rempli une fois au démarrage par 
 * le package config, puis lu en lecture seule par tout le reste.
 * 
 * @author MOALI & TALAMALEK
 */
public class Parametres {

    /** Largeur par défaut de la grille (nombre de colonnes). */
    private int largeur = 15;

    /** Hauteur par défaut de la grille (nombre de lignes). */
    private int hauteur = 15;

    /** Énergie initiale de chaque combattant au début de la partie. */
    private int energieInitiale = 100;

    /** Coût en énergie d'un déplacement d'une case. */
    private int coutDeplacement = 1;

    /** Coût en énergie de l'activation du bouclier. */
    private int coutBouclier = 3;

    /** Dégâts infligés par un tir horizontal ou vertical. */
    private int degatsTir = 10;

    /** Dégâts infligés par l'explosion d'une bombe ou d'une mine. */
    private int degatsExplosion = 25;

    /** Portée maximale d'un tir (nombre de cases traversées). */
    private int porteeTir = 4;

    /** Délai avant explosion d'une bombe, en nombre de tours. */
    private int delaiBombe = 3;

    /** Énergie rendue par la consommation d'une pastille. */
    private int energiePastille = 15;

    /** @return la largeur (nombre de colonnes) de la grille */
    public int getLargeur() {
        return largeur;
    }

    /** @return la hauteur (nombre de lignes) de la grille */
    public int getHauteur() {
        return hauteur;
    }

    /** @return l'énergie initiale de chaque combattant */
    public int getEnergieInitiale() {
        return energieInitiale;
    }

    /** @return le coût en énergie d'un déplacement */
    public int getCoutDeplacement() {
        return coutDeplacement;
    }

    /** @return le coût en énergie de l'activation du bouclier */
    public int getCoutBouclier() {
        return coutBouclier;
    }

    /** @return les dégâts infligés par un tir */
    public int getDegatsTir() {
        return degatsTir;
    }

    /** @return les dégâts infligés par une explosion */
    public int getDegatsExplosion() {
        return degatsExplosion;
    }

    /** @return la portée maximale d'un tir */
    public int getPorteeTir() {
        return porteeTir;
    }

    /** @return le délai avant explosion d'une bombe (en tours) */
    public int getDelaiBombe() {
        return delaiBombe;
    }

    /** @return l'énergie rendue par une pastille */
    public int getEnergiePastille() {
        return energiePastille;
    }

    /** @param v nouvelle largeur de la grille */
    public void setLargeur(int v) {
        largeur = v;
    }

    /** @param v nouvelle hauteur de la grille */
    public void setHauteur(int v) {
        hauteur = v;
    }

    /** @param v nouvelle énergie initiale des combattants */
    public void setEnergieInitiale(int v) {
        energieInitiale = v;
    }

    /** @param v nouveau coût de déplacement */
    public void setCoutDeplacement(int v) {
        coutDeplacement = v;
    }

    /** @param v nouveau coût du bouclier */
    public void setCoutBouclier(int v) {
        coutBouclier = v;
    }

    /** @param v nouveaux dégâts de tir */
    public void setDegatsTir(int v) {
        degatsTir = v;
    }

    /** @param v nouveaux dégâts d'explosion */
    public void setDegatsExplosion(int v) {
        degatsExplosion = v;
    }

    /** @param v nouvelle portée de tir */
    public void setPorteeTir(int v) {
        porteeTir = v;
    }

    /** @param v nouveau délai de bombe (en tours) */
    public void setDelaiBombe(int v) {
        delaiBombe = v;
    }

    /** @param v nouvelle énergie rendue par pastille */
    public void setEnergiePastille(int v) {
        energiePastille = v;
    }
}