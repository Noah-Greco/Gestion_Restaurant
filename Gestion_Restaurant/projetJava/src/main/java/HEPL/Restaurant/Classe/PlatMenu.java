package HEPL.Restaurant.Classe;

/**
 * Représente un plat du menu :
 * - nom (affiché dans la liste),
 * - composition (description),
 * - chemin d’accès à l’image (depuis la racine du projet).
 */
public class PlatMenu {
    private final String nom;
    private final String composition;
    private final String cheminImage;

    public PlatMenu(String nom, String composition, String cheminImage) {
        this.nom = nom;
        this.composition = composition;
        this.cheminImage = cheminImage;
    }

    public String getNom() {
        return nom;
    }

    public String getComposition() {
        return composition;
    }

    public String getCheminImage() {
        return cheminImage;
    }
}
