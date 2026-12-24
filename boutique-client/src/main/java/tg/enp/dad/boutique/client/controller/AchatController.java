/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.client.rs.AchatClient;

/**
 *
 * @author dathub
 */

public class AchatController {

    private final AchatClient client = AchatClient.getInstance();

    public void ajouter(Achat a) {
        ControllerHelper.executer(() -> client.ajouter(a));
    }

    public void modifier(Achat a) {
        ControllerHelper.executer(() -> client.modifier(a));
    }

    public void supprimer(long id) {
        ControllerHelper.executer(() -> client.supprimer(id));
    }

    public Achat trouver(long id) {
        return ControllerHelper.executer(() -> client.trouver(id));
    }

    public List<Achat> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
