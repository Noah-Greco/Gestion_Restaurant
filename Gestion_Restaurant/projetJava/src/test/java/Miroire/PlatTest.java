package Miroire;

import HEPL.Restaurant.Classe.Ingredient;
import HEPL.Restaurant.Classe.Plat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlatTest {

    private Plat plat;

    @BeforeEach
    void setUp() {
        plat = new Plat("Pizza", 12.5f, "Plat principal");
    }

    @Test
    void getId() {
        assertNotNull(plat.getId());
    }

    @Test
    void getNom() {
        assertEquals("Pizza", plat.getNom());
    }

    @Test
    void getPrix() {
        assertEquals(12.5f, plat.getPrix());
    }

    @Test
    void getCategorie() {
        assertEquals("Plat principal", plat.getCategorie());
    }

    @Test
    void isDisponible() {
        assertTrue(plat.isDisponible());
    }

    @Test
    void getDateAjout() {
        assertEquals(LocalDate.now(), plat.getDateAjout());
    }

    @Test
    void setNom() {
        plat.setNom("Burger");
        assertEquals("Burger", plat.getNom());
    }

    @Test
    void setPrix() {
        plat.setPrix(9.99f);
        assertEquals(9.99f, plat.getPrix());
    }

    @Test
    void setCategorie() {
        plat.setCategorie("Entrée");
        assertEquals("Entrée", plat.getCategorie());
    }

    @Test
    void setDisponible() {
        plat.setDisponible(false);
        assertFalse(plat.isDisponible());
    }

    @Test
    void ajouterIngredient() {
        Ingredient ingr = new Ingredient("Tomate", true);
        plat.ajouterIngredient(ingr);
        assertEquals(1, plat.getIngredients().size());
        assertEquals("Tomate", plat.getIngredients().getFirst().getNom());
    }

    @Test
    void ajouterIngredients() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Fromage", true));
        ingredients.add(new Ingredient("Jambon", true));
        plat.ajouterIngredients(ingredients);
        assertEquals(2, plat.getIngredients().size());
    }

    @Test
    void getIngredients() {
        assertNotNull(plat.getIngredients());
        assertEquals(0, plat.getIngredients().size());
    }

    @Test
    void testToString() {
        String texte = plat.toString();
        assertTrue(texte.contains("Plat : Pizza"));
        assertTrue(texte.contains("Catégorie : Plat principal"));
    }

    @Test
    void testEquals() {
        Plat autre = new Plat("Pizza", 12.5f, "Plat principal");
        assertNotEquals(plat, autre); // id différents
        Plat nouveau = new Plat("Pizza", 12.5f, "Plat principal");
        assertNotEquals(plat, nouveau); // IDs différents

        Plat copie = plat; // Même objet
        assertEquals(plat, copie); // Vraie égalité
    }
}
