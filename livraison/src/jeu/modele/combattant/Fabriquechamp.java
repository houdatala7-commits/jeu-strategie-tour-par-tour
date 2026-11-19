package jeu.modele.combattant;

/**
 * Profil "champion" : profil renforcé, conçu pour être robuste et
 * polyvalent. Énergie augmentée (150), stock généreux de mines (5),
 * de bombes (5) et de tirs (8).
 *
 * @author MOALI & TALAMALEK
 */
public class Fabriquechamp extends FabriqueBase {

    /**
     * L'énergie est fixée à 150, indépendamment de la base.
     *
     * @param energieDeBase énergie de base (ignorée)
     * @return 150
     */
    @Override
    protected int energie(int energieDeBase) {
        return 150;
    }

    /** @return 5 mines initiales */
    @Override
    protected int mines() {
        return 5;
    }

    /** @return 5 bombes initiales */
    @Override
    protected int bombes() {
        return 5;
    }

    /** @return 8 tirs initiaux */
    @Override
    protected int tirs() {
        return 8;
    }
}
