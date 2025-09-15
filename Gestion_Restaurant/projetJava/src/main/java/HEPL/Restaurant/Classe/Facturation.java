package HEPL.Restaurant.Classe;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Facturation implements Facturable{
    private static int compteurFactures = 1;

    private String numeroFacture;
    private Client client;
    private List<Commande> commandes;
    private LocalDateTime dateEmission;
    private boolean payee;

    public Facturation(Client client) {
        this.numeroFacture = "F-" + compteurFactures++;
        this.client = client;
        this.commandes = new ArrayList<>();
        this.dateEmission = LocalDateTime.now();
        this.payee = false;
    }

    public void ajouterCommande(Commande commande) {
        commandes.add(commande);
    }

    public float calculerTotal() {
        float total = 0;
        for (Commande c : commandes) {
            total += c.calculerTotal();
        }
        return total;
    }

    public void marquerCommePayee() {
        this.payee = true;
    }

    public boolean estPayee() {
        return payee;
    }
    public List<Commande> getCommandes() {
        return commandes;
    }


    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String texte = "===== Facture " + numeroFacture + " =====\n";
        texte += "Client : " + client.getPrenom() + " " + client.getNomDeFamille() + "\n";
        texte += "Date : " + dateEmission.format(formatter) + "\n";
        texte += "Commandes :\n";

        for (Commande commande : commandes) {
            texte += "- Table " + commande.getNumeroTable() + " / Serveur : " + commande.getNomServeur() + "\n";
            for (Plat plat : commande.getPlatsCommandes()) {
                texte += "   > " + plat.getNom() + " : " + plat.getPrix() + " €\n";
            }
        }

        texte += "TOTAL À PAYER : " + calculerTotal() + " €\n";
        texte += "Statut : " + (payee ? "Payée" : "Non payée");

        return texte;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Facturation other = (Facturation) obj;

        return this.numeroFacture != null && this.numeroFacture.equals(other.numeroFacture);
    }

}
