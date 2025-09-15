package HEPL.Restaurant.Vue;

import javax.swing.*;

public class DialogAjouterClient extends JDialog {
    private JTextField champPrenom;
    private JTextField champNom;

    private JTextField champNbPersonnes;

    public DialogAjouterClient(JFrame parent) {
        super(parent, "Ajouter un client", true);
        setSize(300, 200);
        setLocationRelativeTo(parent);

        champPrenom = new JTextField(15);
        champNom = new JTextField(15);
        champNbPersonnes = new JTextField(5);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Prénom :"));
        panel.add(champPrenom);
        panel.add(new JLabel("Nom :"));
        panel.add(champNom);
        panel.add(new JLabel("Nombre de personnes :"));
        panel.add(champNbPersonnes);

        JButton valider = new JButton("Valider");
        valider.addActionListener(e -> dispose());

        panel.add(valider);
        add(panel);
    }

    public String getPrenom() {
        return champPrenom.getText();
    }

    public String getNom() {
        return champNom.getText();
    }

    public int getNbPersonnes() {
        return Integer.parseInt(champNbPersonnes.getText());
    }

    public static void main(String[] args) {
        DialogAjouterClient d = new DialogAjouterClient(null);
        d.setVisible(true);

        System.out.println("Prénom : " + d.getPrenom());
        System.out.println("Nom : " + d.getNom());
        System.out.println("Nb personnes : " + d.getNbPersonnes());
    }
}