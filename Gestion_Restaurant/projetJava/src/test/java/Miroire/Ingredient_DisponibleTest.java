package Miroire;

import HEPL.Restaurant.Classe.Ingredient;
import HEPL.Restaurant.Classe.Ingredient_Disponible;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Ingredient_DisponibleTest {

    private Ingredient_Disponible stock;

    @BeforeEach
    void setUp() {
        stock = new Ingredient_Disponible();
    }

    @Test
    void testListeInitialisee() {
        List<Ingredient> liste = stock.getListe();

        assertNotNull(liste);
        assertEquals(5, liste.size());

        assertEquals("Tomate", liste.get(0).getNom());
        assertEquals("Salade", liste.get(1).getNom());
    }

    @Test
    void testDisponibiliteTousDisponibles() {
        for (Ingredient i : stock.getListe()) {
            assertTrue(i.isDisponible());
        }
    }

    @Test
    void testToStringContenu() {
        String texte = stock.toString();
        assertTrue(texte.contains("Liste des ingrédients disponibles"));
        assertTrue(texte.contains("Tomate"));
        assertTrue(texte.contains("Fromage"));
    }
}
