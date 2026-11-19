package jeu.config;

import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Façade de chargement de la configuration.
 *
 * Cache toute la complexité de l'API SAX : création du parseur, du
 * ConfigHandler, gestion des exceptions. Le client n'a qu'à appeler
 * charger(String) ou charger(InputStream) et récupère un objet
 * Configuration prêt à l'emploi, ou une ConfigException en cas de problème.
 * Point d'entrée : lit un fichier XML et renvoie la Configuration.
 * 
 * @author MOALI& TALAMALEK
 */
public class ChargeurConfig {

    /**
     * Charge la configuration depuis un fichier sur disque.
     *
     * @param chemin chemin (relatif ou absolu) vers le fichier XML
     * @return la configuration chargée
     * @throws ConfigException si le fichier est introuvable, illisible ou invalide
     */
    public Configuration charger(String chemin) throws ConfigException {
        File fichier = new File(chemin);
        try (InputStream in = new FileInputStream(fichier)) {
            return charger(in);
        } catch (IOException e) {
            throw new ConfigException("Impossible de lire " + fichier.getAbsolutePath(), e);
        }
    }

    /**
     * Charge la configuration depuis un flux quelconque (fichier, resource, réseau...).
     *
     * Utilise SAX : un ConfigHandler est branché sur le parseur, celui-ci
     * accumule les données au fil des callbacks puis produit la Configuration
     * finale via ConfigHandler.getConfiguration().
     *
     * @param in flux d'entrée XML (non fermé par cette méthode)
     * @return la configuration chargée
     * @throws ConfigException si le XML est mal formé ou ne respecte pas les règles
     *                         (moins de 2 joueurs, entier attendu, etc.)
     */
    public Configuration charger(InputStream in) throws ConfigException {
        try {
            SAXParser parseur = SAXParserFactory.newInstance().newSAXParser();
            ConfigHandler handler = new ConfigHandler();
            parseur.parse(in, handler);
            return handler.getConfiguration();
        } catch (SAXException e) {
            throw new ConfigException("Fichier de configuration invalide : " + e.getMessage(), e);
        } catch (ParserConfigurationException | IOException e) {
            throw new ConfigException("Erreur de lecture de la configuration", e);
        }
    }
}