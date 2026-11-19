package jeu;

import jeu.config.Configuration;
import jeu.config.DescriptionJoueur;
import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.Profils;
import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.regle.GenerateurAleatoire;
import jeu.modele.regle.Parametres;
import jeu.modele.regle.Partie;
import jeu.modele.regle.StrategieJoueur;
import jeu.modele.regle.StrategieRemplissage;
import jeu.strategie.Remplissages;
import jeu.strategie.StrategieManuelle;
import jeu.strategie.Strategies;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Assemble le jeu à partir de la configuration.
 *
 * Transforme une Configuration (des noms et des nombres) en Partie prête à jouer :
 * il crée la grille, la remplit, puis crée les combattants avec leur profil et leur stratégie.
 * C'est la seule classe qui connaît tous les packages.
 *
 * @author MOALI & TALAMALEK
 */
public final class Assembleur {

    /**
     * Constructeur privé : classe utilitaire, on utilise seulement construire().
     */
    private Assembleur() {
    }

    /**
     * Construit le jeu décrit par la configuration.
     * Si la configuration donne une graine, le hasard devient reproductible.
     *
     * @param config le contenu du fichier de configuration
     * @return le jeu prêt à être lancé, avec la liste de ses joueurs humains
     * @throws IllegalArgumentException si un profil, une stratégie ou un remplissage est inconnu
     */
    public static Jeu construire(Configuration config) {
        if (config.getGraine() != null) {
            GenerateurAleatoire.getInstance().setGraine(config.getGraine());
        }

        Parametres params = config.getParametres();
        Partie partie = new Partie(new Grille(params.getLargeur(), params.getHauteur()), params);

        StrategieRemplissage remplissage = Remplissages.creer(
                config.getTypeRemplissage(), config.getNbMurs(), config.getNbPastilles());
        List<DescriptionJoueur> joueurs = config.getJoueurs();
        List<Position> departs = remplissage.remplir(partie.getGrille(), params, joueurs.size());

        Map<Combattant, StrategieManuelle> humains = new LinkedHashMap<>();
        for (int i = 0; i < joueurs.size(); i++) {
            DescriptionJoueur d = joueurs.get(i);
            Combattant c = Profils.obtenir(d.getProfil()).creer(i + 1, d.getNom(), params.getEnergieInitiale());
            StrategieJoueur strategie = Strategies.creer(d.getStrategie());
            partie.ajouterCombattant(c, departs.get(i), strategie);
            if (strategie instanceof StrategieManuelle) {
                humains.put(c, (StrategieManuelle) strategie);
            }
        }
        return new Jeu(partie, humains);
    }
}