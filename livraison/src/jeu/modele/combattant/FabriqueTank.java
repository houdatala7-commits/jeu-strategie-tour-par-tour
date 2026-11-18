package jeu.modele.combattant;

/**
 * Profil "tank" : conçu pour encaisser.
 * Énergie augmentée (150 % de la base) mais arsenal très réduit :
 * 1 mine, 1 bombe et 3 tirs.
 *
 * @author MOALI & TALAMALEK
 */
public class FabriqueTank extends FabriqueBase {

    /**
     * L'énergie est augmentée à 150 % de la base.
     *
     * @param base énergie de base
     * @return base * 3 / 2
     */
    @Override
    protected int energie(int base) {
        return base * 3 / 2;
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

    /** @return 3 tirs initiaux */
    @Override
    protected int tirs() {
        return 3;
    }
}