/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.client.rs.CategorieClient;

/**
 *
 * @author dathub
 */

public class CategorieController {

    private final CategorieClient client = CategorieClient.getInstance();

    public void ajouter(Categorie c) {
        ControllerHelper.executer(() -> client.ajouter(c));
    }

    public void modifier(Categorie c) {
        ControllerHelper.executer(() -> client.modifier(c));
    }

    public void supprimer(int id) {
        ControllerHelper.executer(() -> client.supprimer(id));
    }

    public Categorie trouver(int id) {
        return ControllerHelper.executer(() -> client.trouver(id));
    }

    public List<Categorie> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
