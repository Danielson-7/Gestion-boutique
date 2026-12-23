/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.client.rs.ProduitClient;

public class ProduitController {

    private final ProduitClient client = ProduitClient.getInstance();

    public void ajouter(Produit p) {
        ControllerHelper.executer(() -> client.ajouter(p));
    }

    public void modifier(Produit p) {
        ControllerHelper.executer(() -> client.modifier(p));
    }

    public void supprimer(long id) {
        ControllerHelper.executer(() -> client.supprimer(id));
    }

    public Produit trouver(long id) {
        return ControllerHelper.executer(() -> client.trouver(id));
    }

    public List<Produit> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
