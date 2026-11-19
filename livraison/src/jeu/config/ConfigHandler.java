package jeu.config;

import jeu.modele.regle.Parametres;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;
import java.util.List;

/**
 * Handler SAX qui accumule les données du fichier config.xml pour
 * produire une Configuration.
 * 
 * Lit config.xml avec SAX : le parseur appelle startElement pour chaque balise ouvrante,
 * et on remplit Parametres et la liste des joueurs au fur et à mesure.
 * Un attribut absent garde sa valeur par défaut (stratégie
 * "fail-soft")
 * 
 * @author MOALI & TALAMALEK
 */
public class ConfigHandler extends DefaultHandler {

    /** Paramètres accumulés au fil du parsing (valeurs par défaut au départ). */
    private final Parametres parametres = new Parametres();

    /** Descriptions de joueurs accumulées au fil du parsing. */
    private final List<DescriptionJoueur> joueurs = new ArrayList<>();

    /** Type de remplissage de la grille (valeur par défaut : "aleatoire"). */
    private String typeRemplissage = "aleatoire";

    /** Nombre de murs à placer (valeur par défaut : 0). */
    private int nbMurs = 0;

    /** Nombre de pastilles à placer (valeur par défaut : 0). */
    private int nbPastilles = 0;

    /** Graine aléatoire optionnelle (null = non fournie). */
    private Long graine = null;


    /**
     * Callback SAX déclenché à chaque balise ouvrante.
     * Remplit l'état interne en fonction du nom de la balise.
     *
     * @throws SAXException si une valeur est invalide (entier attendu, nom manquant...)
     */
    @Override
    public void startElement(String uri, String localName, String qName, Attributes a) throws SAXException {
        switch (qName) {
            case "grille":
                parametres.setLargeur(entier(a, qName, "largeur", parametres.getLargeur()));
                parametres.setHauteur(entier(a, qName, "hauteur", parametres.getHauteur()));
                break;
            case "regles":
                parametres.setEnergieInitiale(entier(a, qName, "energie", parametres.getEnergieInitiale()));
                parametres.setCoutDeplacement(entier(a, qName, "coutDeplacement", parametres.getCoutDeplacement()));
                parametres.setCoutBouclier(entier(a, qName, "coutBouclier", parametres.getCoutBouclier()));
                parametres.setDegatsTir(entier(a, qName, "degatsTir", parametres.getDegatsTir()));
                parametres.setDegatsExplosion(entier(a, qName, "degatsExplosion", parametres.getDegatsExplosion()));
                parametres.setPorteeTir(entier(a, qName, "porteeTir", parametres.getPorteeTir()));
                parametres.setDelaiBombe(entier(a, qName, "delaiBombe", parametres.getDelaiBombe()));
                parametres.setEnergiePastille(entier(a, qName, "energiePastille", parametres.getEnergiePastille()));
                break;
            case "remplissage":
                typeRemplissage = texte(a, "type", typeRemplissage);
                nbMurs = entier(a, qName, "murs", nbMurs);
                nbPastilles = entier(a, qName, "pastilles", nbPastilles);
                break;
            case "graine":
                graine = (long) entier(a, qName, "valeur", 0);
                break;
            case "joueur":
                String nom = a.getValue("nom");
                if (nom == null || nom.trim().isEmpty()) {
                    throw new SAXException("Un <joueur> doit avoir un attribut nom");
                }
                joueurs.add(new DescriptionJoueur(nom,
                        texte(a, "profil", "equilibre"),
                        texte(a, "strategie", "aleatoire")));
                break;
            default:
                break;                                      // balise inconnue ou <jeu>, <joueurs> : on ignore
        }
    }

    /**
     * Callback SAX appelé à la fin du document.
     * Vérifie la cohérence globale (au moins 2 joueurs).
     *
     * @throws SAXException si moins de 2 joueurs ont été déclarés
     */
    @Override
    public void endDocument() throws SAXException {
        if (joueurs.size() < 2) {
            throw new SAXException("Il faut au moins 2 joueurs (trouvés : " + joueurs.size() + ")");
        }
    }


    /**
     * Produit la Configuration à partir de l'état accumulé.
     * À appeler une fois le parsing terminé.
     *
     * @return la configuration complète
     */
    public Configuration getConfiguration() {
        return new Configuration(parametres, typeRemplissage, nbMurs, nbPastilles, graine, joueurs);
    }

    // ---------- Lecture des attributs ----------

    /** Lit un attribut texte, retourne defaut s'il est absent ou vide. */
    private String texte(Attributes a, String nom, String defaut) {
        String v = a.getValue(nom);
        return (v == null || v.trim().isEmpty()) ? defaut : v.trim();
    }


    /** Lit un attribut entier, retourne defaut s'il est absent, lève une exception s'il est invalide. */
    private int entier(Attributes a, String balise, String nom, int defaut) throws SAXException {
        String v = a.getValue(nom);
        if (v == null) {
            return defaut;
        }
        try {
            return Integer.parseInt(v.trim());
        } catch (NumberFormatException e) {
            throw new SAXException("<" + balise + " " + nom + "=\"" + v + "\"> : entier attendu");
        }
    }
}