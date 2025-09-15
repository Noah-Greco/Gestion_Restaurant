package Miroire;

import HEPL.Restaurant.Classe.Utilisateur;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UtilisateurTest {

    private Utilisateur utilisateur;

    @BeforeEach
    void setUp() {
        utilisateur = new Utilisateur("admin", "azerty", true);
    }

    @Test
    void getNomUser() {
        assertEquals("admin", utilisateur.getNomUser());
    }

    @Test
    void getMotDePasse() {
        assertEquals("azerty", utilisateur.getMotDePasse());
    }

    @Test
    void isAdmin() {
        assertTrue(utilisateur.isAdmin());
    }

    @Test
    void getDateDeCreation() {
        assertNotNull(utilisateur.getDateDeCreation());
        assertEquals(LocalDate.now(), utilisateur.getDateDeCreation());
    }

    @Test
    void setNomUser() {
        utilisateur.setNomUser("luc");
        assertEquals("luc", utilisateur.getNomUser());
    }

    @Test
    void setMotDePasse() {
        utilisateur.setMotDePasse("123456");
        assertEquals("123456", utilisateur.getMotDePasse());
    }

    @Test
    void setAdmin() {
        utilisateur.setAdmin(false);
        assertFalse(utilisateur.isAdmin());
    }

    @Test
    void changerMotDePasse() {
        utilisateur.changerMotDePasse("azerty", "nouveau");
        assertEquals("nouveau", utilisateur.getMotDePasse());

        utilisateur.changerMotDePasse("fauxmdp", "x");
        assertNotEquals("x", utilisateur.getMotDePasse()); // le mot de passe n'a pas changé
    }

    @Test
    void testToString() {
        String output = utilisateur.toString();
        assertTrue(output.contains("Nom d'utilisateur"));
        assertTrue(output.contains("Administrateur"));
    }

    @Test
    void testEquals() {
        Utilisateur autre = new Utilisateur("admin", "azerty", true);
        assertNotEquals(utilisateur, autre); // différents objets
        assertEquals(utilisateur, utilisateur); // même référence
    }
}
