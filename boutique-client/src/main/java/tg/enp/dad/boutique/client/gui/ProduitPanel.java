/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.client.controller.*;

public class ProduitPanel extends JPanel {

    private final ProduitController produitCtrl = new ProduitController();
    private final CategorieController catCtrl = new CategorieController();

    private final JTextField txtLibelle = new JTextField(50);
    private final JTextField txtPrix = new JTextField(50);
    private final JTextField txtDate = new JTextField(50);
    private final JComboBox<Categorie> cbCat = new JComboBox<>();

    private final DefaultTableModel model = GuiHelper.creerTableModel("Libellé",
            "Prix unitaire", "Date de péremption", "Catégorie");
    private final JTable table = GuiHelper.creerTable(model);

    private List<Produit> produits;
    private Long idSel = null;

    public ProduitPanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "Libellé", txtLibelle);
        GuiHelper.ajouterChamp(champs, 1, "Prix unitaire", txtPrix);
        GuiHelper.ajouterChamp(champs, 2, "Date de péremption", txtDate);
        GuiHelper.ajouterChamp(champs, 3, "Catégorie", cbCat);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Produits"), BorderLayout.NORTH);
        top.add(GuiHelper.creerBlocFormulaire(champs, btnOk, btnDel, btnClr), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> { 
            if (!e.getValueIsAdjusting()) remplir(); });

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        

        charger();
    }

    public void charger() {
        GuiHelper.executer(this, () -> {
            cbCat.removeAllItems();
            catCtrl.lister().forEach(cbCat::addItem);
            produits = produitCtrl.lister();
            model.setRowCount(0);
            for (Produit p : produits) {
                model.addRow(new Object[]{p.getLibelle(), p.getPrixUnitaire(), p.getDatePeremption(),
                    p.getCategorie() != null ? p.getCategorie().getLibelle() : ""});
            }
        });
    }
        public void rafraichir() {
        charger();
    }


    private void remplir() {
        int r = table.getSelectedRow();
        if (r < 0 || produits == null) return;
        Produit p = produits.get(r);
        idSel = p.getId();
        txtLibelle.setText(p.getLibelle());
        txtPrix.setText(String.valueOf(p.getPrixUnitaire()));
        txtDate.setText(p.getDatePeremption() != null ? p.getDatePeremption().toString() : "");
        cbCat.setSelectedItem(p.getCategorie());
    }

    private void enregistrer() {
        GuiHelper.executer(this, () -> {
            Produit p = new Produit();
            if (idSel != null) p.setId(idSel);
            p.setLibelle(txtLibelle.getText().trim());
            p.setPrixUnitaire(Double.parseDouble(txtPrix.getText().trim()));
            if (!txtDate.getText().isBlank()) p.setDatePeremption(LocalDate.parse(txtDate.getText().trim()));
            p.setCategorie((Categorie) cbCat.getSelectedItem());

            if (idSel == null) produitCtrl.ajouter(p);
            else produitCtrl.modifier(p);
            nettoyer();
            charger();
        });
    }

    private void supprimer() {
        if (idSel == null || !GuiHelper.confirmer(this, "Supprimer ce produit ?"))
            return;
        GuiHelper.executer(this, () -> { produitCtrl.supprimer(idSel);
        nettoyer(); charger(); });
    }

    private void nettoyer() {
        idSel = null;
        txtLibelle.setText("");
        txtPrix.setText(""); 
        txtDate.setText("");
        table.clearSelection();
    }
}
