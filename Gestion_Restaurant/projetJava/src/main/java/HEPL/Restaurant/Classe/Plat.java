package HEPL.Restaurant.Classe;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Plat implements Identifiable{
    private String id;
    private String nom;
    private float prix;
    private String categorie;
    private boolean disponible;
    private LocalDate dateAjout;
    private List<Ingredient> ingredients;

    public Plat(String nom, float prix, String categorie) {
        this.id = UUID.randomUUID().toString();
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
        this.disponible = true;
        this.dateAjout = LocalDate.now();
        this.ingredients = new ArrayList<>();
    }

    public void ajouterIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public void ajouterIngredients(List<Ingredient> liste) {
        ingredients.addAll(liste);
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public float getPrix() {
        return prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public LocalDate getDateAjout() {
        return dateAjout;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String info = "Plat : " + nom + "\n";
        info += "Catégorie : " + categorie + "\n";
        info += "Prix : " + prix + " €\n";
        info += "Disponible : " + (disponible ? "Oui" : "Non") + "\n";
        info += "Ajouté le : " + dateAjout + "\n";
        info += "Ingrédients :\n";

        if (ingredients.isEmpty()) {
            info += " - Aucun ingrédient associé\n";
        } else {
            for (Ingredient i : ingredients) {
                info += " - " + i.getNom();
                if (!i.isDisponible()) {
                    info += " (rupture)";
                }
                info += "\n";
            }
        }

        return info;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Plat other = (Plat) obj;

        return this.id != null && this.id.equals(other.id);
    }

}
