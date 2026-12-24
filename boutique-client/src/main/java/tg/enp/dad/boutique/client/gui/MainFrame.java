/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import tg.enp.dad.boutique.client.controller.MeteoController;

public class MainFrame extends JFrame {

    private static final Color FOND_METEO = new Color(230, 245, 236);
    private static final Color TEXTE_METEO = new Color(22, 120, 80);

    private final CardLayout cartes = new CardLayout();
    private final JPanel contenu = new JPanel(cartes);
    private final JPanel menu = new JPanel(new GridLayout(0, 1, 0, 2));
    private final List<JButton> boutonsMenu = new ArrayList<>();

    private final JLabel lblMeteo = new JLabel("Météo...", SwingConstants.CENTER);
    private final MeteoController meteoController = new MeteoController();

    public MainFrame() {
        super("Gestion de ma boutique");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 680);
        setLocationRelativeTo(null);

        // 1. En-tête : "Ma Boutique" + bloc "Météo"
        JPanel entete = new JPanel(new BorderLayout());
        entete.setBackground(Color.WHITE);
        entete.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));

        JLabel titre = new JLabel("Ma boutique");
        titre.setFont(new Font("SansSerif", Font.BOLD, 24));
        titre.setBorder(BorderFactory.createEmptyBorder(14, 25, 14, 20));
        entete.add(titre, BorderLayout.CENTER);

        lblMeteo.setOpaque(true);
        lblMeteo.setBackground(FOND_METEO);
        lblMeteo.setForeground(TEXTE_METEO);
        lblMeteo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblMeteo.setPreferredSize(new Dimension(210, 0));
        lblMeteo.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, Color.GRAY));
        entete.add(lblMeteo, BorderLayout.EAST);

        // 2. Panneaux métier
        ProduitPanel produits = new ProduitPanel();
        CategoriePanel categories = new CategoriePanel();
        ClientPanel clients = new ClientPanel();
        EmployePanel employes = new EmployePanel();
        AchatPanel achats = new AchatPanel();
        ProduitAchetePanel produitsAchetes = new ProduitAchetePanel();

        ajouterMenu("Produits", produits, produits::rafraichir);
        ajouterMenu("Catégorie", categories, categories::rafraichir);
        ajouterMenu("Clients", clients, clients::rafraichir);
        ajouterMenu("Employés", employes, employes::rafraichir);
        ajouterMenu("Achats", achats, achats::rafraichir);
        ajouterMenu("Produits Achetés", produitsAchetes, produitsAchetes::rafraichir);

        // 3. Menu latéral (couleur en bas)
        menu.setBackground(new Color(135, 206, 235));
        JPanel gauche = new JPanel(new BorderLayout());
        gauche.setBackground(new Color(135, 206, 235));
        gauche.setPreferredSize(new Dimension(190, 0));
        gauche.add(menu, BorderLayout.NORTH);

        // 4. Pied de page
        JLabel pied = new JLabel("©YANDJA Tilate Daniel", SwingConstants.CENTER);
        pied.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        add(entete, BorderLayout.NORTH);
        add(gauche, BorderLayout.WEST);
        add(contenu, BorderLayout.CENTER);
        add(pied, BorderLayout.SOUTH);

        //Onglet affiché au démarrage
        activerBouton(boutonsMenu.get(0));
        cartes.show(contenu, "Produits");
        produits.rafraichir();
        chargerMeteo();
    }

    private void ajouterMenu(String nom, JPanel panneau, Runnable rafraichir) {
        contenu.add(panneau, nom);
        JButton btn = new JButton(nom);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setPreferredSize(new Dimension(190, 44));
        btn.addActionListener(e -> {
            activerBouton(btn);
            cartes.show(contenu, nom);
            rafraichir.run();
        });
        boutonsMenu.add(btn);
        menu.add(btn);
    }

    private void activerBouton(JButton actif) {
        for (JButton btn : boutonsMenu) {
            boolean estActif = btn == actif;
            btn.setBackground(estActif ? Color.WHITE : new Color(0, 74, 153));
            btn.setForeground(estActif ? new Color(0, 74, 153) : Color.WHITE);

            btn.setBorder(estActif
                    ? BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 5, 0, 0, Color.BLACK),
                            BorderFactory.createEmptyBorder(0, 12, 0, 10))
                    : BorderFactory.createEmptyBorder(0, 17, 0, 10));
        }
    }

    private void chargerMeteo() {
        new Thread(() -> {
            String texte = meteoController.obtenirMeteoAffichee();
            SwingUtilities.invokeLater(() -> lblMeteo.setText(texte));
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Font font = new Font("SansSerif", Font.PLAIN, 16);
            UIManager.put("Label.font", font);
            UIManager.put("TextField.font", font);
            UIManager.put("Button.font", font);
            UIManager.put("Table.font", font);
            UIManager.put("ComboBox.font", font);
            new MainFrame().setVisible(true);
        });
    }
}
