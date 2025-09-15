package HEPL.Restaurant.Vue;

import HEPL.Restaurant.Classe.Menu;
import HEPL.Restaurant.Classe.PlatMenu;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;
import javax.imageio.ImageIO;

/**
 * Dialog pour afficher le menu à partir de la classe Menu.
 * - À gauche : liste des noms de plats (JList)
 * - À droite (en haut) : composition du plat sélectionné (JTextArea)
 * - À droite (en dessous) : image du plat (JLabel avec ImageIcon)
 */
public class DialogVisualiserMenu extends JDialog {
    private JList<String> listePlats;
    private DefaultListModel<String> modelPlats;
    private JTextArea zoneComposition;
    private JLabel labelImage;
    private List<PlatMenu> listeObjetsPlats;

    public DialogVisualiserMenu(JFrame parent) {
        super(parent, "Visualiser le menu", true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComponents();
        chargerMenuDepuisClasse();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // 1. Panneau de gauche : JList des noms de plats
        modelPlats = new DefaultListModel<>();
        listePlats = new JList<>(modelPlats);
        listePlats.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPlats = new JScrollPane(listePlats);
        scrollPlats.setPreferredSize(new Dimension(150, 200));
        add(scrollPlats, BorderLayout.WEST);

        // 2. Panneau de droite : composition (haut) + image (bas)
        JPanel panelDroit = new JPanel(new BorderLayout(5, 5));

        // 2.1. Zone texte pour la composition
        zoneComposition = new JTextArea();
        zoneComposition.setEditable(false);
        zoneComposition.setLineWrap(true);
        zoneComposition.setWrapStyleWord(true);
        JScrollPane scrollComp = new JScrollPane(zoneComposition);
        scrollComp.setPreferredSize(new Dimension(300, 100));
        panelDroit.add(scrollComp, BorderLayout.NORTH);

        // 2.2. Label pour l’image
        labelImage = new JLabel();
        labelImage.setHorizontalAlignment(JLabel.CENTER);
        labelImage.setPreferredSize(new Dimension(300, 200));
        panelDroit.add(labelImage, BorderLayout.CENTER);

        add(panelDroit, BorderLayout.CENTER);

        // 3. Quand on sélectionne un nom de plat, on affiche les details
        listePlats.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int idx = listePlats.getSelectedIndex();
                    if (idx >= 0 && idx < listeObjetsPlats.size()) {
                        afficherDétailsPlat(listeObjetsPlats.get(idx));
                    }
                }
            }
        });

        // 4. Bouton “Fermer”
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(e -> dispose());
        panelBas.add(btnFermer);
        add(panelBas, BorderLayout.SOUTH);
    }

    /**
     * Charge la liste des plats depuis la classe Menu,
     * remplit la JList avec leurs noms, et sélectionne le premier si disponible.
     */
    private void chargerMenuDepuisClasse() {
        // Récupérer la liste PlatMenu depuis Menu.getPlats()
        listeObjetsPlats = Menu.getPlats();

        // Remplir la JList uniquement avec les noms
        for (PlatMenu p : listeObjetsPlats) {
            modelPlats.addElement(p.getNom());
        }

        // Sélection automatique du premier élément
        if (!listeObjetsPlats.isEmpty()) {
            listePlats.setSelectedIndex(0);
        }
    }

    /**
     * Affiche la composition et l'image pour le PlatMenu donné.
     */
    private void afficherDétailsPlat(PlatMenu plat) {
        // 1. Composition
        zoneComposition.setText(plat.getComposition());

        // 2. Image
        String cheminImage = plat.getCheminImage();
        try {
            File fichier = new File(cheminImage);
            if (fichier.exists()) {
                BufferedImage img = ImageIO.read(fichier);
                if (img != null) {
                    Image scaled = img.getScaledInstance(300, 200, Image.SCALE_SMOOTH);
                    labelImage.setIcon(new ImageIcon(scaled));
                    labelImage.setText("");
                } else {
                    labelImage.setIcon(null);
                    labelImage.setText("Image introuvable");
                }
            } else {
                labelImage.setIcon(null);
                labelImage.setText("Image introuvable");
            }
        } catch (Exception ex) {
            labelImage.setIcon(null);
            labelImage.setText("Erreur chargement image");
        }
    }
}
