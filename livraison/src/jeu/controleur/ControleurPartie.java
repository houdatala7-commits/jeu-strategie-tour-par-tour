package jeu.controleur;

import jeu.modele.regle.Partie;

import javax.swing.Timer;

/**
 * Fait avancer la partie tour par tour.
 * On peut jouer à la main (bouton Suivant) ou en automatique (un minuteur joue un tour
 * à intervalle régulier). Quand la partie est finie, le minuteur s'arrête tout seul.
 *
 * @author MOALI & TALAMALEK
 */
public class ControleurPartie {

    /** La partie à faire avancer. */
    private final Partie partie;

    /** Le minuteur qui joue un tour régulièrement en mode automatique. */
    private final Timer minuteur;

    /**
     * Crée le contrôleur. Le minuteur est prêt mais pas encore lancé.
     *
     * @param partie  la partie à faire avancer
     * @param delaiMs temps d'attente entre deux tours en mode automatique (en millisecondes)
     */
    public ControleurPartie(Partie partie, int delaiMs) {
        this.partie = partie;
        this.minuteur = new Timer(delaiMs, e -> suivant());
    }

    /**
     * Joue un tour : c'est le combattant courant qui agit.
     * Si c'est un humain qui n'a pas encore choisi son action, il ne se passe rien.
     * Si la partie est finie après ce tour, on arrête le mode automatique.
     */
    public void suivant() {
        partie.avancer();
        if (partie.estTerminee()) {
            arreter();
        }
    }

    /** Lance le mode automatique (sauf si la partie est déjà finie). */
    public void demarrerAuto() {
        if (!partie.estTerminee()) {
            minuteur.start();
        }
    }

    /** Arrête le mode automatique. */
    public void arreter() {
        minuteur.stop();
    }

    /**
     * Dit si le mode automatique est en marche.
     *
     * @return true si le minuteur tourne, false sinon
     */
    public boolean estAuto() {
        return minuteur.isRunning();
    }

    /**
     * Change le temps d'attente entre deux tours en mode automatique.
     *
     * @param delaiMs nouveau délai en millisecondes
     */
    public void setDelai(int delaiMs) {
        minuteur.setDelay(delaiMs);
    }
}