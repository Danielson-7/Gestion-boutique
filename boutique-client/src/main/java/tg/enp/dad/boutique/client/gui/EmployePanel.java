/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Employe;
import tg.enp.dad.boutique.client.controller.EmployeController;

public class EmployePanel extends JPanel {

    private final EmployeController controller = new EmployeController();

    private final JTextField txtId = new JTextField(50);
    private final JTextField txtNom = new JTextField(50);
    private final JTextField txtPrenom = new JTextField(50);
    private final JTextField txtDateNaissance = new JTextField(50);

    private List<Employe> liste = new ArrayList<>();
    private Employe selection;

    private final DefaultTableModel model = GuiHelper.creerTableModel(
            "ID", "Nom", "Prénom", "Date de naissance");
    private final JTable table = GuiHelper.creerTable(model);

    public EmployePanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        JPanel champs = GuiHelper.creerGrilleChamps();
        GuiHelper.ajouterChamp(champs, 0, "ID", txtId);
        GuiHelper.ajouterChamp(champs, 1, "Nom", txtNom);
        GuiHelper.ajouterChamp(champs, 2, "Prénom", txtPrenom);
        GuiHelper.ajouterChamp(champs, 3, "Date de naissance (aaaa-mm-jj)", txtDateNaissance);

        JButton btnOk = GuiHelper.creerBouton("Enregistrer", GuiHelper.VERT, Color.WHITE);
        JButton btnDel = GuiHelper.creerBouton("Supprimer", GuiHelper.ROUGE, Color.WHITE);
        JButton btnClr = GuiHelper.creerBouton("Nettoyer", Color.WHITE, Color.BLACK);

        btnOk.addActionListener(e -> enregistrer());
        btnDel.addActionListener(e -> supprimer());
        btnClr.addActionListener(e -> nettoyer());

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setBackground(Color.WHITE);
        top.add(GuiHelper.creerTitre("Employés"), BorderLayout.NORTH);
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
            for (Employe emp : liste) {
                model.addRow(new Object[]{emp.getId(), emp.getNom(), emp.getPrenom(),
                    emp.getDateNaissance()});
            }
        });
    }

    private void enregistrer() {
        try {
            Employe emp = selection != null ? selection : new Employe();
            if (selection == null) {
                emp.setId(Integer.parseInt(txtId.getText().trim()));
            }
            emp.setNom(txtNom.getText().trim());
            emp.setPrenom(txtPrenom.getText().trim());
            emp.setDateNaissance(LocalDate.parse(txtDateNaissance.getText().trim()));
            if (selection == null) controller.ajouter(emp); else controller.modifier(emp);
            rafraichir();
        } catch (NumberFormatException e) {
            GuiHelper.attention(this, "L'ID doit être un nombre entier valide.");
        } catch (DateTimeParseException e) {
            GuiHelper.attention(this, "Date invalide : utilisez le format aaaa-mm-jj.");
        } catch (Exception e) {
            GuiHelper.erreur(this, e.getMessage());
        }
    }

    private void supprimer() {
        if (selection == null) {
            GuiHelper.attention(this, "Sélectionnez d'abord un employé dans le tableau.");
            return;
        }
        if (!GuiHelper.confirmer(this, "Supprimer cet employé ?")) return;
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
        txtDateNaissance.setText("");
        table.clearSelection();
    }

    private void remplir(Employe emp) {
        txtId.setEditable(false);
        txtId.setText(String.valueOf(emp.getId()));
        txtNom.setText(emp.getNom());
        txtPrenom.setText(emp.getPrenom());
        txtDateNaissance.setText(emp.getDateNaissance() == null ? "" : emp.getDateNaissance().toString());
    }
}
