package jeu.vue;

import jeu.modele.combattant.Combattant;
import jeu.modele.element.Bombe;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Position;
import jeu.modele.plateau.TypeCase;
import jeu.modele.vision.VuePlateau;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Stroke;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Panneau qui dessine un plateau vu à travers une VuePlateau (complète ou proxy d'un joueur).
 *
 * C'est le même composant pour toutes les fenêtres : comme il ne dépend que de VuePlateau,
 * il ne peut afficher que ce que le joueur a le droit de voir.
 * Il peut aussi dessiner par-dessus le plateau des cases ciblées et une ligne de visée pointillée.
 *
 * @author MOALI & TALAMALEK
 */
public class PanneauGrille extends JPanel {

    /** Taille d'une case en pixels. */
    public static final int TAILLE = 36;
    private static final Stroke POINTILLES =
            new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{6f, 6f}, 0f);

    private final VuePlateau vue;
    private final Combattant moi;                          // null pour la vue générale
    private List<Position> cibles = new ArrayList<>();
    private Point departLigne;
    private Point finLigne;

    /**
     * Crée le panneau à la taille du plateau.
     *
     * @param vue ce que le panneau a le droit de montrer
     * @param moi le combattant de la fenêtre (dessiné avec l'icône "main"), ou null pour la vue générale
     */
    public PanneauGrille(VuePlateau vue, Combattant moi) {
        this.vue = vue;
        this.moi = moi;
        setPreferredSize(new Dimension(vue.getLargeur() * TAILLE, vue.getHauteur() * TAILLE));
    }

    // ---------- Conversions pixels <-> cases ----------

    /**
     * Convertit un point du panneau en position de case.
     *
     * @param pixel un point en pixels
     * @return la position de la case qui contient ce point
     */
    public Position positionDe(Point pixel) {
        return new Position(pixel.x / TAILLE, pixel.y / TAILLE);
    }

    /**
     * Donne le centre d'une case en pixels.
     *
     * @param p la position de la case
     * @return le point au centre de la case
     */
    public Point centreDe(Position p) {
        return new Point(p.getX() * TAILLE + TAILLE / 2, p.getY() * TAILLE + TAILLE / 2);
    }

    // ---------- Surcouche (visée, cases de pose) ----------

    /**
     * Définit les cases à mettre en surbrillance (cases visées ou cases de pose possibles).
     *
     * @param cibles les positions à surligner
     */
    public void setCibles(List<Position> cibles) {
        this.cibles = new ArrayList<>(cibles);
        repaint();
    }

    /**
     * Définit la ligne pointillée de visée.
     *
     * @param depart le point de départ, en pixels
     * @param fin le point d'arrivée, en pixels
     */
    public void setLigneVisee(Point depart, Point fin) {
        this.departLigne = depart;
        this.finLigne = fin;
        repaint();
    }

    /**
     * Efface les cases en surbrillance et la ligne de visée.
     */
    public void effacerSurcouche() {
        cibles = new ArrayList<>();
        departLigne = null;
        finLigne = null;
        repaint();
    }

    // ---------- Dessin ----------

    /**
     * Dessine le plateau case par case (sol, mur, éléments visibles, combattant),
     * puis la surcouche par-dessus.
     *
     * @param g le contexte graphique
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        for (int y = 0; y < vue.getHauteur(); y++) {
            for (int x = 0; x < vue.getLargeur(); x++) {
                Position p = new Position(x, y);
                int px = x * TAILLE;
                int py = y * TAILLE;

                dessiner(g2, "ground", px, py, new Color(225, 225, 225));
                if (vue.getType(p) == TypeCase.MUR) {
                    dessiner(g2, "wall", px, py, new Color(90, 90, 90));
                    continue;
                }
                for (ElementPlateau e : vue.getElementsVisibles(p)) {
                    dessinerElement(g2, e, px, py);
                }
                Combattant c = vue.getOccupant(p);
                if (c != null) {
                    dessinerCombattant(g2, c, px, py);
                }
            }
        }
        dessinerSurcouche(g2);
    }

    /**
     * Dessine un élément (pastille, mine ou bombe). Pour une bombe,
     * affiche aussi son compte à rebours au centre de la case.
     *
     * @param g2 le contexte graphique
     * @param e l'élément à dessiner
     * @param px la position x de la case en pixels
     * @param py la position y de la case en pixels
     */
    private void dessinerElement(Graphics2D g2, ElementPlateau e, int px, int py) {
        switch (e.getType()) {
            case PASTILLE:
                dessiner(g2, "ep", px, py, new Color(60, 120, 230));
                break;
            case MINE:
                dessiner(g2, "mine", px, py, new Color(200, 40, 40));
                break;
            case BOMBE:
                dessiner(g2, "bomb", px, py, Color.BLACK);
                if (e instanceof Bombe) {                  // compte à rebours au centre
                    String n = String.valueOf(((Bombe) e).getCompteARebours());
                    g2.setColor(Color.BLACK);
                    g2.drawString(n, px + TAILLE / 2 - 2, py + TAILLE / 2 + 5);
                    g2.setColor(Color.WHITE);
                    g2.drawString(n, px + TAILLE / 2 - 3, py + TAILLE / 2 + 4);
                }
                break;
            default:
                break;
        }
    }

    /**src/jeu/strategie/StrategieChasseur.java
     * Dessine un combattant avec sa barre d'énergie, l'initiale de son nom
     * et un anneau bleu si son bouclier est actif.
     *
     * @param g2 le contexte graphique
     * @param c le combattant à dessiner
     * @param px la position x de la case en pixels
     * @param py la position y de la case en pixels
     */
    private void dessinerCombattant(Graphics2D g2, Combattant c, int px, int py) {
        if (c == moi) {
            dessiner(g2, "main", px, py, new Color(40, 170, 70));
        } else {
            dessiner(g2, "enemies", px, py, new Color(230, 140, 30));
        }
        // barre d'énergie en haut de la case
        int base = Math.max(1, vue.getParametres().getEnergieInitiale());
        double ratio = Math.min(1.0, Math.max(0.0, c.getEnergie() / (double) base));
        g2.setColor(Color.WHITE);
        g2.fillRect(px + 3, py + 1, TAILLE - 6, 4);
        g2.setColor(ratio > 0.5 ? new Color(40, 170, 70) : ratio > 0.25 ? Color.ORANGE : Color.RED);
        g2.fillRect(px + 3, py + 1, (int) ((TAILLE - 6) * ratio), 4);
        // initiale du jousrc/jeu/strategie/StrategieChasseur.javaeur
        if (!c.getNom().isEmpty()) {
            g2.setColor(Color.BLACK);
            g2.drawString(c.getNom().substring(0, 1), px + TAILLE - 11, py + TAILLE - 4);
        }
        // anneau bleu si bouclier actif
        if (c.estProtege()) {
            Stroke ancien = g2.getStroke();
            g2.setColor(Color.CYAN);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(px + 1, py + 1, TAILLE - 3, TAILLE - 3);
            g2.setStroke(ancien);
        }
    }

    /**
     * Dessine par-dessus le plateau les cases ciblées et la ligne de visée pointillée.
     *
     * @param g2 le contexte graphique
     */
    private void dessinerSurcouche(Graphics2D g2) {
        for (Position p : cibles) {
            dessiner(g2, "target", p.getX() * TAILLE, p.getY() * TAILLE, new Color(255, 220, 0));
        }
        if (departLigne != null && finLigne != null) {
            Stroke ancien = g2.getStroke();
            g2.setColor(Color.RED);
            g2.setStroke(POINTILLES);
            g2.drawLine(departLigne.x, departLigne.y, finLigne.x, finLigne.y);
            g2.setStroke(ancien);
        }
    }

    /**
     * Dessine une icône, ou une forme de secours si l'image est introuvable.
     *
     * @param g2 le contexte graphique
     * @param nom le nom de l'image (par exemple "wall")
     * @param px la position x en pixels
     * @param py la position y en pixels
     * @param secours la couleur de la forme de secours
     */
    private void dessiner(Graphics2D g2, String nom, int px, int py, Color secours) {
        BufferedImage img = Images.get(nom);
        if (img != null) {
            g2.drawImage(img, px, py, TAILLE, TAILLE, null);
        } else if (nom.equals("ground")) {
            g2.setColor(secours);
            g2.fillRect(px, py, TAILLE, TAILLE);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawRect(px, py, TAILLE, TAILLE);
        } else if (nom.equals("target")) {
            g2.setColor(secours);
            g2.drawRect(px + 2, py + 2, TAILLE - 5, TAILLE - 5);
        } else {
            g2.setColor(secours);
            g2.fillOval(px + 6, py + 6, TAILLE - 12, TAILLE - 12);
        }
    }
}