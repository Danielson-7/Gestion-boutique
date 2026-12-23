/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.client.rs.ClientClient;

/**
 *
 * @author dathub
 */
public class ClientController {

    private final ClientClient client = ClientClient.getInstance();

    public void ajouter(Client c) {
        ControllerHelper.executer(() -> client.ajouter(c));
    }

    public void modifier(Client c) {
        ControllerHelper.executer(() -> client.modifier(c));
    }

    public void supprimer(long id) {
        ControllerHelper.executer(() -> client.supprimer(id));
    }

    public Client trouver(long id) {
        return ControllerHelper.executer(() -> client.trouver(id));
    }

    public List<Client> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
