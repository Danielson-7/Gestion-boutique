/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.Categorie;

/**
 *
 * @author danielson
 */
public class CategorieService {

    private static CategorieService instance;
    private List<Categorie> liste;

    private CategorieService() {
        liste = new ArrayList<>();
    }

    public static synchronized CategorieService getInstance() {
        if (instance == null) {
            instance = new CategorieService();
        }
        return instance;
    }

    public void ajouter(Categorie c) {
        if (c == null) {
            throw new IllegalArgumentException("Categorie null.");
        }
        this.liste.add(c);
    }

    public Categorie ajouter(int id, String libelle, String description) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        Categorie c = new Categorie();
        c.setId(id);
        c.setLibelle(libelle);
        c.setDescription(description);

        ajouter(c);
        return c;
    }

    public Categorie trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        for (Categorie c : liste) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new NoSuchElementException("Categorie introuvable (ID: " + id + ").");
    }

    public void modifier(Categorie c) {
        if (c == null) {
            throw new IllegalArgumentException("Categorie null.");
        }

        int index = liste.indexOf(c);
        if (index != -1) {
            liste.set(index, c);
        } else {
            throw new NoSuchElementException("Modification impossible (ID: " + c.getId() + ").");
        }
    }

    public void modifier(long id, String libelle,String description) {
        Categorie c = trouver(id);
        c.setLibelle(libelle);
        c.setDescription(description);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        Categorie c = trouver(id);
        this.supprimer(c);
    }

    public void supprimer(Categorie c) {
        if (c == null) {
            throw new IllegalArgumentException("Categorie null.");
        }
        boolean supprime = liste.remove(c);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible (ID: " + c.getId() + ").");
        }
    }

    public int compter() {
        return liste.size();
    }

    public List<Categorie> lister() {
        return this.liste;
    }
}
