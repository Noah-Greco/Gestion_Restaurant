package HEPL.Restaurant.Classe;

import java.util.HashMap;
import java.util.Map;

public class Authentication_Admin {
    private static final Map<String, String> utilisateurs = new HashMap<>();

    static {
         //exemples d'utilisateurs
        utilisateurs.put("admin", "1234"); //permet d'ajouter une entrée dans la map : clé(on connais), valeur(on cherche)
        utilisateurs.put("serveur1", "azerty");
        utilisateurs.put("chef", "cuisine");
    }

    public static boolean verifierUtilisateur(String login, String motDePasse) {
        return utilisateurs.containsKey(login) && utilisateurs.get(login).equals(motDePasse);
        //est -ce que le user existe?                      recup le mdp
    }
}
