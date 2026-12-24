/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.client.controller.CategorieController;

public class CategoriePanel extends JPanel {

    private final CategorieController controller = new CategorieController();

    private final JTextField txtId = new JTextField(50);
    private final JTextField txtLibelle = new JTextField(50);
    private final JTextField txtDescription = new JTextField(50);

    private List<Categorie> liste = new ArrayList<>();
    private Categorie selection;

    private final DefaultTableModel model = GuiHelper.creerTableModel("ID", "Libellé", "Description");
    private final JTable table = GuiHelper.creerTable(model);

    public CategoriePanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "ID", txtId);
        GuiHelper.ajouterChamp(champs, 1, "Libellé", txtLibelle);
        GuiHelper.ajouterChamp(champs, 2, "Description", txtDescription);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Catégories"), BorderLayout.NORTH);
        top.add(GuiHelper.creerBlocFormulaire(champs, btnOk, btnDel, btnClr), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && r >= 0) {
                selection = liste.get(r);
                remplir(selection);
            }
        });

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        

        rafraichir();
    }

    public void rafraichir() {
        GuiHelper.executer(this, () -> {
            nettoyer();
            liste = controller.lister();
            model.setRowCount(0);
            for (Categorie c : liste) {
                model.addRow(new Object[]{c.getId(), c.getLibelle(), c.getDescription()});
            }
        });
    }

    private void enregistrer() {
        GuiHelper.executer(this, () -> {
            Categorie c = selection != null ? selection : new Categorie();
            if (selection == null) {
                c.setId(Integer.parseInt(txtId.getText().trim()));
            }
            c.setLibelle(txtLibelle.getText().trim());
            c.setDescription(txtDescription.getText().trim());
            if (selection == null) controller.ajouter(c);
            else controller.modifier(c);
            rafraichir();
        });
    }

    private void supprimer() {
        if (selection == null) {
            GuiHelper.attention(this, "Sélectionnez d'abord une catégorie dans le tableau.");
            return;
        }
        if (!GuiHelper.confirmer(this, "Supprimer cette catégorie ?")) return;
        GuiHelper.executer(this, () -> {
            controller.supprimer(selection.getId());
            rafraichir();
        });
    }

    private void nettoyer() {
        selection = null;
        txtId.setEditable(true);
        txtId.setText("");
        txtLibelle.setText("");
        txtDescription.setText("");
        table.clearSelection();
    }

    private void remplir(Categorie c) {
        txtId.setEditable(false);
        txtId.setText(String.valueOf(c.getId()));
        txtLibelle.setText(c.getLibelle());
        txtDescription.setText(c.getDescription());
    }
}
