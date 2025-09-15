package HEPL.Restaurant.Classe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlatTest {

    private Plat plat;
    private Ingredient i1;
    private Ingredient i2;

    @BeforeEach
    void setUp() {
        plat = new Plat("Pizza", 12.5f, "Plat principal");
        i1 = new Ingredient("Tomate", true);
        i2 = new Ingredient("Fromage", true);
    }

    @Test
    void ajouterIngredient() {
        plat.ajouterIngredient(i1);
        assertEquals(1, plat.getIngredients().size());
        assertEquals(i1, plat.getIngredients().get(0));
    }

    @Test
    void ajouterIngredients() {
        List<Ingredient> liste = new ArrayList<>();
        liste.add(i1);
        liste.add(i2);
        plat.ajouterIngredients(liste);

        assertEquals(2, plat.getIngredients().size());
        assertTrue(plat.getIngredients().contains(i1));
        assertTrue(plat.getIngredients().contains(i2));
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
        assertNotNull(plat.getDateAjout());
    }

    @Test
    void getIngredients() {
        plat.ajouterIngredient(i1);
        List<Ingredient> ingredients = plat.getIngredients();
        assertEquals(1, ingredients.size());
        assertEquals("Tomate", ingredients.get(0).getNom());
    }

    @Test
    void setNom() {
        plat.setNom("Burger");
        assertEquals("Burger", plat.getNom());
    }

    @Test
    void setPrix() {
        plat.setPrix(15.0f);
        assertEquals(15.0f, plat.getPrix());
    }

    @Test
    void setCategorie() {
        plat.setCategorie("Snack");
        assertEquals("Snack", plat.getCategorie());
    }

    @Test
    void setDisponible() {
        plat.setDisponible(false);
        assertFalse(plat.isDisponible());
    }

    @Test
    void testToString() {
        plat.ajouterIngredient(i1);
        String result = plat.toString();
        assertTrue(result.contains("Pizza"));
        assertTrue(result.contains("Plat principal"));
        assertTrue(result.contains("Tomate"));
    }

    @Test
    void testEquals() {
        Plat autrePlat = new Plat("Pizza", 12.5f, "Plat principal");
        assertNotEquals(plat, autrePlat);
        assertEquals(plat, plat);
    }
}
