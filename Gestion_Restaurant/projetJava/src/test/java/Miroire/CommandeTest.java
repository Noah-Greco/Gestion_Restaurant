package Miroire;

import HEPL.Restaurant.Classe.Commande;
import HEPL.Restaurant.Classe.Plat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CommandeTest {

    private Commande commande;
    private Plat plat1;
    private Plat plat2;

    @BeforeEach
    void setUp() {
        commande = new Commande(5, "Julie");
        plat1 = new Plat("Burger", 10.0f, "Plat");
        plat2 = new Plat("Tiramisu", 5.5f, "Dessert");
    }

    @Test
    void ajouterPlat() {
        commande.ajouterPlat(plat1);
        assertEquals(1, commande.getPlatsCommandes().size());
        assertEquals(plat1, commande.getPlatsCommandes().get(0));
    }

    @Test
    void calculerTotal() {
        commande.ajouterPlat(plat1);
        commande.ajouterPlat(plat2);
        assertEquals(15.5f, commande.calculerTotal());
    }

    @Test
    void testToString() {
        commande.ajouterPlat(plat1);
        String texte = commande.toString();
        assertTrue(texte.contains("Burger"));
        assertTrue(texte.contains("Julie"));
        assertTrue(texte.contains("Total"));
    }

    @Test
    void getNumeroTable() {
        assertEquals(5, commande.getNumeroTable());
    }

    @Test
    void getNomServeur() {
        assertEquals("Julie", commande.getNomServeur());
    }

    @Test
    void getPlatsCommandes() {
        commande.ajouterPlat(plat1);
        List<Plat> plats = commande.getPlatsCommandes();
        assertNotNull(plats);
        assertEquals(1, plats.size());
    }

    @Test
    void setNumeroTable() {
        commande.setNumeroTable(10);
        assertEquals(10, commande.getNumeroTable());
    }

    @Test
    void setNomServeur() {
        commande.setNomServeur("Lucas");
        assertEquals("Lucas", commande.getNomServeur());
    }

    @Test
    void testEquals() {
        Commande copie = commande;
        assertEquals(commande, copie); // Même référence

        Commande differente = new Commande(10, "Luc");
        assertNotEquals(commande, differente); // Différents contenu = non égaux
    }
}
