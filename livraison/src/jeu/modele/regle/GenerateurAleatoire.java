package jeu.modele.regle;

import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Générateur de hasard unique pour tout le jeu (pattern Singleton).
 *
 * Avec setGraine, une partie est reproductible : les tirages sont
 * toujours les mêmes pour une même graine.
 *
 * @author MOALI & TALAMALEK
 */
public final class GenerateurAleatoire {

    private static final GenerateurAleatoire INSTANCE = new GenerateurAleatoire();

    private Random random = new Random();

    /**
     * Constructeur privé : on passe par getInstance().
     */
    private GenerateurAleatoire() {
    }

    /**
     * Donne l'unique instance du générateur.
     *
     * @return le générateur
     */
    public static GenerateurAleatoire getInstance() {
        return INSTANCE;
    }

    /**
     * Fixe la graine : les tirages suivants sont alors toujours les mêmes.
     *
     * @param graine la graine du générateur
     */
    public void setGraine(long graine) {
        random = new Random(graine);
    }

    /**
     * Tire un entier au hasard.
     *
     * @param borne la borne supérieure (exclue)
     * @return un entier de 0 (inclus) à borne (exclue)
     */
    public int entier(int borne) {
        return random.nextInt(borne);
    }

    /**
     * Choisit un élément au hasard dans une liste.
     *
     * @param <T> le type des éléments de la liste
     * @param liste la liste dans laquelle choisir
     * @return un élément de la liste
     * @throws IllegalArgumentException si la liste est vide
     */
    public <T> T choisir(List<T> liste) {
        if (liste.isEmpty()) {
            throw new IllegalArgumentException("Liste vide");
        }
        return liste.get(random.nextInt(liste.size()));
    }

    /**
     * Mélange une liste au hasard.
     *
     * @param liste la liste à mélanger (modifiée sur place)
     */
    public void melanger(List<?> liste) {
        Collections.shuffle(liste, random);
    }
}