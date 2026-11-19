package jeu;

import jeu.config.ChargeurConfig;
import jeu.config.ConfigException;
import jeu.controleur.ControleurHumain;
import jeu.controleur.ControleurPartie;
import jeu.modele.combattant.Combattant;
import jeu.modele.regle.Partie;
import jeu.strategie.StrategieManuelle;
import jeu.vue.FenetreGenerale;
import jeu.vue.FenetreJoueur;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Point d'entrée du jeu, avec l'interface graphique.
 *
 * Il lit le fichier de configuration, assemble la partie, puis ouvre
 * une fenêtre générale et une fenêtre par joueur. Il ne contient aucune logique de jeu.
 *
 * @author MOALI & TALAMALEK
 */
public class Main {

    /**
     * Lance le jeu.
     *
     * @param args le chemin du fichier de configuration (config.xml par défaut)
     */
    public static void main(String[] args) {
        String chemin = args.length > 0 ? args[0] : "config.xml";
        SwingUtilities.invokeLater(() -> lancer(chemin));
    }

    /**
     * Charge la configuration, assemble la partie et ouvre les fenêtres.
     * En cas de configuration invalide, affiche un message d'erreur et quitte.
     *
     * @param chemin le chemin du fichier de configuration
     */
    private static void lancer(String chemin) {
        try {
            Jeu jeu = Assembleur.construire(new ChargeurConfig().charger(chemin));
            Partie partie = jeu.getPartie();
            ControleurPartie controleur = new ControleurPartie(partie, 500);

            new FenetreGenerale(partie, controleur);
            for (Combattant c : partie.getCombattants()) {
                StrategieManuelle manuelle = jeu.getHumains().get(c);
                ControleurHumain humain = (manuelle == null)
                        ? null
                        : new ControleurHumain(partie, c, manuelle, controleur);
                new FenetreJoueur(partie, c, humain);
            }
        } catch (ConfigException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Configuration invalide",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}