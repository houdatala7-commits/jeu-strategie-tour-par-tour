package jeu.modele.combattant;

import jeu.modele.plateau.Position;

import java.util.EnumMap;
import java.util.Map;

/**
 * Représente un joueur (humain ou robot) dans la partie.
 *
 * Le combattant gère son énergie (points de vie), sa position sur la
 * grille, l'état de son bouclier et son stock de munitions par type
 * d'arme.
 *
 * Un combattant est considéré comme mort dès que son énergie tombe
 * à 0 ou moins.
 *
 * @author MOALI & TALAMALEK
 */
public class Combattant {

    /** Identifiant unique du combattant. */
    private final int id;
    /** Nom affiché du combattant. */
    private final String nom;
    /** Énergie actuelle (points de vie). */
    private int energie;
    /** Position actuelle sur la grille. */
    private Position position;
    /** Indique si le bouclier est activé pour le prochain tour. */
    private boolean bouclierActif;
    
    /** 
     * Munitions par type d'arme. 
     * Utilise une EnumMap pour une efficacité maximale.
     */
    private final Map<TypeArme, Integer> munitions = new EnumMap<>(TypeArme.class);

    /**
     * Crée un nouveau combattant.
     *
     * @param id identifiant unique
     * @param nom nom affiché
     * @param energie énergie initiale
     */
    public Combattant(int id, String nom, int energie) {
        this.id = id;
        this.nom = nom;
        this.energie = energie;
    }

    // ---------- Identité et position ----------

    /** @return l'identifiant du combattant */
    public int getId() {
        return id;
    }

    /** @return le nom du combattant */
    public String getNom() {
        return nom;
    }

    /** @return la position actuelle du combattant */
    public Position getPosition() {
        return position;
    }

    /** @param position la nouvelle position du combattant */
    public void setPosition(Position position) {
        this.position = position;
    }

    // ---------- Énergie ----------

    /** @return l'énergie actuelle */
    public int getEnergie() {
        return energie;
    }

    /** @return true si le combattant a encore de l'énergie */
    public boolean estVivant() {
        return energie > 0;
    }

    /** Ajoute de l'énergie (ex: consommation d'une pastille). @param valeur gain */
    public void gagnerEnergie(int valeur) {
        energie += valeur;
    }

    /**
     * Retire de l'énergie pour payer le coût d'une action.
     * Le bouclier ne protège pas contre ce coût.
     *
     * @param valeur coût de l'action
     */
    public void perdreEnergie(int valeur) {
        energie -= valeur;
    }

    /**
     * Inflige des dégâts (tir ou explosion).
     * Si le bouclier est actif, les dégâts sont bloqués.
     *
     * @param valeur quantité de dégâts
     * @return true si les dégâts ont été subis, false s'ils ont été bloqués
     */
    public boolean subirDegats(int valeur) {
        if (bouclierActif) {
            return false;
        }
        energie -= valeur;
        return true;
    }

    // ---------- Bouclier ----------

    /** Active le bouclier pour le prochain tour. */
    public void activerBouclier() {
        bouclierActif = true;
    }

    /** Désactive le bouclier (appelé en fin de tour). */
    public void desactiverBouclier() {
        bouclierActif = false;
    }

    /** @return true si le bouclier est actif */
    public boolean estProtege() {
        return bouclierActif;
    }

    // ---------- Munitions ----------

    /** 
     * Renvoie le nombre de munitions pour une arme.
     * @param arme type d'arme
     * @return nombre de munitions (0 si aucune)
     */
    public int getMunitions(TypeArme arme) {
        return munitions.getOrDefault(arme, 0);
    }

    /** @return true si le combattant possède au moins une munition de ce type */
    public boolean aMunition(TypeArme arme) {
        return getMunitions(arme) > 0;
    }

    /** Ajoute des munitions pour une arme. @param arme type d'arme @param nombre quantité à ajouter */
    public void ajouterMunitions(TypeArme arme, int nombre) {
        munitions.put(arme, getMunitions(arme) + nombre);
    }

    /** 
     * Consomme une munition.
     * @param arme type d'arme
     * @return true si consommée, false s'il n'y en avait plus
     */
    public boolean consommerMunition(TypeArme arme) {
        if (!aMunition(arme)) {
            return false;
        }
        munitions.put(arme, getMunitions(arme) - 1);
        return true;
    }

    @Override
    public String toString() {
        return nom + " (" + energie + ")";
    }
}