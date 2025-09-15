package HEPL.Restaurant.Classe;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une table du restaurant :
 * - un numéro (1 à 10),
 * - un état (occupée ou libre),
 * - le nom de l'utilisateur qui a réservé,
 * - le nombre de personnes pour cette réservation,
 * - la liste des articles (nom + quantité) commandés par cette table.
 */
public class TableReservation {
    private final int numero;
    private boolean occupee;
    private String occupant;    // nom d’utilisateur qui a réservé
    private int nbPersonnes;
    private final List<String> commandes;
    // on stockera chaque article sous la forme "NomDuPlat xQuantité",
    // exactement comme on l’affiche dans la console.

    public TableReservation(int numero) {
        this.numero = numero;
        this.occupee = false;
        this.occupant = "";
        this.nbPersonnes = 0;
        this.commandes = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public boolean isOccupee() {
        return occupee;
    }

    public String getOccupant() {
        return occupant;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }

    /**
     * Retourne la liste (non modifiable directement) des lignes de commande
     * (chaque élément est un String "NomPlat xQuantité").
     */
    public List<String> getCommandes() {
        return new ArrayList<>(commandes);
    }

    /**
     * Réserve cette table pour un utilisateur donné, avec un nombre de personnes.
     * Efface la liste des commandes existantes (une nouvelle réservation = nouvelle table vide).
     * Retourne true si la table était libre et est désormais réservée ; false sinon.
     */
    public boolean reserver(String utilisateur, int nbPersonnes) {
        if (occupee) {
            return false; // Déjà occupée
        }
        this.occupee = true;
        this.occupant = utilisateur;
        this.nbPersonnes = nbPersonnes;
        this.commandes.clear(); // on vide toute commande précédente
        return true;
    }

    /**
     * Ajoute une ligne de commande pour cette table, sous la forme "NomPlat xQuantité".
     * L’appelant devra s’assurer que la table est bien occupée.
     */
    public void ajouterCommande(String ligneCommande) {
        if (occupee) {
            commandes.add(ligneCommande);
        }
    }

    /**
     * Libère la table (rend la table libre).
     * Efface occupant, nbPersonnes et la liste des commandes.
     * Retourne true si elle était occupée et l’a libérée ; false sinon.
     */
    public boolean liberer() {
        if (!occupee) {
            return false; // Déjà libre
        }
        this.occupee = false;
        this.occupant = "";
        this.nbPersonnes = 0;
        this.commandes.clear();
        return true;
    }

    @Override
    public String toString() {
        if (occupee) {
            return "Table " + numero + " – OCCUPÉE (" + occupant + ", " + nbPersonnes + " pers.)";
        } else {
            return "Table " + numero + " – Libre";
        }
    }
}
