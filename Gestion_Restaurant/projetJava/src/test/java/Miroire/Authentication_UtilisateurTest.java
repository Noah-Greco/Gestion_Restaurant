package Miroire;

import HEPL.Restaurant.Classe.Authentication_Utilisateur;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Authentication_UtilisateurTest {

    @Test
    void testConnexionValide() {
        Authentication_Utilisateur auth = new Authentication_Utilisateur();
        assertTrue(auth.seConnecter("admin", "1234"));
    }

    @Test
    void testConnexionMauvaisMotDePasse() {
        Authentication_Utilisateur auth = new Authentication_Utilisateur();
        assertFalse(auth.seConnecter("admin", "mauvais"));
    }

    @Test
    void testConnexionLoginVide() {
        Authentication_Utilisateur auth = new Authentication_Utilisateur();
        assertFalse(auth.seConnecter("", "1234"));
    }

    @Test
    void testConnexionUtilisateurInexistant() {
        Authentication_Utilisateur auth = new Authentication_Utilisateur();
        assertFalse(auth.seConnecter("utilisateurInexistant", "mdp"));
    }
}
