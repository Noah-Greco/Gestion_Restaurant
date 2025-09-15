package HEPL.Restaurant.Classe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe statique contenant la liste « hard-codée » des plats du menu.
 * Pour ajouter un nouveau plat, il suffit d’ajouter une ligne ci-dessous avec new PlatMenu(...).
 */
public class Menu {

    // Liste immuable de tous les PlatMenu
    private static final List<PlatMenu> LISTE_PLATS;

    static {
        List<PlatMenu> temp = new ArrayList<>();

        temp.add(new PlatMenu(
                "Pizza Margherita",
                "Tomate, Mozzarella, Basilic",
                "images/pizza.jpg"
        ));

        temp.add(new PlatMenu(
                "Burger Classique",
                "Pain, Steak, Laitue, Tomate, Fromage",
                "images/hamburger.jpg"
        ));

        temp.add(new PlatMenu(
                "Salade César",
                "Laitue, Poulet, Parmesan, Croûtons",
                "images/salade.jpg"      // placez salade.jpg dans /images
        ));

        // Si vous voulez ajouter d’autres plats, faites :
        // temp.add(new PlatMenu("Nom du plat", "Composition …", "images/nom_image.png"));

        LISTE_PLATS = Collections.unmodifiableList(temp);
    }

    /**
     * Retourne la liste immuable de tous les plats du menu.
     */
    public static List<PlatMenu> getPlats() {
        return LISTE_PLATS;
    }
}
