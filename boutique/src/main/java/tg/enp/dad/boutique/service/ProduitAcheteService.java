/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.ProduitAchete;

/**
 *
 * @author danielson
 */
public class ProduitAcheteService {

    private record Cle(long idAchat, long idProduit) {}

    private static ProduitAcheteService instance;
    private final Map<Cle, ProduitAchete> lignes;

    private ProduitAcheteService() {
        this.lignes = new ConcurrentHashMap<>();
    }

    public static synchronized ProduitAcheteService getInstance() {
        if (instance == null) {
            instance = new ProduitAcheteService();
        }
        return instance;
    }

    private void valider(ProduitAchete pa) {
        if (pa == null) {
            throw new IllegalArgumentException(
                    "Le produit acheté ne peut pas être null.");
        }
        if (pa.getAchat() == null || pa.getAchat().getId() <= 0) {
            throw new IllegalArgumentException(
                    "L'achat associé est obligatoire et doit avoir un ID valide.");
        }
        if (pa.getProduit() == null || pa.getProduit().getId() <= 0) {
            throw new IllegalArgumentException(
                    "Le produit associé est obligatoire et doit avoir un ID valide.");
        }
        if (pa.getRemise() < 0) {
            throw new IllegalArgumentException(
                    "La remise ne peut pas être négative.");
        }
    }

    public void ajouter(ProduitAchete pa) {
        valider(pa);
        Cle cle = new Cle(pa.getAchat().getId(), pa.getProduit().getId());
        if (this.lignes.putIfAbsent(cle, pa) != null) {
            throw new IllegalStateException(
                    "Ce produit (ID: " + cle.idProduit() + ") est déjà présent dans l'achat (ID: " + cle.idAchat() + ")."
            );
        }
    }

    public ProduitAchete ajouter(long idAchat, long idProduit, double remise) {
        Achat achat = AchatService.getInstance().trouver(idAchat);
        Produit produit = ProduitService.getInstance().trouver(idProduit);

        ProduitAchete pa = new ProduitAchete();
        pa.setAchat(achat);
        pa.setProduit(produit);
        pa.setRemise(remise);

        ajouter(pa);
        return pa;
    }

    public ProduitAchete trouver(long idA, long idP) {
        if (idA <= 0 || idP <= 0) {
            throw new IllegalArgumentException("IDs invalides (Achat: " + idA + ", Produit: " + idP + ").");
        }
        ProduitAchete pa = this.lignes.get(new Cle(idA, idP));
        if (pa == null) {
            throw new NoSuchElementException(
                    "Produit acheté introuvable (Achat ID: " + idA + ", Produit ID: " + idP + ")."
            );
        }
        return pa;
    }

    public void modifier(ProduitAchete pa) {
        valider(pa);
        Cle cle = new Cle(pa.getAchat().getId(), pa.getProduit().getId());
        if (this.lignes.replace(cle, pa) == null) {
            throw new NoSuchElementException(
                    "Modification impossible, ligne introuvable (Achat ID: " + cle.idAchat() 
                            + ", Produit ID: " + cle.idProduit() + ")."
            );
        }
    }

    public void modifier(long idAchat, long idProduit, double remise) {
        Achat achat = AchatService.getInstance().trouver(idAchat);
        Produit produit = ProduitService.getInstance().trouver(idProduit);

        ProduitAchete pa = new ProduitAchete();
        pa.setAchat(achat);
        pa.setProduit(produit);
        pa.setRemise(remise);

        modifier(pa);
    }

    public void supprimer(long idA, long idP) {
        if (idA <= 0 || idP <= 0) {
            throw new IllegalArgumentException("IDs invalides (Achat: " + idA 
                    + ", Produit: " + idP + ").");
        }
        if (this.lignes.remove(new Cle(idA, idP)) == null) {
            throw new NoSuchElementException(
                    "Suppression impossible, ligne introuvable (Achat ID: " 
                            + idA + ", Produit ID: " + idP + ")."
            );
        }
    }

    public void supprimer(ProduitAchete pa) {
        if (pa == null || pa.getAchat() == null || pa.getProduit() == null) {
            throw new IllegalArgumentException("Le produit acheté ou ses références sont null.");
        }
        supprimer(pa.getAchat().getId(), pa.getProduit().getId());
    }

    public int compter() {
        return this.lignes.size();
    }

    public List<ProduitAchete> lister() {
        return new ArrayList<>(this.lignes.values());
    }

}
