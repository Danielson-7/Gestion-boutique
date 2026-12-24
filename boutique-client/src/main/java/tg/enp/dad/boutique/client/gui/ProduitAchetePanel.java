/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.client.controller.AchatController;
import tg.enp.dad.boutique.client.controller.ProduitAcheteController;
import tg.enp.dad.boutique.client.controller.ProduitController;

public class ProduitAchetePanel extends JPanel {

    private final ProduitAcheteController controller = new ProduitAcheteController();
    private final AchatController achatController = new AchatController();
    private final ProduitController produitController = new ProduitController();

    private final JComboBox<Achat> cbAchat = new JComboBox<>();
    private final JComboBox<Produit> cbProduit = new JComboBox<>();
    private final JTextField txtRemise = new JTextField("0", 50);

    private List<ProduitAchete> liste = new ArrayList<>();
    private ProduitAchete selection;

    private final DefaultTableModel model = GuiHelper.creerTableModel(
            "ID Achat", "ID Produit", "Produit", "Remise");
    private final JTable table = GuiHelper.creerTable(model);

    public ProduitAchetePanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        DefaultListCellRenderer rendu = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean s, boolean f) {
                Object texte = v;
                if (v instanceof Achat a) {
                    texte = "Achat n° " + a.getId() + " - " + a.getDateAchat();
                } else if (v instanceof Produit p) {
                    texte = p.getLibelle();
                }
                return super.getListCellRendererComponent(l, texte, i, s, f);
            }
        };
        cbAchat.setRenderer(rendu);
        cbProduit.setRenderer(rendu);

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "Achat", cbAchat);
        GuiHelper.ajouterChamp(champs, 1, "Produit", cbProduit);
        GuiHelper.ajouterChamp(champs, 2, "Remise", txtRemise);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Produits Achetés"), BorderLayout.NORTH);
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
            for (ProduitAchete pa : liste) {
                model.addRow(new Object[]{pa.getAchat().getId(), pa.getProduit().getId(),
                    pa.getProduit().getLibelle(), pa.getRemise()});
            }
            cbAchat.removeAllItems();
            for (Achat a : achatController.lister()) {
                cbAchat.addItem(a);
            }
            cbProduit.removeAllItems();
            for (Produit p : produitController.lister()) {
                cbProduit.addItem(p);
            }
        });
    }

    private void enregistrer() {
        try {
            if (cbAchat.getSelectedItem() == null || cbProduit.getSelectedItem() == null) {
                GuiHelper.attention(this, "Choisissez un achat et un produit.");
                return;
            }
            ProduitAchete pa = selection != null ? selection : new ProduitAchete();
            if (selection == null) {
                Achat achat = new Achat();
                achat.setId(((Achat) cbAchat.getSelectedItem()).getId());
                pa.setAchat(achat);
                pa.setProduit((Produit) cbProduit.getSelectedItem());
            }
            pa.setRemise(Double.parseDouble(txtRemise.getText().trim()));
            if (selection == null) controller.ajouter(pa); else controller.modifier(pa);
            rafraichir();
        } catch (NumberFormatException e) {
            GuiHelper.attention(this, "La remise doit être numérique.");
        } catch (Exception e) {
            GuiHelper.erreur(this, e.getMessage());
        }
    }

    private void supprimer() {
        if (selection == null) {
            GuiHelper.attention(this, "Sélectionnez d'abord une ligne dans le tableau.");
            return;
        }
        if (!GuiHelper.confirmer(this, "Supprimer cette ligne ?")) return;
        GuiHelper.executer(this, () -> {
            controller.supprimer(selection.getAchat().getId(), selection.getProduit().getId());
            rafraichir();
        });
    }

    private void nettoyer() {
        selection = null;
        cbAchat.setEnabled(true);
        cbProduit.setEnabled(true);
        txtRemise.setText("0");
        if (cbAchat.getItemCount() > 0) cbAchat.setSelectedIndex(0);
        if (cbProduit.getItemCount() > 0) cbProduit.setSelectedIndex(0);
        table.clearSelection();
    }

    // La clé composée (achat, produit) n'est pas modifiable sur une ligne existante.
    private void remplir(ProduitAchete pa) {
        cbAchat.setEnabled(false);
        cbProduit.setEnabled(false);
        txtRemise.setText(String.valueOf(pa.getRemise()));
        for (int i = 0; i < cbAchat.getItemCount(); i++) {
            if (cbAchat.getItemAt(i).getId() == pa.getAchat().getId()) {
                cbAchat.setSelectedIndex(i);
            }
        }
        for (int i = 0; i < cbProduit.getItemCount(); i++) {
            if (cbProduit.getItemAt(i).getId() == pa.getProduit().getId()) {
                cbProduit.setSelectedIndex(i);
            }
        }
    }
}
