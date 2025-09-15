package HEPL.Restaurant.Classe;

public class Authentication_Utilisateur extends Authentication_Template {

    @Override
    protected boolean validateCredentials(String login, String password) {
        // Récupère la valeur stockée pour ce login (si elle existe)
        String storedPwd = usersProps.getProperty(login);
        if (storedPwd == null) {
            return false; // login inconnu
        }
        // Compare mot de passe stocké et mot de passe passé en paramètre
        return storedPwd.equals(password);
    }
}
