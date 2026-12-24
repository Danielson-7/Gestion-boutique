/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.rs;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Client;

/**
 *
 * @author dathub
 */
public class ClientClient {

    private static final String URL = "http://localhost:8080/boutique-ws/rs";
    private static ClientClient instance;
    private final jakarta.ws.rs.client.Client client;

    private ClientClient() {
        this.client = ClientBuilder.newClient();
    }

    public static synchronized ClientClient getInstance() {
        if (instance == null) {
            instance = new ClientClient();
        }
        return instance;
    }

    public void ajouter(Client c) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/clients")
                .request()
                .post(Entity.entity(c, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200 && response.getStatus() != 201) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void modifier(Client c) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/clients")
                .request()
                .put(Entity.entity(c, MediaType.APPLICATION_JSON))) {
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
                .path("/clients")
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

    public Client trouver(long id) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/clients")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(Client.class);
        }
    }

    public int compter() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/clients/compter")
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

    public List<Client> lister() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/clients")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(new GenericType<List<Client>>() {
            });
        }
    }
}
