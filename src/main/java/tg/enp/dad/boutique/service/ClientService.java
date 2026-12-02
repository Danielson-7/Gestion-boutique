/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import tg.enp.dad.boutique.Client;

/**
 *
 * @author danielson
 */
public class ClientService {

    private static ClientService instance;
    private List<Client> liste;

    private ClientService() {
        liste = new ArrayList<>();
    }

    public static synchronized ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }
        return instance;
    }

    public void ajouter(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Client null.");
        }
        this.liste.add(c);
    }

    public Client ajouter(long id, String nom, String prenom) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        Client c = new Client();
        c.setId(id);
        c.setNom(nom);
        c.setPrenom(prenom);

        ajouter(c);
        return c;
    }

    public Client trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }
        for (Client c : liste) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new NoSuchElementException("Client introuvable (ID: " + id + ").");
    }

    public void modifier(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Client null.");
        }

        int index = liste.indexOf(c);
        if (index != -1) {
            liste.set(index, c);
        } else {
            throw new NoSuchElementException("Modification impossible (ID: " + c.getId() + ").");
        }
    }

    public void modifier(long id, String nom, String prenom) {
        Client c = trouver(id);

        c.setNom(nom);
        c.setPrenom(prenom);

    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide.");
        }

        Client c = trouver(id);
        this.supprimer(c);
    }

    public void supprimer(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Client null.");
        }

        boolean supprime = liste.remove(c);
        if (!supprime) {
            throw new NoSuchElementException("Suppression impossible (ID: " + c.getId() + ").");
        }
    }

    public int compter() {
        return liste.size();
    }

    public List<Client> lister() {
        return this.liste;
    }
}
