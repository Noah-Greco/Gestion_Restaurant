package HEPL.Restaurant.Classe;

import java.util.ArrayList;
import java.util.List;

public class Commande implements Facturable{
    private int numeroTable;
    private String nomServeur;
    private List<Plat> platsCommandes;

    public Commande(int numeroTable, String nomServeur) {
        this.numeroTable = numeroTable;
        this.nomServeur = nomServeur;
        this.platsCommandes = new ArrayList<>();
    }

    public void ajouterPlat(Plat plat) {
        platsCommandes.add(plat); //ajoute un elem a la fin dla liste
    }

    public float calculerTotal() {
        float total = 0;
        for (Plat plat : platsCommandes) { //for each
            total += plat.getPrix();
        }
        return total;
    }

    @Override
    public String toString() {
        String plats = "Plats commandés :\n";
        for (Plat plat : platsCommandes) {
            plats += " - " + plat.getNom() + " (" + plat.getPrix() + " €)\n";
        }

        return "Table n°" + numeroTable + "\n"
                + "Serveur : " + nomServeur + "\n"
                + plats
                + "Total : " + calculerTotal() + " €";
    }

    public int getNumeroTable() {
        return numeroTable;
    }

    public String getNomServeur() {
        return nomServeur;
    }

    public List<Plat> getPlatsCommandes() {
        return platsCommandes;
    }

    public void setNumeroTable(int numeroTable) {
        this.numeroTable = numeroTable;
    }

    public void setNomServeur(String nomServeur) {
        this.nomServeur = nomServeur;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Commande other = (Commande) obj;

        return this.numeroTable == other.numeroTable && this.nomServeur.equals(other.nomServeur);
    }

}
