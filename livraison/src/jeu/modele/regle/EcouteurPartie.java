package jeu.modele.regle;

/**
 * Écouteur de la partie (pattern Observer).
 *
 * <p>Les vues (fenêtres, table des combattants...) implémentent cette interface
 * et s'abonnent à la  Partie avec  Partie ajouterEcouteur(EcouteurPartie).
 * La partie les prévient à chaque événement, sans jamais connaître leur type réel :
 * le modèle reste donc totalement indépendant de l'interface graphique.</p>
 *
 * <p>Interface fonctionnelle : on peut l'implémenter avec une lambda,
 * par exemple {@code partie.ajouterEcouteur(e -> System.out.println(e))}.</p>
 *
 * @author MOALI & TALAMALEK
 */
@FunctionalInterface
public interface EcouteurPartie {

    /**
     * Appelée par la {@link Partie} à chaque fois que quelque chose se produit
     * (action jouée, élimination, fin de tour, fin de partie).
     *
     * @param e l'événement qui vient de se produire
     */
    void partieModifiee(Evenement e);
}