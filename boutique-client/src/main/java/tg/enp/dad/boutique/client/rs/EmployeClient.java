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
import tg.enp.dad.boutique.Employe;

/**
 *
 * @author dathub
 */
public class EmployeClient {

    private static final String URL = "http://localhost:8080/boutique-ws/rs";
    private static EmployeClient instance;
    private final Client client;

    private EmployeClient() {
        this.client = ClientBuilder.newClient();
    }

    public static synchronized EmployeClient getInstance() {
        if (instance == null) {
            instance = new EmployeClient();
        }
        return instance;
    }

    public void ajouter(Employe e) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/employes")
                .request()
                .post(Entity.entity(e, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() != 200 && response.getStatus() != 201) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
        }
    }

    public void modifier(Employe e) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/employes")
                .request()
                .put(Entity.entity(e, MediaType.APPLICATION_JSON))) {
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
                .path("/employes")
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

    public Employe trouver(long id) throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/employes")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(Employe.class);
        }
    }

    public int compter() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/employes/compter")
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

    public List<Employe> lister() throws ProcessingException, WebApplicationException {
        try (Response response = client.target(URL)
                .path("/employes")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            if (response.getStatus() != 200) {
                 String detail = response.hasEntity()
                        ? response.readEntity(String.class)
                        : "HTTP " + response.getStatus();
                throw new WebApplicationException(detail, response.getStatus());
            }
            return response.readEntity(new GenericType<List<Employe>>() {
            });
        }
    }
}
