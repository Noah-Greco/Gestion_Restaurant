package HEPL.Restaurant.Classe;

import java.time.LocalDateTime;

public class Table {
    private int numero;
    private int capacite;
    private String status; // "libre", "occupée", "réservée"
    private LocalDateTime derniereModification;
    private Client clientOccupe;

    public Table(int numero, int capacite, String status) {
        this.numero = numero;
        this.capacite = capacite;
        setStatus(status);
        this.clientOccupe = null;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacite() {
        return capacite;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getDerniereModification() {
        return derniereModification;
    }

    public Client getClientOccupe() {
        return clientOccupe;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public void setStatus(String status) {
        if (status.equals("libre") || status.equals("occupée") || status.equals("réservée")) {
            this.status = status;
            this.derniereModification = LocalDateTime.now();
        } else {
            System.out.println("Statut invalide. Utilisez : 'libre', 'occupée' ou 'réservée'.");
        }
    }

    public void occuper(Client client) {
        setStatus("occupée");
        this.clientOccupe = client;
    }

    public void liberer() {
        setStatus("libre");
        this.clientOccupe = null;
    }

    public void reserver() {
        setStatus("réservée");
        this.clientOccupe = null;
    }

    public boolean estLibre() {
        return status.equals("libre");
    }

    @Override
    public String toString() {
        String info = "Table n°" + numero + " (Capacité : " + capacite + ")\n";
        info += "Statut : " + status + "\n";
        if (clientOccupe != null) {
            info += "Occupée par : " + clientOccupe.getPrenom() + " " + clientOccupe.getNomDeFamille() + "\n";
        }
        info += "Dernière modification : " + derniereModification;
        return info;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Table other = (Table) obj;

        return this.numero == other.numero;
    }

}
