/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.Categorie;
import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author danielson
 */
public class ProduitService {

    private static ProduitService instance;
    private final Map<Long,Produit> produits;
     private static long prochainId = 1L;

    private ProduitService() {
        this.produits = new ConcurrentHashMap<>();
    }

    public static synchronized ProduitService getInstance() {
        if (instance == null) {
            instance = new ProduitService();
        }
        return instance;
    }

    private void valider(Produit p) {
        if (p == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }
        if (p.getId() < 0) {
            throw new IllegalArgumentException("ID invalide : " + p.getId());
        }
        if (p.getLibelle() == null || p.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libellé du produit est obligatoire.");
        }
        if (p.getPrixUnitaire() < 0) {
            throw new IllegalArgumentException("Le prix unitaire ne peut pas être négatif.");
        }
    }
     public synchronized void ajouter(Produit p) {
    if (p == null) {
        throw new IllegalArgumentException("Le produit ne peut pas être null.");
    }
    if (p.getId() <= 0) {
        p.setId(prochainId++);
    }
    valider(p);
    if (this.produits.putIfAbsent(p.getId(), p) != null) {
        throw new IllegalStateException("Un produit existe déjà avec l'ID : " + p.getId());
    }
}


    public Produit ajouter(long id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        Produit p = new Produit();
        p.setId(id);
        p.setLibelle(libelle);
        p.setPrixUnitaire(prixUnitaire);
        p.setDatePeremption(datePeremption);
        p.setCategorie(categorie);

        ajouter(p); 
        return p;
    }

    public Produit trouver(long id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        Produit p = this.produits.get(id);
        if (p == null) {
            throw new NoSuchElementException("Produit introuvable : " + id );
        }
        return p;
    }

    public void modifier(Produit p) {
        valider(p);
        if (this.produits.replace(p.getId(), p) == null) {
            throw new NoSuchElementException("Modification impossible : " + p.getId());
        }
    }

    public void modifier(long id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        Produit p = new Produit(); 
        p.setId(id);
        p.setLibelle(libelle);
        p.setPrixUnitaire(prixUnitaire);
        p.setDatePeremption(datePeremption);
        p.setCategorie(categorie);
        
        modifier(p);
        
    }

    public void supprimer(long id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        if (this.produits.remove(id) == null) {
            throw new NoSuchElementException("Suppression impossible, produit introuvable (ID: " + id + ").");
        }
    }

   public void supprimer(Produit p) {
        if (p == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }
        supprimer(p.getId());
    }

    public int compter() {
        return this.produits.size();
    }

    public List<Produit> lister() {
        return new ArrayList<>(this.produits.values());
    }

    public List<Produit> listerPerimes() {
        List<Produit> perimes = new ArrayList<>();
        for (Produit p : this.produits.values()) {
            if (p.estPerime()) {
                perimes.add(p);
            }
        }
        return perimes;
    }

}
