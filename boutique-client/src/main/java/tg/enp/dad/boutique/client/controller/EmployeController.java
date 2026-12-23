/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.Employe;
import tg.enp.dad.boutique.client.rs.EmployeClient;

/**
 *
 * @author dathub
 */
public class EmployeController {

    private final EmployeClient client = EmployeClient.getInstance();

    public void ajouter(Employe emp) {
        ControllerHelper.executer(() -> client.ajouter(emp));
    }

    public void modifier(Employe emp) {
        ControllerHelper.executer(() -> client.modifier(emp));
    }

    public void supprimer(long id) {
        ControllerHelper.executer(() -> client.supprimer(id));
    }

    public Employe trouver(long id) {
        return ControllerHelper.executer(() -> client.trouver(id));
    }

    public List<Employe> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
