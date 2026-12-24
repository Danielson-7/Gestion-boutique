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
import tg.enp.dad.boutique.ProduitAchete;

/**
 *
 * @author dathub
 */
public class ProduitAcheteClient {

    private static final String URL = "http://localhost:8080/boutique-ws/rs";
    private static ProduitAcheteClient instance;
    private final Client client;

    private ProduitAcheteClient() {
        this.client = ClientBuilder.newClient();
    }

    public static synchronized ProduitAcheteClient getInstance() {
        if (instance == null) {
            instance = new ProduitAcheteClient();
        }
        return instance;
    }

    public void ajouter(ProduitAchete pa) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes")
                .request()
                .post(Entity.entity(pa, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200 && response.getStatus() != 201) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void modifier(ProduitAchete pa) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes")
                .request()
                .put(Entity.entity(pa, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void supprimer(long idAchat, long idProduit) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes")
                .path(String.valueOf(idAchat))
                .path(String.valueOf(idProduit))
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

    public ProduitAchete trouver(long idAchat, long idProduit) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes")
                .path(String.valueOf(idAchat))
                .path(String.valueOf(idProduit))
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(ProduitAchete.class);
        }
    }

    public int compter() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes/compter")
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

    public List<ProduitAchete> lister() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/produits-achetes")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(new GenericType<List<ProduitAchete>>() {
            });
        }
    }
}
