/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author danielson
 */
public class ProduitAcheteService {

    private static ProduitAcheteService instance;
    private List<ProduitAchete> liste;

    private ProduitAcheteService() {
        this.liste = new ArrayList<>();
    }

    public static synchronized ProduitAcheteService getInstance() {
        if (instance == null) {
            instance = new ProduitAcheteService();
        }
        return instance;
    }

    public void ajouter(ProduitAchete pa) {
        if (pa == null) {
            throw new IllegalArgumentException("Le produit acheté est null.");
        }
        this.liste.add(pa);
    }

    public ProduitAchete ajouter(long idAchat, long idProduit, double remise, int quantite) {
        Achat achat = AchatService.getInstance().trouver(idAchat);
        Produit produit = ProduitService.getInstance().trouver(idProduit);

        ProduitAchete pa = new ProduitAchete();
        pa.setAchat(achat);
        pa.setProduit(produit);
        pa.setRemise(remise);

        ajouter(pa);
        return pa;
    }

    public ProduitAchete trouver(long idAchat, long idProduit) {
        if (idAchat <= 0 || idProduit <= 0) {
            throw new IllegalArgumentException("IDs invalides.");
        }
        for (ProduitAchete pa : liste) {
            if (pa.getAchat().getId() == idAchat && pa.getProduit().getId() == idProduit) {
                return pa;
            }
        }
        throw new NoSuchElementException("Produit acheté introuvable (Achat ID: " + idAchat + ", Produit ID: " + idProduit + ").");
    }

    public void modifier(ProduitAchete pa) {
        if (pa == null) {
            throw new IllegalArgumentException("ProduitAchete null.");
        }

        ProduitAchete _pa = trouver(pa.getAchat().getId(), pa.getProduit().getId());
        if (_pa != null) {
            _pa.setRemise(pa.getRemise());
        } else {
            throw new NoSuchElementException("Modification impossible.");
        }
    }

    public void modifier(long idAchat, long idProduit, double remise) {
        Achat achat = AchatService.getInstance().trouver(idAchat);
        Produit produit = ProduitService.getInstance().trouver(idProduit);
        ProduitAchete pa = trouver(idAchat, idProduit);

        pa.setAchat(achat);
        pa.setProduit(produit);
        pa.setRemise(remise);

    }

    public void supprimer(long idAchat, long idProduit) {
        if (idAchat <= 0 || idProduit <= 0) {
            throw new IllegalArgumentException("IDs invalides.");
        }

        ProduitAchete pa = trouver(idAchat, idProduit);
        this.supprimer(pa);
    }

    public void supprimer(ProduitAchete pa) {
        if (pa == null) {
            throw new IllegalArgumentException("Le produit acheté est null.");
        }
        boolean supprime = liste.remove(pa);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible.");
        }
    }

    public int compter() {
        return liste.size();
    }

    public List<ProduitAchete> lister() {
        return this.liste;
    }
}
