/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.Employe;
import tg.enp.dad.boutique.Personne;
import tg.enp.dad.boutique.client.controller.AchatController;
import tg.enp.dad.boutique.client.controller.ClientController;
import tg.enp.dad.boutique.client.controller.EmployeController;

public class AchatPanel extends JPanel {

    private final AchatController controller = new AchatController();
    private final ClientController clientController = new ClientController();
    private final EmployeController employeController = new EmployeController();

    private final JTextField txtId = new JTextField(50);
    private final JTextField txtDateAchat = new JTextField(LocalDate.now().toString(), 50);
    private final JTextField txtRemise = new JTextField("0", 50);
    private final JComboBox<Client> cbClient = new JComboBox<>();
    private final JComboBox<Employe> cbEmploye = new JComboBox<>();

    private List<Achat> liste = new ArrayList<>();
    private Achat selection;

    private final DefaultTableModel model = GuiHelper.creerTableModel(
            "ID", "Date", "Client", "Employé", "Remise", "Total à payer");
    private final JTable table = GuiHelper.creerTable(model);

    public AchatPanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        DefaultListCellRenderer rendu = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean s, boolean f) {
                return super.getListCellRendererComponent(l,
                        v instanceof Personne p ? p.getNom() + " " + p.getPrenom() : v, i, s, f);
            }
        };
        cbClient.setRenderer(rendu);
        cbEmploye.setRenderer(rendu);

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "ID", txtId);
        GuiHelper.ajouterChamp(champs, 1, "Date d'achat (aaaa-mm-jj)", txtDateAchat);
        GuiHelper.ajouterChamp(champs, 2, "Remise", txtRemise);
        GuiHelper.ajouterChamp(champs, 3, "Client", cbClient);
        GuiHelper.ajouterChamp(champs, 4, "Employé", cbEmploye);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Achats"), BorderLayout.NORTH);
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
            for (Achat a : liste) {
                model.addRow(new Object[]{a.getId(), a.getDateAchat(),
                    a.getClient() == null ? "" : a.getClient().getNom() + " " + a.getClient().getPrenom(),
                    a.getEmploye() == null ? "" : a.getEmploye().getNom() + " " + a.getEmploye().getPrenom(),
                    a.getRemise(), a.getTotalPayer()});
            }
            cbClient.removeAllItems();
            for (Client c : clientController.lister()) {
                cbClient.addItem(c);
            }
            cbEmploye.removeAllItems();
            for (Employe emp : employeController.lister()) {
                cbEmploye.addItem(emp);
            }
        });
    }

    private void enregistrer() {
        try {
            if (cbClient.getSelectedItem() == null || cbEmploye.getSelectedItem() == null) {
                GuiHelper.attention(this, "Choisissez un client et un employé.");
                return;
            }
            
            Achat a = selection != null ? selection : new Achat();
            if (selection == null) {
                a.setId(Integer.parseInt(txtId.getText().trim()));
            }
            a.setDateAchat(LocalDate.parse(txtDateAchat.getText().trim()));
            a.setRemise(Double.parseDouble(txtRemise.getText().trim()));
            a.setClient((Client) cbClient.getSelectedItem());
            a.setEmploye((Employe) cbEmploye.getSelectedItem());
            if (selection == null) controller.ajouter(a); else controller.modifier(a);
            rafraichir();
        } catch (NumberFormatException e) {
            GuiHelper.attention(this, "L'ID et la remise doivent être numériques.");
        } catch (DateTimeParseException e) {
            GuiHelper.attention(this, "Date invalide : utilisez le format aaaa-mm-jj.");
        } catch (Exception e) {
            GuiHelper.erreur(this, e.getMessage());
        }
    }

    private void supprimer() {
        if (selection == null) {
            GuiHelper.attention(this, "Sélectionnez d'abord un achat dans le tableau.");
            return;
        }
        if (!GuiHelper.confirmer(this, "Supprimer cet achat ?")) return;
        GuiHelper.executer(this, () -> {
            controller.supprimer(selection.getId());
            rafraichir();
        });
    }

    private void nettoyer() {
        selection = null;
        txtId.setEditable(true);
        txtId.setText("");
        txtDateAchat.setText(LocalDate.now().toString());
        txtRemise.setText("0");
        if (cbClient.getItemCount() > 0) cbClient.setSelectedIndex(0);
        if (cbEmploye.getItemCount() > 0) cbEmploye.setSelectedIndex(0);
        table.clearSelection();
    }

    private void remplir(Achat a) {
        txtId.setEditable(false);
        txtId.setText(String.valueOf(a.getId()));
        txtDateAchat.setText(String.valueOf(a.getDateAchat()));
        txtRemise.setText(String.valueOf(a.getRemise()));
        for (int i = 0; i < cbClient.getItemCount(); i++) {
            if (a.getClient() != null && cbClient.getItemAt(i).getId() == a.getClient().getId()) {
                cbClient.setSelectedIndex(i);
            }
        }
        for (int i = 0; i < cbEmploye.getItemCount(); i++) {
            if (a.getEmploye() != null && cbEmploye.getItemAt(i).getId() == a.getEmploye().getId()) {
                cbEmploye.setSelectedIndex(i);
            }
        }
    }
}
