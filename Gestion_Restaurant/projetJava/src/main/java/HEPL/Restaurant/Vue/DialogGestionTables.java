package HEPL.Restaurant.Vue;

import HEPL.Restaurant.Classe.TableReservation;
import HEPL.Restaurant.Classe.TablesManager;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.*;

/**
 * Dialog pour gérer les tables (1 à 10), avec :
 * - À gauche : JList affichant uniquement "Table X – Libre" ou "Table X – Occupée"
 * - À droite : un JTextArea qui affiche :
 *       • "Table X est libre." si la table est libre
 *       • "Table X est occupée par 'Utilisateur' pour N personne(s).\nCommandes :\n - Ligne1\n - Ligne2 …"
 * - En bas : un bouton "Réserver la table" (si libre) ou "Libérer la table" (si occupée par l’utilisateur courant),
 *             désactivé dans les autres cas.
 */
public class DialogGestionTables extends JDialog {
    private final String utilisateurCourant;
    private JList<String> listeTableEtat;
    private DefaultListModel<String> modelTableEtat;
    private JTextArea zoneDetail;
    private JButton btnAction;

    public DialogGestionTables(JFrame parent, String utilisateurCourant) {
        super(parent, "Gestion des Tables", true);
        this.utilisateurCourant = utilisateurCourant;
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComponents();
        chargerTablesDansListe();
        setSize(550, 350);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // ==== PARTIE GAUCHE : JList affichant "Table X – Libre" ou "Table X – Occupée" ====
        modelTableEtat = new DefaultListModel<>();
        listeTableEtat = new JList<>(modelTableEtat);
        listeTableEtat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listeTableEtat.setFixedCellWidth(200);
        JScrollPane scrollListe = new JScrollPane(listeTableEtat);
        add(scrollListe, BorderLayout.WEST);

        // ==== PARTIE DROITE : zoneDetail (JTextArea) + btnAction ====
        JPanel panelDroit = new JPanel(new BorderLayout(10, 10));

        // zoneDetail
        zoneDetail = new JTextArea();
        zoneDetail.setEditable(false);
        zoneDetail.setLineWrap(true);
        zoneDetail.setWrapStyleWord(true);
        zoneDetail.setBackground(getBackground());
        zoneDetail.setText("Sélectionnez une table à gauche.");
        JScrollPane scrollDetail = new JScrollPane(zoneDetail,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollDetail.setPreferredSize(new Dimension(320, 200));
        panelDroit.add(scrollDetail, BorderLayout.CENTER);

        // btnAction
        btnAction = new JButton("Action");
        btnAction.setEnabled(false);
        panelDroit.add(btnAction, BorderLayout.SOUTH);

        add(panelDroit, BorderLayout.CENTER);

        // ==== ÉCOUTEURS ====

        // Sélection dans la liste → mettre à jour zoneDetail et btnAction
        listeTableEtat.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int idx = listeTableEtat.getSelectedIndex();
                    if (idx >= 0 && idx < 10) {
                        TableReservation t = TablesManager.getTables().get(idx);
                        mettreAJourDetailEtBouton(t);
                    } else {
                        zoneDetail.setText("Sélectionnez une table à gauche.");
                        btnAction.setEnabled(false);
                        btnAction.setText("Action");
                    }
                }
            }
        });

        // Clic sur btnAction → réserver ou libérer
        btnAction.addActionListener(e -> {
            int idx = listeTableEtat.getSelectedIndex();
            if (idx < 0) return;
            TableReservation t = TablesManager.getTables().get(idx);

            if (t.isOccupee()) {
                // Si occupée par l’utilisateur courant → proposer libération
                if (utilisateurCourant.equals(t.getOccupant())) {
                    int choix = JOptionPane.showConfirmDialog(
                            DialogGestionTables.this,
                            "Voulez‐vous vraiment libérer la table " + t.getNumero() + " ?\n" +
                                    "Cela effacera également ses commandes.",
                            "Confirmer libération",
                            JOptionPane.YES_NO_OPTION
                    );
                    if (choix == JOptionPane.YES_OPTION) {
                        TablesManager.libererTable(t.getNumero());
                        chargerTablesDansListe();
                    }
                }
            } else {
                // Table libre → demander nombre de personnes
                String saisie = JOptionPane.showInputDialog(
                        DialogGestionTables.this,
                        "Combien de personnes ?",
                        "Réserver table " + t.getNumero(),
                        JOptionPane.QUESTION_MESSAGE
                );
                if (saisie != null) {
                    try {
                        int nb = Integer.parseInt(saisie.trim());
                        if (nb < 1) throw new NumberFormatException();
                        boolean ok = TablesManager.reserverTable(t.getNumero(), utilisateurCourant, nb);
                        if (ok) {
                            chargerTablesDansListe();
                        } else {
                            // Soit l’utilisateur a déjà une table, soit la table a été réservée par un tiers
                            if (TablesManager.utilisateurEstDejaReservant(utilisateurCourant)) {
                                JOptionPane.showMessageDialog(
                                        DialogGestionTables.this,
                                        "Vous avez déjà une table réservée.\n" +
                                                "Libérez-la avant d’en réserver une nouvelle.",
                                        "Réservation impossible",
                                        JOptionPane.WARNING_MESSAGE
                                );
                            } else {
                                JOptionPane.showMessageDialog(
                                        DialogGestionTables.this,
                                        "Cette table a été réservée entre‐temps par un autre utilisateur.",
                                        "Réservation impossible",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(
                                DialogGestionTables.this,
                                "Veuillez entrer un nombre valide.",
                                "Entrée invalide",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        });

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
     * Remplit la JList avec l’état de chaque table :
     *   "Table X – Libre" ou "Table X – Occupée"
     * et réinitialise la sélection + bouton.
     */
    private void chargerTablesDansListe() {
        modelTableEtat.clear();
        for (TableReservation t : TablesManager.getTables()) {
            String etat = t.isOccupee() ? "Occupée" : "Libre";
            modelTableEtat.addElement("Table " + t.getNumero() + " – " + etat);
        }
        listeTableEtat.clearSelection();
        zoneDetail.setText("Sélectionnez une table à gauche.");
        btnAction.setEnabled(false);
        btnAction.setText("Action");
    }

    /**
     * Met à jour la zone de détail et le libellé du bouton en fonction de l’état de la table :
     * - Si libre  → zoneDetail affiche "Table X est libre." et bouton "Réserver la table".
     * - Si occupée par un autre utilisateur → affiche "Table X est occupée par 'Y' pour N pers.\nAucune commande" ou la liste des commandes,
     *     et bouton désactivé.
     * - Si occupée par l’utilisateur courant → affiche en plus la liste des commandes, et bouton "Libérer la table".
     */
    private void mettreAJourDetailEtBouton(TableReservation t) {
        if (t.isOccupee()) {
            // Construction du texte
            StringBuilder sb = new StringBuilder();
            sb.append("Table ").append(t.getNumero())
                    .append(" est occupée par \"").append(t.getOccupant())
                    .append("\" pour ").append(t.getNbPersonnes()).append(" personne(s).\n\n");
            // Afficher la liste des commandes
            sb.append("Commandes :\n");
            if (t.getCommandes().isEmpty()) {
                sb.append(" (Aucune commande pour le moment)");
            } else {
                for (String ligne : t.getCommandes()) {
                    sb.append(" - ").append(ligne).append("\n");
                }
            }
            zoneDetail.setText(sb.toString());

            if (utilisateurCourant.equals(t.getOccupant())) {
                btnAction.setText("Libérer la table");
                btnAction.setEnabled(true);
            } else {
                btnAction.setText("Non disponible");
                btnAction.setEnabled(false);
            }
        } else {
            zoneDetail.setText("Table " + t.getNumero() + " est libre.");
            btnAction.setText("Réserver la table");
            btnAction.setEnabled(true);
        }
    }
}
