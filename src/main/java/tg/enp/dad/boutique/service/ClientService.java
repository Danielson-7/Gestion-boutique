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
import tg.enp.dad.boutique.Client;

/**
 *
 * @author danielson
 */
public class ClientService {

    private static ClientService instance;
    private final Map<Long, Client> clients;

    private ClientService() {
        this.clients = new ConcurrentHashMap<>();
    }

    public static synchronized ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }
        return instance;
    }

    private void valider(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }
        if (c.getId() <= 0) {
            throw new IllegalArgumentException("ID invalide : " + c.getId());
        }
        if (c.getNom() == null || c.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire.");
        }
        if (c.getPrenom() == null || c.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom du client est obligatoire.");
        }
    }

    public void ajouter(Client c) {
        valider(c);
        if (this.clients.putIfAbsent(c.getId(), c) != null) {
            throw new IllegalStateException("Un client existe déjà avec l'ID : " + c.getId());
        }
    }

    public Client ajouter(long id, String nom, String prenom) {
        Client c = new Client();
        c.setId(id);
        c.setNom(nom);
        c.setPrenom(prenom);

        ajouter(c);
        return c;
    }

    public Client trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        Client c = this.clients.get(id);
        if (c == null) {
            throw new NoSuchElementException("Client introuvable (ID: " + id + ").");
        }
        return c;
    }

    public void modifier(Client c) {
        valider(c);
        if (this.clients.replace(c.getId(), c) == null) {
            throw new NoSuchElementException("Modification impossible, client introuvable (ID: " + c.getId() + ").");
        }
    }

    public void modifier(long id, String nom, String prenom) {
        Client c = new Client();
        c.setId(id);
        c.setNom(nom);
        c.setPrenom(prenom);

        modifier(c);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        if (this.clients.remove(id) == null) {
            throw new NoSuchElementException("Suppression impossible, client introuvable (ID: " + id + ").");
        }
    }

    public void supprimer(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }
        supprimer(c.getId());
    }

    public int compter() {
        return this.clients.size();
    }

    public List<Client> lister() {
        return new ArrayList<>(this.clients.values());
    }
}