package HEPL.Restaurant.Vue;

import javax.swing.*;

public class DialogAjouterPlat extends JDialog {
    private JTextField champNom;
    private JTextField champPrix;
    private JTextField champCategorie;

    public DialogAjouterPlat(JFrame parent) {
        super(parent, "Ajouter un plat", true);
        setSize(300, 200);
        setLocationRelativeTo(parent);

        champNom = new JTextField(15);
        champPrix = new JTextField(5);
        champCategorie = new JTextField(10);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Nom :"));
        panel.add(champNom);
        panel.add(new JLabel("Prix :"));
        panel.add(champPrix);
        panel.add(new JLabel("Catégorie :"));
        panel.add(champCategorie);

        JButton valider = new JButton("Valider");
        valider.addActionListener(e -> dispose());

        panel.add(valider);
        add(panel);
    }

    public String getNom() {
        return champNom.getText();
    }

    public float getPrix() {
        return Float.parseFloat(champPrix.getText());
    }

    public String getCategorie() {
        return champCategorie.getText();
    }

    public static void main(String[] args) {
        DialogAjouterPlat d = new DialogAjouterPlat(null);
        d.setVisible(true);

        System.out.println("Nom : " + d.getNom());
        System.out.println("Prix : " + d.getPrix());
        System.out.println("Catégorie : " + d.getCategorie());
    }
}
