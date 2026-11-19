package jeu.vue;

import jeu.modele.combattant.Combattant;
import jeu.modele.regle.EcouteurPartie;
import jeu.modele.regle.Evenement;
import jeu.modele.regle.Partie;
import jeu.modele.vision.VuePlateau;

import javax.swing.JFrame;

/**
 * Fenêtre de jeu de base (pattern Observer).
 *
 * Elle contient un PanneauGrille et se met à jour à chaque événement de la Partie.
 * Les sous-classes (FenetreGenerale, FenetreJoueur) ajoutent leur propre contenu
 * puis appellent afficher() en fin de constructeur.
 *
 * @author MOALI & TALAMALEK
 */
public abstract class FenetreBase extends JFrame implements EcouteurPartie {

    protected final Partie partie;
    protected final VuePlateau vue;
    protected final PanneauGrille panneau;

    /**
     * Prépare la fenêtre sans l'afficher.
     *
     * @param partie la partie observée
     * @param titre le titre de la fenêtre
     * @param vue ce que la fenêtre peut voir du plateau (vue complète ou proxy d'un joueur)
     * @param moi le combattant de cette fenêtre, ou null pour la vue générale
     */
    protected FenetreBase(Partie partie, String titre, VuePlateau vue, Combattant moi) {
        super(titre);
        this.partie = partie;
        this.vue = vue;
        this.panneau = new PanneauGrille(vue, moi);
        setLocationByPlatform(true);
    }

    /**
     * Abonne la fenêtre à la partie puis l'affiche.
     * À appeler en fin de constructeur des sous-classes.
     */
    protected void afficher() {
        partie.ajouterEcouteur(this);
        pack();
        setResizable(false);
        setVisible(true);
    }

    /**
     * Redessine le plateau à chaque événement de la partie,
     * puis laisse la sous-classe mettre à jour ses propres composants.
     *
     * @param e l'événement qui vient de se produire
     */
    @Override
    public void partieModifiee(Evenement e) {
        panneau.repaint();
        apresMiseAJour(e);
    }

    /**
     * Point d'extension : les sous-classes mettent à jour leurs propres composants
     * (journal, informations du joueur...). Ne fait rien par défaut.
     *
     * @param e l'événement qui vient de se produire
     */
    protected void apresMiseAJour(Evenement e) {
    }

    /**
     * Ferme la fenêtre et la désabonne de la partie.
     */
    @Override
    public void dispose() {
        partie.retirerEcouteur(this);
        super.dispose();
    }
}