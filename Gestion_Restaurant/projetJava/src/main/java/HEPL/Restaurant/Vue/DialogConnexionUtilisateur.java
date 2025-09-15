package HEPL.Restaurant.Vue;

import HEPL.Restaurant.Classe.Authentication_Utilisateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Dialog de connexion mis à jour pour inclure un bouton “S’inscrire”.
 */
public class DialogConnexionUtilisateur extends JDialog {
    private JTextField champNomUtilisateur;
    private JPasswordField champMotDePasse;
    private boolean connecte = false;

    public DialogConnexionUtilisateur(JFrame parent) {
        super(parent, "Connexion utilisateur", true);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        initComponents(parent);
    }

    private void initComponents(JFrame parent) {
        setSize(340, 200);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        // Panneau central : login & mot de passe
        JPanel panelCentre = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelCentre.add(new JLabel("Nom d’utilisateur :"), gbc);
        gbc.gridx = 1;
        champNomUtilisateur = new JTextField(15);
        panelCentre.add(champNomUtilisateur, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelCentre.add(new JLabel("Mot de passe :"), gbc);
        gbc.gridx = 1;
        champMotDePasse = new JPasswordField(15);
        panelCentre.add(champMotDePasse, gbc);

        add(panelCentre, BorderLayout.CENTER);

        // Panneau bas : S’inscrire / Annuler / Se connecter
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnInscrire = new JButton("S’inscrire");
        JButton btnAnnuler = new JButton("Annuler");
        JButton btnValider = new JButton("Se connecter");

        panelBas.add(btnInscrire);
        panelBas.add(btnAnnuler);
        panelBas.add(btnValider);
        add(panelBas, BorderLayout.SOUTH);

        // Action “Se connecter”
        btnValider.addActionListener(e -> {
            String login = champNomUtilisateur.getText().trim();
            String password = new String(champMotDePasse.getPassword());

            Authentication_Utilisateur auth = new Authentication_Utilisateur();
            if (auth.authenticate(login, password)) {
                connecte = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Nom d’utilisateur ou mot de passe incorrect",
                        "Erreur d’authentification",
                        JOptionPane.ERROR_MESSAGE
                );
                champMotDePasse.setText("");
                champNomUtilisateur.requestFocus();
                connecte = false;
            }
        });

        // Action “Annuler”
        btnAnnuler.addActionListener(e -> {
            connecte = false;
            dispose();
        });

        // Action “S’inscrire” : ouvre le dialog d’inscription
        btnInscrire.addActionListener(e -> {
            DialogInscriptionUtilisateur dialogInscr =
                    new DialogInscriptionUtilisateur((JFrame) this.getParent());
            dialogInscr.setVisible(true);
            if (dialogInscr.isInscrit()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Inscription réussie. Veuillez vous connecter.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE
                );
                // Facultatif : préremplir automatiquement le login
                // champNomUtilisateur.setText(dialogInscr.getChampLogin());
            }
        });

        // Empêcher fermeture via la croix “X”
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                connecte = false;
                dispose();
            }
        });

        // Touche “Entrée” pour “Se connecter”
        getRootPane().setDefaultButton(btnValider);
    }

    public boolean estConnecte() {
        return connecte;
    }

    public String getNomUtilisateur() {
        return champNomUtilisateur.getText().trim();
    }

    public String getMotDePasse() {
        return new String(champMotDePasse.getPassword());
    }
}
