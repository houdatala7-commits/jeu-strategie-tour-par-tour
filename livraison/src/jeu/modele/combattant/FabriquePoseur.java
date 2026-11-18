package jeu.modele.combattant;

/**
 * Profil "poseur" : spécialiste des pièges.
 * Énergie de base, mais un stock important de mines et de bombes
 * au détriment des tirs (seulement 2).
 *
 * @author MOALI & TALAMALEK
 */
public class FabriquePoseur extends FabriqueBase {

    /**
     * L'énergie reste celle de base.
     *
     * @param base énergie de base
     * @return base (inchangée)
     */
    @Override
    protected int energie(int base) {
        return base;
    }

    /** @return 5 mines initiales */
    @Override
    protected int mines() {
        return 5;
    }

    /** @return 4 bombes initiales */
    @Override
    protected int bombes() {
        return 4;
    }

    /** @return 2 tirs initiaux */
    @Override
    protected int tirs() {
        return 2;
    }
}