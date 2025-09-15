package HEPL.Restaurant.Classe;

import java.util.ArrayList;
import java.util.List;

public class Ingredient_Disponible {
    private List<Ingredient> liste;

    public Ingredient_Disponible() {
        this.liste = new ArrayList<>();

        // Ingrédients disponibles par défaut
        liste.add(new Ingredient("Tomate", true));
        liste.add(new Ingredient("Salade", true));
        liste.add(new Ingredient("Poulet", true));
        liste.add(new Ingredient("Fromage", true));
        liste.add(new Ingredient("Oignon", true));
    }

    public List<Ingredient> getListe() {
        return liste;
    }

    @Override
    public String toString() {
        String info = "Liste des ingrédients disponibles :\n";
        for (Ingredient i : liste) {
            info += i.getNom(); //Possible d'apl getNom car c'est une ligne d'ingrédient donc on prend la méthode de là
            if (!i.isDisponible()) {
                info += " (rupture)";
            }
            info += "\n";
        }
        return info;
    }
}
