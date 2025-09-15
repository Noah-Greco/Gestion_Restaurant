package HEPL.Restaurant.Classe;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.time.Duration;


public class Client implements Identifiable {
    private String id;
    private String prenom;
    private String nomDeFamille;
    private int nombrePersonnes;
    private LocalDateTime dateArrivee;

    public Client(String prenom, String nomDeFamille, int nombrePersonnes) {
        this.id = UUID.randomUUID().toString();
        this.prenom = prenom;
        this.nomDeFamille = nomDeFamille;
        this.nombrePersonnes = nombrePersonnes;
        this.dateArrivee = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNomDeFamille() {
        return nomDeFamille;
    }

    public int getNombrePersonnes() {
        return nombrePersonnes;
    }

    public LocalDateTime getDateArrivee() {
        return dateArrivee;
    }

    public String getDureeOccupation() {
        Duration duree = Duration.between(dateArrivee, LocalDateTime.now());
        long heures = duree.toHours(); //Convertis une durée en heure
        long minutes = duree.toMinutes() % 60;

        return (heures > 0 ? heures + "h " : "") + minutes + "min";
    }


    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNomDeFamille(String nomDeFamille) {
        this.nomDeFamille = nomDeFamille;
    }

    public void setNombrePersonnes(int nombrePersonnes) {
        this.nombrePersonnes = nombrePersonnes;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");//faire un affichage perso
        return "Client : " + prenom + " " + nomDeFamille + "\n"
                + "Nombre de personnes : " + nombrePersonnes + "\n"
                + "Arrivé le : " + dateArrivee.format(formatter) + "\n"
                + "Temps depuis l’arrivée : " + getDureeOccupation();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;//Comparé les 2 types des objets

        Client other = (Client) obj; //Caster en client car equals prends obj de base

        return this.id != null && this.id.equals(other.id);//retourne faux si un est NULL sinon il comparera
    }

}


