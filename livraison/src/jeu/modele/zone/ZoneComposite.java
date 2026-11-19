package jeu.modele.zone;

import jeu.modele.plateau.Position;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Implémentation composite du Pattern Composite : une zone formée de
 * plusieurs sous-zones.
 *
 * Les sous-zones peuvent être des ZoneCase (feuilles) ou d'autres
 * ZoneComposite (sous-groupes). Le composite délègue le calcul des
 * positions et de l'appartenance à ses enfants, ce qui permet de
 * traiter un groupe de cases comme une seule entité.
 *
 * Le constructeur de zones utilise une interface fluide (ajouter
 * renvoie this) pour permettre le chaînage d'appels en une seule ligne.
 *
 * @author MOALI & TALAMALEK
 */
public class ZoneComposite implements Zone {

    /** Liste des sous-zones qui composent cette zone. */
    private final List<Zone> zones = new ArrayList<>();

    /**
     * Ajoute une sous-zone à ce composite.
     * Renvoie this pour permettre le chaînage :
     * new ZoneComposite().ajouter(a).ajouter(b).
     *
     * @param z sous-zone à ajouter
     * @return this (pour le chaînage)
     */
    public ZoneComposite ajouter(Zone z) {
        zones.add(z);
        return this;
    }

    /**
     * Renvoie toutes les positions de toutes les sous-zones, sans doublon.
     *
     * @return liste agrégée de toutes les positions
     */
    @Override
    public List<Position> positions() {
        Set<Position> resultat = new LinkedHashSet<>();     // pas de doublon, ordre conservé
        for (Zone z : zones) {
            resultat.addAll(z.positions());
        }
        return new ArrayList<>(resultat);
    }

    /**
     * Vérifie si la position est contenue dans au moins une sous-zone.
     *
     * @param p position à tester
     * @return true si au moins un enfant contient la position
     */
    @Override
    public boolean contient(Position p) {
        for (Zone z : zones) {
            if (z.contient(p)) {
                return true;
            }
        }
        return false;
    }
}