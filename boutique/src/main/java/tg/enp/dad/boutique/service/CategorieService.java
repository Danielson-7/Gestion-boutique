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
import tg.enp.dad.boutique.Categorie;

/**
 *
 * @author danielson
 */ 

public class CategorieService {

    private static CategorieService instance;
    private final Map<Integer, Categorie> categories;

    private CategorieService() {
        this.categories = new ConcurrentHashMap<>();
    }

    public static synchronized CategorieService getInstance() {
        if (instance == null) {
            instance = new CategorieService();
        }
        return instance;
    }

    private void valider(Categorie c) {
        if (c == null) {
            throw new IllegalArgumentException("La catégorie ne peut pas être null.");
        }
        if (c.getId() <= 0) {
            throw new IllegalArgumentException("ID invalide : " + c.getId());
        }
        if (c.getLibelle() == null || c.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libellé de la catégorie est obligatoire.");
        }
    }

    public void ajouter(Categorie c) {
        valider(c);
        if (this.categories.putIfAbsent(c.getId(), c) != null) {
            throw new IllegalStateException("Une catégorie existe déjà avec l'ID : " + c.getId());
        }
    }

    public Categorie ajouter(int id, String libelle, String description) {
        Categorie c = new Categorie();
        c.setId(id);
        c.setLibelle(libelle);
        c.setDescription(description);

        ajouter(c);
        return c;
    }

    public Categorie trouver(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        Categorie c = this.categories.get(id);
        if (c == null) {
            throw new NoSuchElementException("Catégorie introuvable (ID: " + id + ").");
        }
        return c;
    }

    public void modifier(Categorie c) {
        valider(c);
        if (this.categories.replace(c.getId(), c) == null) {
            throw new NoSuchElementException("Modification impossible, catégorie introuvable (ID: " + c.getId() + ").");
        }
    }

    public void modifier(int id, String libelle, String description) {
        Categorie c = new Categorie();
        c.setId(id);
        c.setLibelle(libelle);
        c.setDescription(description);

        modifier(c);
    }

    public void supprimer(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        if (this.categories.remove(id) == null) {
            throw new NoSuchElementException("Suppression impossible, catégorie introuvable (ID: " + id + ").");
        }
    }

    public void supprimer(Categorie c) {
        if (c == null) {
            throw new IllegalArgumentException("La catégorie ne peut pas être null.");
        }
        supprimer(c.getId());
    }

    public int compter() {
        return this.categories.size();
    }

    public List<Categorie> lister() {
        return new ArrayList<>(this.categories.values());
    }
}
