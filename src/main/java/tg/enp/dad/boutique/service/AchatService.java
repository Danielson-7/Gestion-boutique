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
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.Client;

/**
 *
 * @author danielson
 */
public class AchatService {

    private static AchatService instance;
    private final Map<Long, Achat> achats;

    private AchatService() {
        this.achats = new ConcurrentHashMap<>();
    }

    public static synchronized AchatService getInstance() {
        if (instance == null) {
            instance = new AchatService();
        }
        return instance;
    }

    private void valider(Achat a) {
        if (a == null) {
            throw new IllegalArgumentException("L'achat ne peut pas être null.");
        }
        if (a.getId() <= 0) {
            throw new IllegalArgumentException("ID invalide : " + a.getId());
        }
        if (a.getDateAchat() == null) {
            throw new IllegalArgumentException("La date d'achat est obligatoire.");
        }
        if (a.getClient() == null) {
            throw new IllegalArgumentException("Le client est obligatoire pour un achat.");
        }
    }

    public void ajouter(Achat a) {
        valider(a);
        if (this.achats.putIfAbsent(a.getId(), a) != null) {
            throw new IllegalStateException("Un achat existe déjà avec l'ID : " + a.getId());
        }
    }

    public Achat ajouter(long id, LocalDate dateAchat, Client client) {
        Achat a = new Achat();
        a.setId(id);
        a.setDateAchat(dateAchat);
        a.setClient(client);

        ajouter(a);
        return a;
    }

    public Achat trouver(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        Achat a = this.achats.get(id);
        if (a == null) {
            throw new NoSuchElementException("Achat introuvable (ID: " + id + ").");
        }
        return a;
    }

    public void modifier(Achat a) {
        valider(a);
        if (this.achats.replace(a.getId(), a) == null) {
            throw new NoSuchElementException("Modification impossible, achat introuvable (ID: " + a.getId() + ").");
        }
    }

    public void modifier(long id, LocalDate dateAchat, Client client) {
        Achat a = new Achat();
        a.setId(id);
        a.setDateAchat(dateAchat);
        a.setClient(client);

        modifier(a);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide : " + id);
        }
        if (this.achats.remove(id) == null) {
            throw new NoSuchElementException("Suppression impossible, achat introuvable (ID: " + id + ").");
        }
    }

    public void supprimer(Achat a) {
        if (a == null) {
            throw new IllegalArgumentException("L'achat ne peut pas être null.");
        }
        supprimer(a.getId());
    }

    public int compter() {
        return this.achats.size();
    }

    public List<Achat> lister() {
        return new ArrayList<>(this.achats.values());
    }
}
