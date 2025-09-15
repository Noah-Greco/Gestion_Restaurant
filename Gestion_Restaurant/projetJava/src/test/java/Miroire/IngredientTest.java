package Miroire;

import HEPL.Restaurant.Classe.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {

    private Ingredient ingredient;

    @BeforeEach
    void setUp() {
        ingredient = new Ingredient("Tomate", true);
    }

    @Test
    void testGetNom() {
        assertEquals("Tomate", ingredient.getNom());
    }

    @Test
    void testIsDisponible() {
        assertTrue(ingredient.isDisponible());
    }

    @Test
    void testSetNom() {
        ingredient.setNom("Salade");
        assertEquals("Salade", ingredient.getNom());
    }

    @Test
    void testSetDisponible() {
        ingredient.setDisponible(false);
        assertFalse(ingredient.isDisponible());
    }

    @Test
    void testToString() {
        String result = ingredient.toString();
        assertTrue(result.contains("Ingrédient"));
        assertTrue(result.contains("Tomate"));
        assertTrue(result.contains("Disponible"));
    }

    @Test
    void testEquals() {
        Ingredient same = new Ingredient("Tomate", false);
        Ingredient different = new Ingredient("Oignon", true);

        assertEquals(ingredient, same);
        assertNotEquals(ingredient, different);
    }
}
