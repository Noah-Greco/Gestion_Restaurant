package HEPL.Restaurant.Vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Properties;

/**
 * Dialog dédié à la création d’un nouveau compte utilisateur.
 * Enregistre le login/mot de passe dans users.properties.
 */
public class DialogInscriptionUtilisateur extends JDialog {
    // Chemin relatif depuis la racine du projet vers users.properties
    private static final String USERS_FILE_PATH = "src/main/resources/users.properties";

    private JTextField champLogin;
    private JPasswordField champPassword;
    private JPasswordField champConfirmPassword;
    private boolean inscrit = false; // passe à true si inscription réussie

    public DialogInscriptionUtilisateur(JFrame parent) {
        super(parent, "Créer un nouveau compte", true);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComponents(parent);
    }

    private void initComponents(JFrame parent) {
        setSize(360, 240);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        // 1. Panneau central : champs login / mot de passe / confirmation
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label + champ Login
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Nom d’utilisateur :"), gbc);
        gbc.gridx = 1;
        champLogin = new JTextField(15);
        panel.add(champLogin, gbc);

        // Label + champ Mot de passe
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Mot de passe :"), gbc);
        gbc.gridx = 1;
        champPassword = new JPasswordField(15);
        panel.add(champPassword, gbc);

        // Label + champ Confirmation mot de passe
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Confirmer mot de passe :"), gbc);
        gbc.gridx = 1;
        champConfirmPassword = new JPasswordField(15);
        panel.add(champConfirmPassword, gbc);

        add(panel, BorderLayout.CENTER);

        // 2. Panneau bas : boutons “Annuler” et “S’inscrire”
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAnnuler = new JButton("Annuler");
        JButton btnInscrire = new JButton("S’inscrire");
        panelBas.add(btnAnnuler);
        panelBas.add(btnInscrire);
        add(panelBas, BorderLayout.SOUTH);

        // Action du bouton “S’inscrire”
        btnInscrire.addActionListener(e -> {
            String login = champLogin.getText().trim();
            String pwd = new String(champPassword.getPassword());
            String pwdConfirm = new String(champConfirmPassword.getPassword());

            // 1. Tous les champs doivent être remplis
            if (login.isEmpty() || pwd.isEmpty() || pwdConfirm.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Tous les champs doivent être remplis.",
                        "Champs manquants",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // 2. Vérifier que mot de passe et confirmation correspondent
            if (!pwd.equals(pwdConfirm)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Le mot de passe et la confirmation ne correspondent pas.",
                        "Erreur de confirmation",
                        JOptionPane.ERROR_MESSAGE
                );
                champPassword.setText("");
                champConfirmPassword.setText("");
                champPassword.requestFocus();
                return;
            }

            // 3. Charger users.properties et vérifier si le login existe déjà
            Properties props = new Properties();
            File file = new File(USERS_FILE_PATH);
            try (InputStream in = new FileInputStream(file)) {
                props.load(in);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Impossible de charger le fichier users.properties.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (props.containsKey(login)) {
                // Le login existe déjà
                JOptionPane.showMessageDialog(
                        this,
                        "Ce nom d’utilisateur existe déjà. Veuillez en choisir un autre.",
                        "Nom déjà utilisé",
                        JOptionPane.WARNING_MESSAGE
                );
                champLogin.setText("");
                champPassword.setText("");
                champConfirmPassword.setText("");
                champLogin.requestFocus();
                return;
            }

            // 4. Ajouter la nouvelle entrée et sauvegarder dans le fichier
            props.setProperty(login, pwd);
            try (OutputStream out = new FileOutputStream(file)) {
                props.store(out, "Ajout d'un nouvel utilisateur");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Impossible d’écrire dans le fichier users.properties.",
                        "Erreur d’écriture",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Inscription réussie
            JOptionPane.showMessageDialog(
                    this,
                    "Compte créé avec succès. Vous pouvez maintenant vous connecter.",
                    "Inscription réussie",
                    JOptionPane.INFORMATION_MESSAGE
            );
            inscrit = true;
            dispose();
        });

        // Action du bouton “Annuler”
        btnAnnuler.addActionListener(e -> {
            inscrit = false;
            dispose();
        });

        // Touche “Entrée” équivalente à “S’inscrire”
        getRootPane().setDefaultButton(btnInscrire);

        // Touche Échap pour annuler
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    inscrit = false;
                    dispose();
                }
            }
        });
    }

    /**
     * @return true si l’inscription s’est bien passée
     */
    public boolean isInscrit() {
        return inscrit;
    }
}
