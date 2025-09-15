package HEPL.Restaurant.Classe;

public class Ingredient {
    private String nom;
    private boolean disponible;

    public Ingredient(String nom, boolean disponible) {
        this.nom = nom;
        this.disponible = disponible;
    }

    public String getNom() {
        return nom;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Ingrédient : " + nom + "\n"
                + "Statut : " + (disponible ? "Disponible" : "Rupture de stock");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Ingredient other = (Ingredient) obj;

        return this.nom != null && this.nom.equals(other.nom);
    }

}
