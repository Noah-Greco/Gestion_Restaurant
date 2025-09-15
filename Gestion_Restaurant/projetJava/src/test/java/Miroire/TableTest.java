package Miroire;

import HEPL.Restaurant.Classe.Table;
import HEPL.Restaurant.Classe.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TableTest {

    private Table table;
    private Client client;

    @BeforeEach
    void setUp() {
        table = new Table(1, 4, "libre");
        client = new Client("Marie", "Dupuis", 2);
    }

    @Test
    void getNumero() {
        assertEquals(1, table.getNumero());
    }

    @Test
    void getCapacite() {
        assertEquals(4, table.getCapacite());
    }

    @Test
    void getStatus() {
        assertEquals("libre", table.getStatus());
    }

    @Test
    void getDerniereModification() {
        assertNotNull(table.getDerniereModification());
        assertTrue(table.getDerniereModification() instanceof LocalDateTime);
    }

    @Test
    void getClientOccupe() {
        assertNull(table.getClientOccupe());
        table.occuper(client);
        assertEquals(client, table.getClientOccupe());
    }

    @Test
    void setNumero() {
        table.setNumero(5);
        assertEquals(5, table.getNumero());
    }

    @Test
    void setCapacite() {
        table.setCapacite(6);
        assertEquals(6, table.getCapacite());
    }

    @Test
    void setStatus() {
        table.setStatus("occupée");
        assertEquals("occupée", table.getStatus());
    }

    @Test
    void occuper() {
        table.occuper(client);
        assertEquals("occupée", table.getStatus());
        assertEquals(client, table.getClientOccupe());
    }

    @Test
    void liberer() {
        table.occuper(client);
        table.liberer();
        assertEquals("libre", table.getStatus());
        assertNull(table.getClientOccupe());
    }

    @Test
    void reserver() {
        table.reserver();
        assertEquals("réservée", table.getStatus());
        assertNull(table.getClientOccupe());
    }

    @Test
    void estLibre() {
        assertTrue(table.estLibre());
        table.occuper(client);
        assertFalse(table.estLibre());
    }

    @Test
    void testToString() {
        table.occuper(client);
        String result = table.toString();
        assertTrue(result.contains("Table n°1"));
        assertTrue(result.contains("Capacité : 4"));
        assertTrue(result.contains("Marie"));
        assertTrue(result.contains("Dupuis"));
    }

    @Test
    void testEquals() {
        Table t2 = new Table(2, 4, "libre");
        Table t3 = new Table(1, 6, "occupée");
        assertNotEquals(table, t2); // numéros différents
        assertEquals(table, table); // même instance
        assertEquals(table.getNumero(), t3.getNumero()); // même numéro (selon ta logique d'égalité)
    }
}
