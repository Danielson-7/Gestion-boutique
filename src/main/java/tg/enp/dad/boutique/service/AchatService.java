/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.Achat;
import java.time.LocalDate;
import tg.enp.dad.boutique.Client;

/**
 *
 * @author danielson
 */
public class AchatService {

    private static AchatService instance;
    private List<Achat> liste;

    private AchatService() {
        liste = new ArrayList<>();
    }

    public static synchronized AchatService getInstance() {
        if (instance == null) {
            instance = new AchatService();
        }
        return instance;
    }

    public void ajouter(Achat a) {
        if (a == null) {
            throw new IllegalArgumentException("Achat null.");
        }
        this.liste.add(a);
    }

    public Achat ajouter(long id, LocalDate dateAchat, Client client) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        Achat a = new Achat();
        a.setId(id);
        a.setDateAchat(dateAchat);
        a.setClient(client);

        ajouter(a);
        return a;
    }

    public Achat trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        for (Achat a : liste) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new NoSuchElementException("Achat introuvable (ID: " + id + ").");
    }

    public void modifier(Achat a) {
        if (a == null) {
            throw new IllegalArgumentException("Achat null.");
        }

        int index = liste.indexOf(a);
        if (index != -1) {
            liste.set(index, a);
        } else {
            throw new NoSuchElementException("Modification impossible (ID: " + a.getId() + ").");
        }
    }

    public void modifier(long id, LocalDate dateAchat, Client client) {
        Achat a = trouver(id);
        a.setDateAchat(dateAchat);
        a.setClient(client);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        Achat a = trouver(id);
        this.supprimer(a);
    }

    public void supprimer(Achat a) {
        if (a == null) {
            throw new IllegalArgumentException("Achat null.");
        }

        boolean supprime = liste.remove(a);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible (ID: " + a.getId() + ").");
        }
    }

    public int compter() {
        return liste.size();
    }

    public List<Achat> lister() {
        return this.liste;
    }
}
