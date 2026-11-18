package jeu.modele.combattant;

/**
 * Squelette commun de toutes les fabriques de combattants.
 *
 * Implémente le Pattern Template Method pour la création : la méthode
 * creer() est final et définit la séquence fixe de fabrication
 * (création du combattant, ajout des munitions). Les valeurs exactes
 * (énergie, munitions) sont déléguées aux sous-classes via des
 * méthodes abstraites.
 *
 * @author MOALI & TALAMALEK
 */
public abstract class FabriqueBase implements FabriqueCombattant {

    /**
     * Assemble un combattant en appliquant le squelette de création.
     * Méthode finale pour empêcher les sous-classes de casser l'ordre
     * des étapes.
     */
    @Override
    public final Combattant creer(int id, String nom, int energieDeBase) {
        Combattant c = new Combattant(id, nom, energie(energieDeBase));
        c.ajouterMunitions(TypeArme.MINE, mines());
        c.ajouterMunitions(TypeArme.BOMBE, bombes());
        c.ajouterMunitions(TypeArme.TIR, tirs());
        return c;
    }

    /** @param energieDeBase énergie de base @return l'énergie ajustée pour ce profil */
    protected abstract int energie(int energieDeBase);

    /** @return le nombre de mines initiales */
    protected abstract int mines();

    /** @return le nombre de bombes initiales */
    protected abstract int bombes();

    /** @return le nombre de tirs initiaux */
    protected abstract int tirs();
}