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
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.client.controller.ClientController;

public class ClientPanel extends JPanel {

    private final ClientController controller = new ClientController();

    private final JTextField txtId = new JTextField(50);
    private final JTextField txtNom = new JTextField(50);
    private final JTextField txtPrenom = new JTextField(50);

    private List<Client> liste = new ArrayList<>();
    private Client selection;

    private final DefaultTableModel model = GuiHelper.creerTableModel("ID", "Nom", "Prénom");
    private final JTable table = GuiHelper.creerTable(model);

    public ClientPanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "ID", txtId);
        GuiHelper.ajouterChamp(champs, 1, "Nom", txtNom);
        GuiHelper.ajouterChamp(champs, 2, "Prénom", txtPrenom);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Clients"), BorderLayout.NORTH);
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
            for (Client c : liste) {
                model.addRow(new Object[]{c.getId(), c.getNom(), c.getPrenom()});
            }
        });
    }

    private void enregistrer() {
        GuiHelper.executer(this, () -> {
            Client c = selection != null ? selection : new Client();
            if (selection == null) {
                c.setId(Integer.parseInt(txtId.getText().trim()));
            }
            c.setNom(txtNom.getText().trim());
            c.setPrenom(txtPrenom.getText().trim());
            if (selection == null) controller.ajouter(c); else controller.modifier(c);
            rafraichir();
        });
    }

    private void supprimer() {
        if (selection == null) {
            GuiHelper.attention(this, "Sélectionnez d'abord un client dans le tableau.");
            return;
        }
        if (!GuiHelper.confirmer(this, "Supprimer ce client ?")) return;
        GuiHelper.executer(this, () -> {
            controller.supprimer(selection.getId());
            rafraichir();
        });
    }

    private void nettoyer() {
        selection = null;
        txtId.setEditable(true);
        txtId.setText("");
        txtNom.setText("");
        txtPrenom.setText("");
        table.clearSelection();
    }

    private void remplir(Client c) {
        txtId.setEditable(false);
        txtId.setText(String.valueOf(c.getId()));
        txtNom.setText(c.getNom());
        txtPrenom.setText(c.getPrenom());
    }
}
