package HEPL.Restaurant.Vue;

import javax.swing.*;

public class DialogAjouterCommande extends JDialog {
    private JTextField champNumeroTable;
    private JTextField champNomServeur;
    private boolean valide = false;

    public DialogAjouterCommande(JFrame parent) {
        super(parent, "Ajouter une commande", true);
        setSize(300, 180);
        setLocationRelativeTo(parent);

        champNumeroTable = new JTextField(5);
        champNomServeur = new JTextField(15);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Numéro de table :"));
        panel.add(champNumeroTable);
        panel.add(new JLabel("Nom du serveur :"));
        panel.add(champNomServeur);

        JButton valider = new JButton("Valider");
        valider.addActionListener(e -> {
            valide = true;
            dispose();
        });

        panel.add(valider);
        add(panel);
    }

    public int getNumeroTable() {
        return Integer.parseInt(champNumeroTable.getText());
    }

    public String getNomServeur() {
        return champNomServeur.getText();
    }

    public boolean isValide() {
        return valide;
    }

    public static void main(String[] args) {
        DialogAjouterCommande d = new DialogAjouterCommande(null);
        d.setVisible(true);

        if (d.isValide()) {
            System.out.println("Table : " + d.getNumeroTable());
            System.out.println("Serveur : " + d.getNomServeur());
        } else {
            System.out.println("Ajout annulé.");
        }
    }
}