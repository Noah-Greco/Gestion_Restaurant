package HEPL.Restaurant.Classe;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Classe abstraite : définit le squelette de l’authentification.
 */
public abstract class Authentication_Template {
    protected Properties usersProps;

    public Authentication_Template() {
        usersProps = new Properties();
        loadProperties();
    }

    /**
     * Template method : charge le fichier .properties puis demande la validation.
     */
    public final boolean authenticate(String login, String password) {
        if (usersProps == null || usersProps.isEmpty()) {
            System.err.println("Impossible de charger users.properties");
            return false;
        }
        return validateCredentials(login, password);
    }

    /**
     * Charge le fichier users.properties placé dans src/main/resources.
     */
    private void loadProperties() {
        try (InputStream in = getClass().getResourceAsStream("/users.properties")) {
            if (in == null) {
                throw new IOException("Le fichier users.properties est introuvable dans le classpath.");
            }
            usersProps.load(in);
        } catch (IOException e) {
            e.printStackTrace();
            usersProps = null;
        }
    }

    /**
     * Méthode abstraite à implémenter dans la sous-classe :
     * - vérifier que login existe dans usersProps
     * - comparer le mot de passe
     */
    protected abstract boolean validateCredentials(String login, String password);
}
