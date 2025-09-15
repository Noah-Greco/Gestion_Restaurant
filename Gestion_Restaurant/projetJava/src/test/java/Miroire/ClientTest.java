package Miroire;

import HEPL.Restaurant.Classe.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    private Client client;

    @BeforeEach
    void setUp() {
        client = new Client("Alice", "Dupont", 3);
    }

    @Test
    void getId() {
        assertNotNull(client.getId());
    } //vérifie que ce soit pas nul

    @Test
    void getPrenom() {
        assertEquals("Alice", client.getPrenom());
    } //vérifie que ce soit egal

    @Test
    void getNomDeFamille() {
        assertEquals("Dupont", client.getNomDeFamille());
    }

    @Test
    void getNombrePersonnes() {
        assertEquals(3, client.getNombrePersonnes());
    }

    @Test
    void getDateArrivee() {
        assertNotNull(client.getDateArrivee());
    }

    @Test
    void getDureeOccupation() {
        String duree = client.getDureeOccupation();
        assertNotNull(duree);
        assertFalse(duree.isEmpty());
    }

    @Test
    void setPrenom() {
        client.setPrenom("Léo");
        assertEquals("Léo", client.getPrenom());
    }

    @Test
    void setNomDeFamille() {
        client.setNomDeFamille("Martin");
        assertEquals("Martin", client.getNomDeFamille());
    }

    @Test
    void setNombrePersonnes() {
        client.setNombrePersonnes(5);
        assertEquals(5, client.getNombrePersonnes());
    }

    @Test
    void testToString() {
        String result = client.toString();
        assertTrue(result.contains("Alice"));
        assertTrue(result.contains("Dupont"));
        assertTrue(result.contains("Nombre de personnes"));
        assertTrue(result.contains("Arrivé le"));
    }

    @Test
    void testEquals() {
        Client same = client;
        Client different = new Client("Alice", "Dupont", 3);
        assertEquals(client, same);
        assertNotEquals(client, different);
    }
}
