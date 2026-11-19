package jeu.vue;

import jeu.modele.combattant.Combattant;
import jeu.modele.combattant.TypeArme;
import jeu.modele.regle.EcouteurPartie;
import jeu.modele.regle.Evenement;
import jeu.modele.regle.Partie;

import javax.swing.table.AbstractTableModel;

/**
 * Modèle de la table des combattants (patterns Adapter et Observer).
 *
 * Adapter : il fait passer la liste des combattants de la Partie pour un modèle de JTable.
 * Observer : il s'abonne à la Partie et prévient la table quand les données changent.
 *
 * @author MOALI & TALAMALEK
 */
public class ModeleTableCombattants extends AbstractTableModel implements EcouteurPartie {

    private static final String[] COLONNES = {"Joueur", "Énergie", "Mines", "Bombes", "Tirs", "Bouclier", "État"};

    private final Partie partie;

    /**
     * Crée le modèle et l'abonne à la partie.
     *
     * @param partie la partie dont on affiche les combattants
     */
    public ModeleTableCombattants(Partie partie) {
        this.partie = partie;
        partie.ajouterEcouteur(this);
    }

    /**
     * Donne le nombre de lignes de la table.
     *
     * @return le nombre de combattants, morts compris
     */
    @Override
    public int getRowCount() {
        return partie.getCombattants().size();
    }

    /**
     * Donne le nombre de colonnes de la table.
     *
     * @return le nombre de colonnes
     */
    @Override
    public int getColumnCount() {
        return COLONNES.length;
    }

    /**
     * Donne le titre d'une colonne.
     *
     * @param col le numéro de la colonne
     * @return le titre de la colonne
     */
    @Override
    public String getColumnName(int col) {
        return COLONNES[col];
    }

    /**
     * Donne la valeur d'une cellule : nom, énergie, munitions, bouclier ou état du combattant.
     *
     * @param ligne le numéro de la ligne (un combattant)
     * @param col le numéro de la colonne
     * @return la valeur à afficher dans la cellule
     */
    @Override
    public Object getValueAt(int ligne, int col) {
        Combattant c = partie.getCombattants().get(ligne);
        switch (col) {
            case 0: return c.getNom();
            case 1: return Math.max(0, c.getEnergie());
            case 2: return c.getMunitions(TypeArme.MINE);
            case 3: return c.getMunitions(TypeArme.BOMBE);
            case 4: return c.getMunitions(TypeArme.TIR);
            case 5: return c.estProtege() ? "oui" : "non";
            default:
                if (!c.estVivant()) return "Éliminé";
                return (!partie.estTerminee() && c == partie.getJoueurCourant()) ? "À jouer" : "En vie";
        }
    }

    /**
     * Prévient la table que les données ont changé.
     *
     * @param e l'événement qui vient de se produire
     */
    @Override
    public void partieModifiee(Evenement e) {
        fireTableDataChanged();
    }
}