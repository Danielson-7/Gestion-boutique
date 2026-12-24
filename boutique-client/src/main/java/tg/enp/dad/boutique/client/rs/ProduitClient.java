/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.rs;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author dathub
 */
public class ProduitClient {

    private static final String URL = "http://localhost:8080/boutique-ws/rs";
    private static ProduitClient instance;
    private final Client client;

    private ProduitClient() {
        this.client = ClientBuilder.newClient();
    }

    public static synchronized ProduitClient getInstance() {
        if (instance == null) {
            instance = new ProduitClient();
        }
        return instance;
    }

    public void ajouter(Produit p) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits")
                .request()
                .post(Entity.entity(p, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200 && response.getStatus() != 201) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void modifier(Produit p) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits")
                .request()
                .put(Entity.entity(p, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void supprimer(long id) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits")
                .path(String.valueOf(id))
                .request()
                .delete()) {
            if (response.getStatus() != 200 && response.getStatus() != 204) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public Produit trouver(long id) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(Produit.class);
        }
    }

    public int compter() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits/compter")
                .request(MediaType.TEXT_PLAIN)
                .get()) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(Integer.class);
        }
    }

    public List<Produit> lister() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(new GenericType<List<Produit>>() {
            });
        }
    }
}
