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

/**
 *
 * @author danielson
 */
public class ProduitService {

    private static ProduitService instance;
    private List<Produit> liste;

    private ProduitService() {
        this.liste = new ArrayList<>();
    }

    public static synchronized ProduitService getInstance() {
        if (instance == null) {
            instance = new ProduitService();
        }
        return instance;
    }

    public void ajouter(Produit p) {

        if (p == null) {
            throw new IllegalArgumentException("Le produit  null.");
        }
        this.liste.add(p);
    }

    public Produit ajouter(long id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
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
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        for (Produit p : liste) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new NoSuchElementException("Produit introuvable (ID: " + id + ").");
    }

    public void modifier(Produit p) {
        if (p == null) {
            throw new IllegalArgumentException("Produit null.");
        }

        int index = liste.indexOf(p);
        if (index != -1) {
            this.liste.set(index, p);
        } else {
            throw new NoSuchElementException("Modification impossible (ID: " + p.getId() + ").");
        }
    }

    public void modifier(long id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        Produit p = trouver(id); 

        p.setLibelle(libelle);
        p.setPrixUnitaire(prixUnitaire);
        p.setDatePeremption(datePeremption);
        p.setCategorie(categorie);
        
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        Produit p = trouver(id);
        this.supprimer(p);
    }

    public void supprimer(Produit p) {
        if (p == null) {
            throw new IllegalArgumentException("Le produit  null.");
        }
        boolean supprime = liste.remove(p);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible (ID: " + p.getId() + ").");
        }
    }

    public int compter() {
        return this.liste.size();
    }

    public List<Produit> lister() {
        return this.liste;
    }

    public List<Produit> listerPerimes() {
        List<Produit> perimes = new ArrayList<>();
        for (Produit p : liste) {
            if (p.estPerime()) {
                perimes.add(p);
            }
        }
        return perimes;
    }

}
