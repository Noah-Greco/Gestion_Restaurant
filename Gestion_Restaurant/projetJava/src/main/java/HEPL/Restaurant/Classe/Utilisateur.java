package HEPL.Restaurant.Classe;

import java.time.LocalDate;
import java.util.UUID;

public class Utilisateur implements Identifiable{
    private String id;
    private String nomUser;
    private String motDePasse;
    private boolean admin;
    private LocalDate dateDeCreation;

    public Utilisateur(String nomUser, String motDePasse, boolean admin) {
        this.id = UUID.randomUUID().toString();
        this.nomUser = nomUser;
        this.motDePasse = motDePasse;
        this.admin = admin;
        this.dateDeCreation = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public String getNomUser() {
        return nomUser;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public boolean isAdmin() {
        return admin;
    }

    public LocalDate getDateDeCreation() {
        return dateDeCreation;
    }

    public void setNomUser(String nomUser) {
        this.nomUser = nomUser;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    @Override
    public String toString() {
        return "Nom d'utilisateur : " + nomUser + "\n"
                + "Rôle : " + (admin ? "Administrateur" : "Utilisateur standard") + "\n"
                + "Créé le : " + dateDeCreation;
    }


    public void changerMotDePasse(String ancienMotDePasse, String nouveauMotDePasse) {
        if (this.motDePasse.equals(ancienMotDePasse))
        {
            this.motDePasse = nouveauMotDePasse;
            System.out.println("Mot de passe mis à jour avec succès.");
        } else {
            System.out.println("Ancien mot de passe incorrect. Modification refusée.");
        }
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Utilisateur other = (Utilisateur) obj;
        return this.id != null && this.id.equals(other.id);
    }
}
