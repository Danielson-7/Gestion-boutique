/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import tg.enp.dad.boutique.Employe;
/**
 *
 * @author danielson
 */  

public class EmployeService {

    private static EmployeService instance;
    private final Map<Long, Employe> employes;

    private EmployeService() {
        this.employes = new ConcurrentHashMap<>();
    }

    public static synchronized EmployeService getInstance() {
        if (instance == null) {
            instance = new EmployeService();
        }
        return instance;
    }

    private void valider(Employe e) {
        if (e == null) {
            throw new IllegalArgumentException("L'employé ne peut pas être null.");
        }
        if (e.getId() <= 0) {
            throw new IllegalArgumentException("ID invalide : " + e.getId());
        }
        if (e.getNom() == null || e.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé est obligatoire.");
        }
        if (e.getPrenom() == null || e.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom de l'employé est obligatoire.");
        }
        if (e.getDateNaissance() != null && e.getDateNaissance().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La date de naissance ne peut pas être dans le futur.");
        }
    }

    public void ajouter(Employe e) {
        valider(e);
        if (this.employes.putIfAbsent(e.getId(), e) != null) {
            throw new IllegalStateException("Un employé existe déjà avec l'ID : " + e.getId());
        }
    }

    public Employe ajouter(long id, String nom, String prenom, LocalDate dateNaissance) {
        Employe e = new Employe();
        e.setId(id);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(dateNaissance);

        ajouter(e);
        return e;
    }

    public Employe ajouter(long id, String nom, String prenom) {
        return ajouter(id, nom, prenom, null);
    }

    public Employe trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        Employe e = this.employes.get(id);
        if (e == null) {
            throw new NoSuchElementException("Employé introuvable (ID: " + id + ").");
        }
        return e;
    }

    public void modifier(Employe e) {
        valider(e);
        if (this.employes.replace(e.getId(), e) == null) {
            throw new NoSuchElementException("Modification impossible, employé introuvable (ID: " + e.getId() + ").");
        }
    }

    public void modifier(long id, String nom, String prenom, LocalDate dateNaissance) {
        Employe e = new Employe();
        e.setId(id);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(dateNaissance);

        modifier(e);
    }

    public void modifier(long id, String nom, String prenom) {
        Employe existant = trouver(id);
        modifier(id, nom, prenom, existant.getDateNaissance());
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        if (this.employes.remove(id) == null) {
            throw new NoSuchElementException("Suppression impossible, employé introuvable (ID: " + id + ").");
        }
    }

    public void supprimer(Employe e) {
        if (e == null) {
            throw new IllegalArgumentException("L'employé ne peut pas être null.");
        }
        supprimer(e.getId());
    }

    public int compter() {
        return this.employes.size();
    }

    public List<Employe> lister() {
        return new ArrayList<>(this.employes.values());
    }
}
