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
import tg.enp.dad.boutique.Achat;

/**
 *
 * @author dathub
 */
public class AchatClient {

    private static final String URL = "http://localhost:8080/boutique-ws/rs";
    private static AchatClient instance;
    private final Client client;

    private AchatClient() {
        this.client = ClientBuilder.newClient();
    }

    public static synchronized AchatClient getInstance() {
        if (instance == null) {
            instance = new AchatClient();
        }
        return instance;
    }

    public void ajouter(Achat a) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/achats")
                .request()
                .post(Entity.entity(a, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200 && response.getStatus() != 201) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void modifier(Achat a) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/achats")
                .request()
                .put(Entity.entity(a, MediaType.APPLICATION_JSON))) {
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
                .path("/achats")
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

    public Achat trouver(long id) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/achats")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(Achat.class);
        }
    }

    public int compter() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/achats/compter")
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

    public List<Achat> lister() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/achats")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(new GenericType<List<Achat>>() {
            });
        }
    }
}
