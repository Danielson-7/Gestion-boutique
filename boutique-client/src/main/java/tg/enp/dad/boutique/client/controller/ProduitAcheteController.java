/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.List;
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.client.rs.ProduitAcheteClient;

/**
 *
 * @author dathub
 */
public class ProduitAcheteController {

    private final ProduitAcheteClient client = ProduitAcheteClient.getInstance();

    public void ajouter(ProduitAchete pa) {
        ControllerHelper.executer(() -> client.ajouter(pa));
    }

    public void modifier(ProduitAchete pa) {
        ControllerHelper.executer(() -> client.modifier(pa));
    }

    public void supprimer(long idAchat, long idProduit) {
        ControllerHelper.executer(() -> client.supprimer(idAchat, idProduit));
    }

    public ProduitAchete trouver(long idAchat, long idProduit) {
        return ControllerHelper.executer(() -> client.trouver(idAchat, idProduit));
    }

    public List<ProduitAchete> lister() {
        return ControllerHelper.executer(client::lister);
    }

    public int compter() {
        return ControllerHelper.executer(client::compter);
    }
}
