package jeu.modele.combattant;

/**
 * Profil "sniper" : spécialiste du tir à distance.
 * Énergie réduite (70 % de la base) mais un stock important de tirs
 * (10), au détriment des mines et bombes (1 chacune).
 *
 * @author MOALI & TALAMALEK
 */
public class FabriqueSniper extends FabriqueBase {

    /**
     * L'énergie est réduite à 70 % de la base.
     *
     * @param base énergie de base
     * @return base * 7 / 10
     */
    @Override
    protected int energie(int base) {
        return base * 7 / 10;
    }

    /** @return 1 mine initiale */
    @Override
    protected int mines() {
        return 1;
    }

    /** @return 1 bombe initiale */
    @Override
    protected int bombes() {
        return 1;
    }

    /** @return 10 tirs initiaux */
    @Override
    protected int tirs() {
        return 10;
    }
}