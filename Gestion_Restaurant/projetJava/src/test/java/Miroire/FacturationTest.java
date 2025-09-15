package Miroire;

import HEPL.Restaurant.Classe.Facturation;
import HEPL.Restaurant.Classe.Client;
import HEPL.Restaurant.Classe.Commande;
import HEPL.Restaurant.Classe.Plat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FacturationTest {

    private Facturation facturation;
    private Client client;
    private Commande commande1;
    private Commande commande2;
    private Plat plat1;
    private Plat plat2;

    @BeforeEach
    void setUp() {
        client = new Client("Emma", "Lemoine", 2);
        facturation = new Facturation(client);

        commande1 = new Commande(3, "Sophie");
        commande2 = new Commande(3, "Sophie");

        plat1 = new Plat("Pâtes", 12.0f, "Plat");
        plat2 = new Plat("Tarte", 6.0f, "Dessert");
    }

    @Test
    void ajouterCommande() {
        facturation.ajouterCommande(commande1);
        assertEquals(1, facturation.getCommandes().size());
        assertEquals(commande1, facturation.getCommandes().get(0));
    }

    @Test
    void calculerTotal() {
        commande1.ajouterPlat(plat1);
        commande2.ajouterPlat(plat2);

        facturation.ajouterCommande(commande1);
        facturation.ajouterCommande(commande2);

        assertEquals(18.0f, facturation.calculerTotal());
    }

    @Test
    void marquerCommePayee() {
        assertFalse(facturation.estPayee());
        facturation.marquerCommePayee();
        assertTrue(facturation.estPayee());
    }

    @Test
    void estPayee() {
        assertFalse(facturation.estPayee());
    }

    @Test
    void testToString() {
        facturation.ajouterCommande(commande1);
        commande1.ajouterPlat(plat1);
        String texte = facturation.toString();

        assertTrue(texte.contains("Facture"));
        assertTrue(texte.contains("Emma"));
        assertTrue(texte.contains("Pâtes"));
    }

    @Test
    void testEquals() {
        Facturation autreFacture = new Facturation(client);
        assertNotEquals(facturation, autreFacture);
        assertEquals(facturation, facturation);
    }
}
