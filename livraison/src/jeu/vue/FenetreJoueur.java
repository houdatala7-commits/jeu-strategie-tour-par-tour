package jeu.vue;

import jeu.controleur.ControleurHumain;
import jeu.modele.action.Action;
import jeu.modele.action.Actions;
import jeu.modele.action.Tir;
import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.element.Visibilite;
import jeu.modele.plateau.Direction;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.regle.Evenement;
import jeu.modele.regle.Partie;
import jeu.modele.vision.PlateauComplet;
import jeu.modele.vision.ProxyJoueur;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Fenêtre d'un joueur : le plateau filtré par son ProxyJoueur (il ne voit que ses propres
 * mines et bombes).
 *
 * Si le joueur est humain : les flèches déplacent, W et X posent une bombe ou une mine,
 * B active le bouclier, Espace passe le tour, et on tire en glissant la souris puis
 * en la relâchant. Si c'est un robot (pas de contrôleur), la fenêtre est en lecture seule.
 *
 * @author MOALI & TALAMALEK
 */
public class FenetreJoueur extends FenetreBase {

    private static final String AIDE = "<html>Flèches : se déplacer &nbsp;|&nbsp; W : bombe &nbsp;|&nbsp; "
            + "X : mine &nbsp;|&nbsp; V : privée/publique &nbsp;|&nbsp; B : bouclier &nbsp;|&nbsp; "
            + "Espace : passer<br>Glisser puis relâcher sur le plateau : tirer &nbsp;|&nbsp; "
            + "Échap ou clic droit : annuler</html>";

    /** Ce que le prochain clic de souris va faire. */
    private enum Mode { NORMAL, POSE_BOMBE, POSE_MINE }

    private final Combattant moi;
    private final ControleurHumain controleur;             // null : robot, fenêtre en lecture seule
    private final JLabel infos = new JLabel();
    private final JLabel statut = new JLabel(" ");

    private Mode mode = Mode.NORMAL;
    private Visibilite visibilite = Visibilite.PRIVEE;
    private boolean viseeEnCours = false;
    private Direction directionVisee = null;

    /**
     * Construit et affiche la fenêtre d'un joueur.
     *
     * @param partie la partie observée
     * @param moi le combattant de cette fenêtre
     * @param controleur le contrôleur du joueur humain, ou null si c'est un robot
     */
    public FenetreJoueur(Partie partie, Combattant moi, ControleurHumain controleur) {
        super(partie, "Joueur : " + moi.getNom(),
                new ProxyJoueur(new PlateauComplet(partie), moi), moi);
        this.moi = moi;
        this.controleur = controleur;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(3, 3));
        add(infos, BorderLayout.NORTH);
        add(panneau, BorderLayout.CENTER);
        add(statut, BorderLayout.SOUTH);

        if (controleur != null) {
            installerClavier();
            installerSouris();
            statut.setText(AIDE);
        } else {
            statut.setText("Robot : fenêtre en lecture seule");
        }
        rafraichir();
        afficher();
    }

    /**
     * Met à jour les informations du joueur à chaque événement de la partie.
     *
     * @param e l'événement qui vient de se produire
     */
    @Override
    protected void apresMiseAJour(Evenement e) {
        rafraichir();
    }

    // ---------- Affichage ----------

    /**
     * Met à jour la ligne d'informations : énergie, munitions, bouclier
     * et indication de qui doit jouer.
     */
    private void rafraichir() {
        String etat;
        if (!moi.estVivant()) {
            etat = "ÉLIMINÉ";
        } else if (partie.estTerminee()) {
            etat = "Partie terminée";
        } else if (partie.getJoueurCourant() == moi) {
            etat = ">>> À VOUS DE JOUER <<<";
        } else {
            etat = "Au tour de " + partie.getJoueurCourant().getNom();
        }
        infos.setText(String.format("%s | Énergie : %d | Mines : %d | Bombes : %d | Tirs : %d%s | %s",
                moi.getNom(), Math.max(0, moi.getEnergie()),
                moi.getMunitions(TypeArme.MINE), moi.getMunitions(TypeArme.BOMBE),
                moi.getMunitions(TypeArme.TIR),
                moi.estProtege() ? " | BOUCLIER" : "", etat));
    }

    // ---------- Clavier ----------

    /**
     * Associe chaque touche à son action : flèches, B, Espace, W, X, V et Échap.
     */
    private void installerClavier() {
        lier("LEFT", () -> jouer(Actions.deplacer(Direction.GAUCHE, partie.getParametres())));
        lier("RIGHT", () -> jouer(Actions.deplacer(Direction.DROITE, partie.getParametres())));
        lier("UP", () -> jouer(Actions.deplacer(Direction.HAUT, partie.getParametres())));
        lier("DOWN", () -> jouer(Actions.deplacer(Direction.BAS, partie.getParametres())));
        lier("B", () -> jouer(Actions.activerBouclier(partie.getParametres())));
        lier("SPACE", () -> jouer(Actions.attendre()));
        lier("W", () -> entrerModePose(Mode.POSE_BOMBE, TypeArme.BOMBE));
        lier("X", () -> entrerModePose(Mode.POSE_MINE, TypeArme.MINE));
        lier("V", this::basculerVisibilite);
        lier("ESCAPE", this::annuler);
    }

    /**
     * Lie une touche à une action, valable quand la fenêtre a le focus.
     *
     * @param touche le nom de la touche (par exemple "LEFT", "W")
     * @param action ce qu'il faut exécuter quand la touche est pressée
     */
    private void lier(String touche, Runnable action) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(touche), touche);
        getRootPane().getActionMap().put(touche, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    // ---------- Souris ----------

    /**
     * Installe la souris sur le plateau : un clic gauche pose en mode pose,
     * un glissement suivi d'un relâchement tire, un clic droit annule.
     */
    private void installerSouris() {
        MouseAdapter souris = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e)) {
                    annuler();
                } else if (mode == Mode.NORMAL) {
                    viseeEnCours = true;
                } else {
                    cliquerPourPoser(e.getPoint());
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (viseeEnCours) {
                    mettreAJourVisee(e.getPoint());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (!viseeEnCours) {
                    return;
                }
                viseeEnCours = false;
                Direction d = directionVisee;
                directionVisee = null;
                panneau.effacerSurcouche();
                if (d != null) {
                    tirer(d);
                }
            }
        };
        panneau.addMouseListener(souris);
        panneau.addMouseMotionListener(souris);
    }

    /**
     * Pendant le glissement : calcule la direction visée et affiche la ligne
     * pointillée et les cases qui seraient touchées. On utilise la même méthode
     * que le vrai tir (Tir.zoneTouchee), donc ce qui est affiché est ce qui sera touché.
     *
     * @param souris la position actuelle de la souris sur le panneau
     */
    private void mettreAJourVisee(Point souris) {
        Point centre = panneau.centreDe(moi.getPosition());
        Direction d = Visee.direction(souris.x - centre.x, souris.y - centre.y, PanneauGrille.TAILLE / 2);
        directionVisee = d;
        if (d == null) {
            panneau.effacerSurcouche();
            return;
        }
        List<Position> cases = new Tir(d).zoneTouchee(moi, partie).positions();   // même logique que le vrai tir
        Point fin;
        if (cases.isEmpty()) {
            fin = new Point(centre.x + d.getDx() * PanneauGrille.TAILLE / 2,
                            centre.y + d.getDy() * PanneauGrille.TAILLE / 2);
        } else {
            fin = panneau.centreDe(cases.get(cases.size() - 1));
        }
        panneau.setCibles(cases);
        panneau.setLigneVisee(centre, fin);
    }

    /**
     * Tire dans une direction, s'il reste des munitions.
     *
     * @param d la direction du tir (HAUT, BAS, GAUCHE ou DROITE)
     */
    private void tirer(Direction d) {
        if (!moi.aMunition(TypeArme.TIR)) {
            statut.setText("Plus de munitions de tir");
            return;
        }
        jouer(Actions.tirer(d));
    }

    // ---------- Pose de mines et de bombes ----------

    /**
     * Passe en mode pose et met en surbrillance les cases voisines où l'on peut poser.
     *
     * @param nouveau le mode de pose (bombe ou mine)
     * @param arme l'arme correspondante, dont il faut avoir des munitions
     */
    private void entrerModePose(Mode nouveau, TypeArme arme) {
        if (!moi.aMunition(arme)) {
            statut.setText(arme == TypeArme.MINE ? "Plus de mines" : "Plus de bombes");
            return;
        }
        mode = nouveau;
        panneau.effacerSurcouche();
        panneau.setCibles(voisinesPosables());
        afficherInvitePose();
    }

    /**
     * Donne les cases voisines (8 au maximum) où l'on peut poser : dans la grille et sans mur.
     *
     * @return la liste de ces positions
     */
    private List<Position> voisinesPosables() {
        List<Position> res = new ArrayList<>();
        for (Direction d : Direction.values()) {
            Position p = moi.getPosition().decale(d);
            if (vue.estDansGrille(p) && vue.getType(p) != TypeCase.MUR) {
                res.add(p);
            }
        }
        return res;
    }

    /**
     * Pose l'arme choisie sur la case cliquée, si c'est une case voisine.
     *
     * @param pixel l'endroit du clic sur le panneau
     */
    private void cliquerPourPoser(Point pixel) {
        Position cliquee = panneau.positionDe(pixel);
        for (Direction d : Direction.values()) {
            if (moi.getPosition().decale(d).equals(cliquee)) {
                jouer(mode == Mode.POSE_BOMBE
                        ? Actions.poserBombe(d, visibilite)
                        : Actions.poserMine(d, visibilite));
                return;
            }
        }
        statut.setText("Cliquez sur une case voisine (en surbrillance)");
    }

    /**
     * Alterne entre pose privée (visible par soi seul) et publique (visible par tous).
     */
    private void basculerVisibilite() {
        visibilite = (visibilite == Visibilite.PRIVEE) ? Visibilite.PUBLIQUE : Visibilite.PRIVEE;
        if (mode != Mode.NORMAL) {
            afficherInvitePose();
        } else {
            statut.setText("Prochaine pose : " + (visibilite == Visibilite.PRIVEE ? "privée" : "publique"));
        }
    }

    /**
     * Affiche le message d'aide du mode pose avec la visibilité choisie.
     */
    private void afficherInvitePose() {
        statut.setText("Cliquez sur une case voisine (pose "
                + (visibilite == Visibilite.PRIVEE ? "privée" : "publique") + ") - Échap pour annuler");
    }

    // ---------- Communes ----------

    /**
     * Envoie l'action au contrôleur. Si elle est refusée, affiche la raison.
     *
     * @param action l'action voulue par le joueur
     */
    private void jouer(Action action) {
        String erreur = controleur.jouer(action);
        if (erreur == null) {
            annuler();
            statut.setText(AIDE);
        } else {
            statut.setText(erreur);
        }
    }

    /**
     * Annule le mode en cours (pose ou visée) et efface la surcouche du plateau.
     */
    private void annuler() {
        mode = Mode.NORMAL;
        viseeEnCours = false;
        directionVisee = null;
        panneau.effacerSurcouche();
    }
}