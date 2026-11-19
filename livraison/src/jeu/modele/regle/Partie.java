package jeu.modele.regle;

import jeu.modele.action.Action;
import jeu.modele.action.NeRienFaire;
import jeu.modele.combattant.Combattant;
import jeu.modele.element.ElementPlateau;
import jeu.modele.plateau.Case;
import jeu.modele.plateau.Grille;
import jeu.modele.plateau.Position;
import jeu.modele.vision.PlateauComplet;
import jeu.modele.vision.ProxyJoueur;
import jeu.modele.zone.Zone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Une partie : la grille, les combattants et le déroulement des tours.
 *
 * C'est le sujet de l'Observer (les vues s'abonnent) et le contexte du State
 * (le comportement de avancer() dépend de l'état courant).
 * L'ordre de jeu est fixe : 1-2-3-1-2-3... (ordre d'ajout des combattants,
 * les morts sont sautés).
 *
 * @author MOALI & TALAMALEK
 */
public class Partie {

    private final Grille grille;
    private final Parametres parametres;
    private final List<Combattant> combattants = new ArrayList<>();
    private final Map<Combattant, StrategieJoueur> strategies = new HashMap<>();
    private final List<EcouteurPartie> ecouteurs = new ArrayList<>();

    private EtatPartie etat = new EtatEnCours();
    private int indexCourant = 0; // à qui le tour (indice dans combattants)
    private int numeroTour = 1; // un tour = tous les vivants ont joué une fois
    private Combattant vainqueur;

    /**
     * Crée une partie sans combattant.
     *
     * @param grille la grille de jeu
     * @param parametres les réglages du jeu
     */
    public Partie(Grille grille, Parametres parametres) {
        this.grille = grille;
        this.parametres = parametres;
    }

    // ---------- Accès au modèle ----------

    /**
     * Donne la grille de jeu.
     *
     * @return la grille
     */
    public Grille getGrille() {
        return grille;
    }

    /**
     * Donne les réglages du jeu.
     *
     * @return les paramètres
     */
    public Parametres getParametres() {
        return parametres;
    }

    /**
     * Place un combattant sur la grille avec sa stratégie.
     *
     * @param c le combattant à ajouter
     * @param p sa position de départ (la case doit être libre, sinon exception)
     * @param strategie la façon dont il choisit ses actions (peut être null)
     */
    public void ajouterCombattant(Combattant c, Position p, StrategieJoueur strategie) {
        grille.getCase(p).setOccupant(c);
        c.setPosition(p);
        combattants.add(c);
        if (strategie != null) {
            strategies.put(c, strategie);
        }
    }

    /**
     * Variante sans stratégie : la partie attendra tant qu'il n'y en a pas.
     *
     * @param c le combattant à ajouter
     * @param p sa position de départ
     */
    public void ajouterCombattant(Combattant c, Position p) {
        ajouterCombattant(c, p, null);
    }

    /**
     * Donne tous les combattants, morts compris, dans l'ordre de jeu.
     *
     * @return une copie de la liste des combattants
     */
    public List<Combattant> getCombattants() {
        return new ArrayList<>(combattants);
    }

    /**
     * Donne les combattants encore en vie.
     *
     * @return une nouvelle liste des combattants vivants
     */
    public List<Combattant> getCombattantsVivants() {
        List<Combattant> vivants = new ArrayList<>();
        for (Combattant c : combattants) {
            if (c.estVivant()) {
                vivants.add(c);
            }
        }
        return vivants;
    }

    /**
     * Donne le combattant présent sur une case.
     *
     * @param p la position de la case
     * @return le combattant, ou null si personne n'est sur la case
     */
    public Combattant getCombattantEn(Position p) {
        return grille.getCase(p).getOccupant();
    }

    /**
     * Inflige des dégâts à tous les combattants présents dans la zone.
     *
     * C'est le seul endroit du code qui retire de l'énergie par attaque :
     * mine, bombe et tir passent par ici. Le bouclier est géré par
     * Combattant.subirDegats.
     *
     * @param zone les cases touchées
     * @param valeur les dégâts à infliger à chaque combattant touché
     */
    public void infligerDegats(Zone zone, int valeur) {
        for (Position p : zone.positions()) {
            if (grille.estDansGrille(p)) {
                Combattant c = getCombattantEn(p);
                if (c != null) {
                    c.subirDegats(valeur);
                }
            }
        }
    }

    // ---------- État de la partie ----------

    /**
     * Donne le numéro du tour en cours. Un tour est fini quand tous les vivants ont joué.
     *
     * @return le numéro du tour, à partir de 1
     */
    public int getNumeroTour() {
        return numeroTour;
    }

    /**
     * Indique si la partie est terminée.
     *
     * @return true s'il reste au plus un survivant
     */
    public boolean estTerminee() {
        return etat.estTerminee();
    }

    /**
     * Donne le vainqueur de la partie.
     *
     * @return le dernier survivant, ou null tant que la partie n'est pas finie ou en cas de match nul
     */
    public Combattant getVainqueur() {
        return vainqueur;
    }

    /**
     * Donne le combattant dont c'est le tour, en sautant les morts.
     *
     * @return le combattant courant, ou null s'il n'y a plus personne en vie
     */
    public Combattant getJoueurCourant() {
        if (getCombattantsVivants().isEmpty()) {
            return null;
        }
        while (!combattants.get(indexCourant).estVivant()) {
            indexCourant = (indexCourant + 1) % combattants.size();
        }
        return combattants.get(indexCourant);
    }

    // ---------- Observer ----------

    /**
     * Abonne un écouteur : il sera prévenu à chaque événement de la partie.
     *
     * @param e l'écouteur à ajouter
     */
    public void ajouterEcouteur(EcouteurPartie e) {
        ecouteurs.add(e);
    }

    /**
     * Désabonne un écouteur.
     *
     * @param e l'écouteur à retirer
     */
    public void retirerEcouteur(EcouteurPartie e) {
        ecouteurs.remove(e);
    }

    /**
     * Prévient tous les écouteurs. On parcourt une copie de la liste
     * au cas où un écouteur se désabonnerait pendant la notification.
     *
     * @param e l'événement à signaler
     */
    private void notifier(Evenement e) {
        for (EcouteurPartie ecouteur : new ArrayList<>(ecouteurs)) {
            ecouteur.partieModifiee(e);
        }
    }

    // ---------- Déroulement (le State décide si on joue) ----------

    /**
     * Fait jouer le combattant courant. Ne fait rien si la partie est terminée
     * (c'est l'état courant qui décide).
     */
    public void avancer() {
        etat.jouerTour(this);
    }

    /**
     * Change l'état de la partie. Visible seulement dans le package.
     *
     * @param etat le nouvel état
     */
    void setEtat(EtatPartie etat) {
        this.etat = etat;
    }

    /**
     * Joue le tour du combattant courant. Appelée par EtatEnCours.
     *
     * Étapes : le bouclier précédent expire, la stratégie choisit une action,
     * l'action est exécutée si elle est valide (sinon le joueur passe son tour),
     * les morts sont retirés, puis la fin de tour est traitée quand tous les
     * vivants ont joué. Si le joueur n'a pas encore décidé (humain), rien ne se
     * passe et son tour n'est pas consommé.
     */
    void executerTour() {
        if (verifierFin()) {
            return;
        }
        Combattant joueur = getJoueurCourant();
        int index = indexCourant;
        joueur.desactiverBouclier(); // le bouclier précédent expire

        StrategieJoueur strategie = strategies.get(joueur);
        if (strategie == null) {
            return; // pas de stratégie : on attend
        }
        Action choix = strategie.choisir(new ProxyJoueur(new PlateauComplet(this), joueur), joueur);
        if (choix == null) {
            return; // humain pas encore décidé : le tour n'est pas consommé
        }

        String message;
        Action action;
        if (choix.estValide(joueur, this)) {
            action = choix;
            message = joueur.getNom() + " : " + choix.description();
        } else {
            action = new NeRienFaire();
            message = joueur.getNom() + " : action impossible, passe son tour";
        }
        action.executer(joueur, this);
        notifier(new Evenement(joueur, message));
        retirerMorts();
        if (verifierFin()) {
            return;
        }

        if (estDernierDuTour(index)) { // tous les vivants ont joué
            finDeTour();
            retirerMorts();
            notifier(new Evenement(null, "Fin du tour " + numeroTour));
            numeroTour++;
        }
        indexCourant = (index + 1) % combattants.size();
        verifierFin();
    }

    /**
     * Indique si le combattant d'indice donné est le dernier à jouer dans ce tour.
     *
     * @param index l'indice du combattant qui vient de jouer
     * @return true si plus aucun vivant ne doit jouer après lui
     */
    private boolean estDernierDuTour(int index) {
        for (int i = index + 1; i < combattants.size(); i++) {
            if (combattants.get(i).estVivant()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Fin d'un tour complet : fait réagir tous les éléments du plateau
     * (compte à rebours des bombes, etc.).
     */
    private void finDeTour() {
        for (ElementPlateau e : grille.tousLesElements()) {
            e.surFinDeTour(this);
        }
    }

    /**
     * Retire de la grille les combattants dont l'énergie est tombée à 0 ou moins
     * et signale chaque élimination.
     */
    private void retirerMorts() {
        for (Combattant c : combattants) {
            if (!c.estVivant()) {
                Case cc = grille.getCase(c.getPosition());
                if (cc.getOccupant() == c) {
                    cc.setOccupant(null);
                    notifier(new Evenement(c, c.getNom() + " est éliminé"));
                }
            }
        }
    }

    /**
     * Passe la partie à l'état terminé s'il reste au plus un survivant,
     * en désignant le vainqueur (ou un match nul).
     *
     * @return true si la partie est terminée
     */
    private boolean verifierFin() {
        List<Combattant> vivants = getCombattantsVivants();
        if (vivants.size() > 1) {
            return false;
        }
        if (!etat.estTerminee()) {
            vainqueur = vivants.isEmpty() ? null : vivants.get(0);
            setEtat(new EtatTerminee());
            String message = (vainqueur == null) ? "Match nul" : vainqueur.getNom() + " remporte la partie";
            notifier(new Evenement(vainqueur, message));
        }
        return true;
    }
}