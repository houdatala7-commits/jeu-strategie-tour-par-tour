package jeu.vue;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Chargement des icônes du jeu : ground, wall, bomb, mine, ep, main, enemies, target.
 *
 * Chaque image n'est chargée qu'une seule fois puis gardée en mémoire (cache).
 * Si une image est introuvable, la vue dessine une forme de secours à la place :
 * le jeu ne plante jamais.
 *
 * @author MOALI & TALAMALEK
 */
final class Images {

    private static final Map<String, BufferedImage> CACHE = new HashMap<>();
    private static final String[] DOSSIERS = {"assets/tiles/", "src/assets/tiles/"};

    /**
     * Constructeur privé : classe utilitaire, on utilise seulement get().
     */
    private Images() {
    }

    /**
     * Donne une icône, en la chargeant la première fois.
     *
     * @param nom le nom de l'image sans extension (par exemple "wall")
     * @return l'image, ou null si elle est introuvable
     */
    static BufferedImage get(String nom) {
        if (!CACHE.containsKey(nom)) {
            CACHE.put(nom, charger(nom));
        }
        return CACHE.get(nom);
    }

    /**
     * Charge une image : d'abord dans le classpath (/assets/tiles/),
     * puis dans les dossiers assets/tiles/ et src/assets/tiles/ à côté du programme.
     *
     * @param nom le nom de l'image sans extension
     * @return l'image, ou null si elle est introuvable ou illisible
     */
    private static BufferedImage charger(String nom) {
        String fichier = nom + ".png";
        try (InputStream in = Images.class.getResourceAsStream("/assets/tiles/" + fichier)) {
            if (in != null) {
                return ImageIO.read(in);
            }
        } catch (IOException e) {
            // on essaie les dossiers ci-dessous
        }
        for (String dossier : DOSSIERS) {
            File f = new File(dossier + fichier);
            if (f.isFile()) {
                try {
                    return ImageIO.read(f);
                } catch (IOException e) {
                    // image illisible : on passe au suivant
                }
            }
        }
        System.err.println("Image introuvable : " + fichier + " (dessin de secours utilisé)");
        return null;
    }
}