package jeu.config;


/**
 * Exception métier levée pour toute erreur de lecture ou de validation
 * du fichier de configuration.
 *
 * Elle encapsule les exceptions bas niveau (SAXException, IOException,
 * ParserConfigurationException) afin que le code appelant n'ait à
 * intercepter qu'un seul type d'exception et reste indépendant de
 * l'API SAX utilisée en interne.
 * 
 * @author MOALI & TALAMALEK
 */
public class ConfigException extends Exception {

    /**
     * Construit une exception avec un message explicite.
     *
     * @param message description de l'erreur de configuration
     */
    public ConfigException(String message) {
        super(message);
    }

    /**
     * Construit une exception en encapsulant la cause d'origine.
     *
     * @param message description de l'erreur de configuration
     * @param cause   exception bas niveau à l'origine du problème
     */
    public ConfigException(String message, Throwable cause) {
        super(message, cause);
    }
}