/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.Employe;

/**
 *
 * @author danielson
 */
public class EmployeService {

    private static EmployeService instance;
    private List<Employe> liste;

    private EmployeService() {
        liste = new ArrayList<>();
    }

    public static synchronized EmployeService getInstance() {
        if (instance == null) {
            instance = new EmployeService();
        }
        return instance;
    }

    public void ajouter(Employe e) {
        if (e == null) {
            throw new IllegalArgumentException("Employe null.");
        }
        this.liste.add(e);
    }

    public Employe ajouter(long id, String nom, String prenom) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        Employe e = new Employe();
        e.setId(id);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(LocalDate.MIN);

        ajouter(e);
        return e;
    }

    public Employe trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        for (Employe e : liste) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new NoSuchElementException("Employe introuvable (ID: " + id + ").");
    }

    public void modifier(Employe e) {
        if (e == null) {
            throw new IllegalArgumentException("Employe null.");
        }

        int index = liste.indexOf(e);
        if (index != -1) {
            this.liste.set(index, e);
        } else {
            throw new NoSuchElementException("Modification impossible (ID: " + e.getId() + ").");
        }
    }

    public void modifier(long id, String nom, String prenom) {
        Employe e = trouver(id);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(LocalDate.MIN);

    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        Employe e = trouver(id);
        this.supprimer(e);
    }

    public void supprimer(Employe e) {
        if (e == null) {
            throw new IllegalArgumentException("Employe null.");
        }
        boolean supprime = liste.remove(e);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible (ID: " + e.getId() + ").");
        }
    }

    public int compter() {
        return this.liste.size();
    }

    public List<Employe> lister() {
        return this.liste;
    }
}
