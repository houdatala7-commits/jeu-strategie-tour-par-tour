package jeu.modele.combattant;

/**
 * Profil "equilibre" : profil standard, polyvalent.
 * Toutes les caractéristiques sont à leur valeur de base, avec un
 * arsenal modéré mais équilibré (quelques mines, bombes et tirs).
 *
 * @author MOALI & TALAMALEK
 */
public class FabriqueEquilibre extends FabriqueBase {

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

    /** @return 3 mines initiales */
    @Override
    protected int mines() {
        return 3;
    }

    /** @return 3 bombes initiales */
    @Override
    protected int bombes() {
        return 3;
    }

    /** @return 5 tirs initiaux */
    @Override
    protected int tirs() {
        return 5;
    }
}