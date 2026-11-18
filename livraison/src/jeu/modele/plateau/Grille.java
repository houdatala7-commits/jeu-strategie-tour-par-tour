package jeu.modele.plateau;

import jeu.modele.element.ElementPlateau;

import java.util.ArrayList;
import java.util.List;

/**
 * Le plateau de jeu : un tableau 2D de cases.
 *
 * Grille est la SEULE porte d'entrée vers les cases du plateau. Le
 * tableau interne (cases[y][x]) est strictement privé ; le reste du
 * code ne manipule jamais les cases qu'à travers les méthodes
 * publiques de cette classe (getCase, estDansGrille, voisines...).
 *
 *
 * @author MOALI & TALAMALEK
 */
public class Grille {

    /** Nombre de colonnes de la grille. */
    private final int largeur;

    /** Nombre de lignes de la grille. */
    private final int hauteur;

    /** Tableau 2D des cases : cases[y][x]. */
    private final Case[][] cases;

    /**
     * Crée une grille de dimensions données, remplie de cases LIBRE.
     *
     * @param largeur nombre de colonnes (strictement positif)
     * @param hauteur nombre de lignes (strictement positif)
     * @throws IllegalArgumentException si une dimension est nulle ou négative
     */
    public Grille(int largeur, int hauteur) {
        if (largeur <= 0 || hauteur <= 0) {
            throw new IllegalArgumentException("Dimensions invalides : " + largeur + "x" + hauteur);
        }
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.cases = new Case[hauteur][largeur];
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                cases[y][x] = new Case();
            }
        }
    }

    /** @return la largeur (nombre de colonnes) */
    public int getLargeur() {
        return largeur;
    }

    /** @return la hauteur (nombre de lignes) */
    public int getHauteur() {
        return hauteur;
    }

    /**
     * Indique si la position donnée est à l'intérieur des bornes de la grille.
     *
     * @param p position à tester
     * @return true si p.getX() et p.getY() sont dans les bornes
     */
    public boolean estDansGrille(Position p) {
        return p.getX() >= 0 && p.getX() < largeur && p.getY() >= 0 && p.getY() < hauteur;
    }

    /**
     * Renvoie la case à la position donnée.
     *
     * @param p position de la case
     * @return la case correspondante
     * @throws IllegalArgumentException si la position est hors de la grille
     */
    public Case getCase(Position p) {
        if (!estDansGrille(p)) {
            throw new IllegalArgumentException("Position hors grille : " + p);
        }
        return cases[p.getY()][p.getX()];
    }

    /**
     * Indique si une position est dans la grille ET n'est pas un mur.
     * Autrement dit, si un combattant peut ÉVENTUELLEMENT y aller
     * (la présence effective d'un autre combattant se vérifie via
     * Case.estLibre()).
     *
     * @param p position à tester
     * @return true si la case est dans la grille et non mur
     */
    public boolean estFranchissable(Position p) {
        return estDansGrille(p) && !getCase(p).estMur();
    }

    /**
     * Renvoie les positions voisines de p qui sont dans la grille
     * (jusqu'à 8, murs compris).
     *
     * Sur un bord, le nombre de voisines est réduit (3 dans un coin,
     * 5 sur un bord, 8 à l'intérieur).
     *
     * @param p position centrale
     * @return liste des positions voisines situées dans la grille
     */
    public List<Position> voisines(Position p) {
        List<Position> res = new ArrayList<>();
        for (Direction d : Direction.values()) {
            Position v = p.decale(d);
            if (estDansGrille(v)) {
                res.add(v);
            }
        }
        return res;
    }

    /**
     * Ajoute un élément sur la case désignée par sa propre position.
     * L'élément connaît sa position : il n'est pas nécessaire de la
     * fournir séparément.
     *
     * @param e élément à ajouter
     */
    public void ajouterElement(ElementPlateau e) {
        getCase(e.getPosition()).ajouterElement(e);
    }

    /**
     * Retire un élément de la case désignée par sa position.
     *
     * @param e élément à retirer
     * @return true si l'élément était présent et a été retiré
     */
    public boolean retirerElement(ElementPlateau e) {
        return getCase(e.getPosition()).retirerElement(e);
    }

    /**
     * Renvoie les éléments présents sur une position donnée, en
     * lecture seule (via Case.getElements()).
     *
     * @param p position à consulter
     * @return liste non modifiable des éléments sur la case
     */
    public List<ElementPlateau> getElementsEn(Position p) {
        return getCase(p).getElements();
    }

    /**
     * Renvoie la liste de TOUS les éléments du plateau dans une
     * nouvelle liste (copie défensive).
     *
     * @return nouvelle liste contenant tous les éléments du plateau
     */
    public List<ElementPlateau> tousLesElements() {
        List<ElementPlateau> res = new ArrayList<>();
        for (Case[] ligne : cases) {
            for (Case c : ligne) {
                res.addAll(c.getElements());
            }
        }
        return res;
    }
}