package jeu.vue;

import jeu.controleur.ControleurPartie;
import jeu.modele.regle.Evenement;
import jeu.modele.regle.Partie;
import jeu.modele.vision.PlateauComplet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JToggleButton;
import java.awt.BorderLayout;
import java.awt.Dimension;

/**
 * Fenêtre principale : le plateau complet (mines et bombes privées comprises),
 * la table des combattants, le journal des événements et les boutons de contrôle.
 *
 * Les boutons Suivant et Auto, ainsi que le curseur de délai, commandent
 * le ControleurPartie. La fermer arrête tout le programme.
 *
 * @author MOALI & TALAMALEK
 */
public class FenetreGenerale extends FenetreBase {

    private final ControleurPartie controleur;
    private final JTextArea journal = new JTextArea(12, 34);
    private final JLabel infoTour = new JLabel();
    private final JButton boutonSuivant = new JButton("Suivant");
    private final JToggleButton boutonAuto = new JToggleButton("Auto");

    /**
     * Construit et affiche la fenêtre générale.
     *
     * @param partie la partie observée
     * @param controleur le contrôleur qui fait avancer la partie
     */
    public FenetreGenerale(Partie partie, ControleurPartie controleur) {
        super(partie, "Vue générale", new PlateauComplet(partie), null);
        this.controleur = controleur;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTable table = new JTable(new ModeleTableCombattants(partie));
        table.setFillsViewportHeight(true);
        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setPreferredSize(new Dimension(440, 130));

        journal.setEditable(false);
        JPanel droite = new JPanel(new BorderLayout(5, 5));
        droite.add(scrollTable, BorderLayout.NORTH);
        droite.add(new JScrollPane(journal), BorderLayout.CENTER);

        JSlider delai = new JSlider(100, 1500, 500);
        delai.setToolTipText("Délai entre deux actions en mode Auto (ms)");
        delai.addChangeListener(e -> controleur.setDelai(delai.getValue()));

        boutonSuivant.addActionListener(e -> controleur.suivant());
        boutonAuto.addActionListener(e -> {
            if (boutonAuto.isSelected()) {
                controleur.demarrerAuto();
            } else {
                controleur.arreter();
            }
        });

        JPanel boutons = new JPanel();
        boutons.add(boutonSuivant);
        boutons.add(boutonAuto);
        boutons.add(new JLabel("Délai :"));
        boutons.add(delai);
        boutons.add(infoTour);

        setLayout(new BorderLayout(5, 5));
        add(panneau, BorderLayout.WEST);
        add(droite, BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);
        rafraichir();
        afficher();
    }

    /**
     * Ajoute l'événement au journal et met à jour l'affichage du tour.
     *
     * @param e l'événement qui vient de se produire
     */
    @Override
    protected void apresMiseAJour(Evenement e) {
        journal.append("[tour " + partie.getNumeroTour() + "] " + e + "\n");
        journal.setCaretPosition(journal.getDocument().getLength());
        rafraichir();
    }

    /**
     * Met à jour le numéro de tour affiché. Quand la partie est terminée,
     * désactive les boutons et arrête le mode automatique.
     */
    private void rafraichir() {
        if (partie.estTerminee()) {
            boutonSuivant.setEnabled(false);
            boutonAuto.setSelected(false);
            boutonAuto.setEnabled(false);
            controleur.arreter();
            infoTour.setText("Partie terminée");
        } else {
            infoTour.setText("Tour " + partie.getNumeroTour());
        }
    }
}