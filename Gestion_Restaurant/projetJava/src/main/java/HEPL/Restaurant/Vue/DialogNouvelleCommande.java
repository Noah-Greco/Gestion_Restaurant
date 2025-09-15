package HEPL.Restaurant.Vue;

import HEPL.Restaurant.Classe.Menu;
import HEPL.Restaurant.Classe.PlatMenu;
import HEPL.Restaurant.Classe.TableReservation;
import HEPL.Restaurant.Classe.TablesManager;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog pour passer une nouvelle commande :
 * 1) Sélectionner la table réservée par l’utilisateur courant
 * 2) Choisir pour chaque plat la quantité désirée (0 = non commandé)
 * 3) Valider pour imprimer dans la console la commande et l’enregistrer
 *    dans l’objet TableReservation (ajout à la liste commandes).
 */
public class DialogNouvelleCommande extends JDialog {
    private final String utilisateurCourant;
    private JList<String> listeTablesUser;
    private DefaultListModel<String> modelTablesUser;

    private JTable tablePlatsQuantite;
    private PlatsQuantiteTableModel tableModel;

    private JButton btnValider;
    private JButton btnAnnuler;

    public DialogNouvelleCommande(JFrame parent, String utilisateurCourant) {
        super(parent, "Nouvelle Commande", true);
        this.utilisateurCourant = utilisateurCourant;
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComponents();
        chargerTablesPourUtilisateur();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // ==== Panel de sélection des tables de l'utilisateur ====
        JPanel panelTables = new JPanel(new BorderLayout(5, 5));
        panelTables.setBorder(BorderFactory.createTitledBorder("Votre table"));

        modelTablesUser = new DefaultListModel<>();
        listeTablesUser = new JList<>(modelTablesUser);
        listeTablesUser.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollTables = new JScrollPane(listeTablesUser);
        scrollTables.setPreferredSize(new Dimension(150, 100));
        panelTables.add(scrollTables, BorderLayout.CENTER);

        add(panelTables, BorderLayout.WEST);

        // ==== Panel de sélection des plats + quantités ====
        JPanel panelPlats = new JPanel(new BorderLayout(5, 5));
        panelPlats.setBorder(BorderFactory.createTitledBorder("Quantités par plat"));

        // 1) Créer le TableModel personnalisé
        tableModel = new PlatsQuantiteTableModel(Menu.getPlats());
        tablePlatsQuantite = new JTable(tableModel);
        tablePlatsQuantite.setFillsViewportHeight(true);
        tablePlatsQuantite.setRowHeight(20); // hauteur de ligne raisonnable
        // largeur des colonnes
        tablePlatsQuantite.getColumnModel().getColumn(0).setPreferredWidth(200);
        tablePlatsQuantite.getColumnModel().getColumn(1).setPreferredWidth(60);
        // utiliser SpinnerEditor pour la colonne Quantité
        tablePlatsQuantite.getColumnModel().getColumn(1).setCellEditor(new SpinnerEditor());

        JScrollPane scrollPlats = new JScrollPane(tablePlatsQuantite);
        scrollPlats.setPreferredSize(new Dimension(300, 200));
        panelPlats.add(scrollPlats, BorderLayout.CENTER);

        add(panelPlats, BorderLayout.CENTER);

        // ==== Panel des boutons Valider / Annuler ====
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnValider = new JButton("Valider");
        btnAnnuler = new JButton("Annuler");

        // Par défaut, Valider n’est actif que si une table est sélectionnée
        btnValider.setEnabled(false);

        panelBas.add(btnAnnuler);
        panelBas.add(btnValider);
        add(panelBas, BorderLayout.SOUTH);

        // ==== Écouteurs ====

        // Activer le bouton Valider uniquement si une table valide est sélectionnée
        listeTablesUser.addListSelectionListener(e -> {
            boolean tableChoisie =
                    !listeTablesUser.isSelectionEmpty() &&
                            !listeTablesUser.getSelectedValue().startsWith("Aucune");
            btnValider.setEnabled(tableChoisie);
        });

        // Action "Valider" : enregistrer la commande dans la table et imprimer dans la console
        btnValider.addActionListener(e -> {
            String tableSelectionnee = listeTablesUser.getSelectedValue();
            if (tableSelectionnee == null || tableSelectionnee.startsWith("Aucune")) {
                JOptionPane.showMessageDialog(
                        DialogNouvelleCommande.this,
                        "Veuillez sélectionner une table valide.",
                        "Table manquante",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            // Extraire le numéro : on part de "Table X"
            int numeroTable = Integer.parseInt(tableSelectionnee.replace("Table ", "").trim());
            TableReservation tableObj = TablesManager.getTable(numeroTable);
            if (tableObj == null || !tableObj.isOccupee()) {
                JOptionPane.showMessageDialog(
                        DialogNouvelleCommande.this,
                        "Table invalide (non réservée).",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Récupérer la liste des plats et des quantités
            List<PlatMenu> listePlats = tableModel.getPlats();
            List<Integer> quantites = tableModel.getQuantites();
            List<String> platsCommandes = new ArrayList<>();

            for (int i = 0; i < listePlats.size(); i++) {
                int q = quantites.get(i);
                if (q > 0) {
                    String ligne = listePlats.get(i).getNom() + " x" + q;
                    platsCommandes.add(ligne);
                }
            }

            if (platsCommandes.isEmpty()) {
                JOptionPane.showMessageDialog(
                        DialogNouvelleCommande.this,
                        "Veuillez sélectionner au moins un plat (quantité > 0).",
                        "Plats manquants",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // 1) Ajouter chaque ligne de commande dans l'objet TableReservation
            for (String ligne : platsCommandes) {
                tableObj.ajouterCommande(ligne);
            }

            // 2) Afficher la commande dans la console
            System.out.println("=== Nouvelle Commande ===");
            System.out.println("Utilisateur : " + utilisateurCourant);
            System.out.println("Table : " + numeroTable);
            System.out.println("Plats commandés :");
            for (String s : platsCommandes) {
                System.out.println(" - " + s);
            }
            System.out.println("=========================");

            dispose();
        });

        // Action "Annuler" : fermer sans rien faire
        btnAnnuler.addActionListener(e -> dispose());

        // Touche Échap pour fermer
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    dispose();
                }
            }
        });
        setFocusable(true);
    }

    /**
     * Remplit la JList des tables réservées par l'utilisateur courant.
     * Si aucune, affiche "Aucune table réservée" et désactive Valider.
     */
    private void chargerTablesPourUtilisateur() {
        modelTablesUser.clear();
        for (TableReservation t : TablesManager.getTables()) {
            if (t.isOccupee() && t.getOccupant().equals(utilisateurCourant)) {
                modelTablesUser.addElement("Table " + t.getNumero());
            }
        }
        if (modelTablesUser.isEmpty()) {
            modelTablesUser.addElement("Aucune table réservée");
            listeTablesUser.setEnabled(false);
            btnValider.setEnabled(false);
        }
    }

    /**
     * TableModel personnalisé pour afficher :
     *   Colonne 0 = "Plat" (String)
     *   Colonne 1 = "Quantité" (Integer, éditable via JSpinner)
     */
    private static class PlatsQuantiteTableModel extends AbstractTableModel {
        private final List<PlatMenu> plats;
        private final List<Integer> quantites;

        public PlatsQuantiteTableModel(List<PlatMenu> listePlats) {
            this.plats = new ArrayList<>(listePlats);
            this.quantites = new ArrayList<>();
            for (int i = 0; i < plats.size(); i++) {
                quantites.add(0); // initialiser toutes les quantités à 0
            }
        }

        public List<PlatMenu> getPlats() {
            return plats;
        }

        public List<Integer> getQuantites() {
            return quantites;
        }

        @Override
        public int getRowCount() {
            return plats.size();
        }

        @Override
        public int getColumnCount() {
            return 2; // "Plat" et "Quantité"
        }

        @Override
        public String getColumnName(int column) {
            return column == 0 ? "Plat" : "Quantité";
        }

        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return columnIndex == 0 ? String.class : Integer.class;
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            // Seule la colonne "Quantité" (index 1) est éditable
            return columnIndex == 1;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            if (columnIndex == 0) {
                return plats.get(rowIndex).getNom();
            } else {
                return quantites.get(rowIndex);
            }
        }

        @Override
        public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
            if (columnIndex == 1 && aValue instanceof Integer) {
                quantites.set(rowIndex, (Integer) aValue);
                fireTableCellUpdated(rowIndex, columnIndex);
            }
        }
    }

    /**
     * Editor de cellule personnalisé utilisant un JSpinner pour modifier la quantité.
     */
    private static class SpinnerEditor extends AbstractCellEditor implements TableCellEditor {
        private final JSpinner spinner;

        public SpinnerEditor() {
            SpinnerNumberModel model = new SpinnerNumberModel(0, 0, 100, 1);
            spinner = new JSpinner(model);
            JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinner.getEditor();
            editor.getTextField().setHorizontalAlignment(JTextField.RIGHT);
        }

        @Override
        public Object getCellEditorValue() {
            return spinner.getValue();
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            spinner.setValue(value != null ? value : 0);
            return spinner;
        }
    }
}
