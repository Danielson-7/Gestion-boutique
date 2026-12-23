/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author dathub
 */
public final class GuiHelper {

    public static final Color BLEU_FONCE = new Color(22, 42, 58);
    public static final Color FOND_FORMULAIRE = new Color(242, 240, 252);
    public static final Color VERT = new Color(0, 128, 0);
    public static final Color ROUGE = new Color(230, 0, 0);

    private GuiHelper() {
    }

    public static JLabel creerTitre(String texte) {
        JLabel titre = new JLabel(texte);
        titre.setFont(new Font("SansSerif", Font.BOLD, 24));
        titre.setForeground(BLEU_FONCE);
        titre.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, BLEU_FONCE),
                BorderFactory.createEmptyBorder(0, 0, 8, 0)
        ));
        return titre;
    }

    public static JButton creerBouton(String texte, Color fond, Color texteCouleur) {
        JButton btn = new JButton(texte);
        btn.setPreferredSize(new Dimension(130, 34));
        btn.setBackground(fond);
        btn.setForeground(texteCouleur);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        return btn;
    }

    public static JPanel creerBlocFormulaire(JPanel champsPanel, JButton btnEnregistrer,
            JButton btnSupprimer, JButton btnNettoyer) {
        JPanel bloc = new JPanel(new BorderLayout());
        bloc.setBackground(FOND_FORMULAIRE);
        bloc.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        champsPanel.setOpaque(false);
        champsPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        bloc.add(champsPanel, BorderLayout.CENTER);

        JPanel boutonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        boutonsPanel.setOpaque(false);
        boutonsPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.BLACK));
        boutonsPanel.add(btnEnregistrer);
        boutonsPanel.add(btnSupprimer);
        boutonsPanel.add(btnNettoyer);

        bloc.add(boutonsPanel, BorderLayout.SOUTH);
        return bloc;
    }

    public static JPanel creerGrilleChamps() {
        return new JPanel(new GridBagLayout());
    }

    public static void ajouterChamp(JPanel panel, int ligne, String label, JComponent champ) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = ligne;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(champ, gbc);
    }

    public static DefaultTableModel creerTableModel(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JTable creerTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    public static JLabel creerSignature() {
        JLabel copyright = new JLabel("@YANDJA,Tilate Daniel");
        copyright.setFont(new Font("SansSerif", Font.ITALIC, 12));
        copyright.setForeground(Color.DARK_GRAY);
        copyright.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        return copyright;
    }

    public static void executer(Component parent, Runnable action) {
        try {
            action.run();
        } catch (NumberFormatException ex) {
            attention(parent, "Veuillez saisir un nombre valide.");
        } catch (Exception ex) {
            erreur(parent, ex.getMessage());
        }
    }

    public static void erreur(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public static void attention(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Attention", JOptionPane.WARNING_MESSAGE);
    }

    public static void succes(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirmer(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Confirmation",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
