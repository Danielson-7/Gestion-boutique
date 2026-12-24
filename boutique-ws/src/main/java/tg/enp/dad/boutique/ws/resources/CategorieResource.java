/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.ws.resources;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.service.CategorieService;

/**
 *
 * @author dathub
 */
@Path("/categories")
public class CategorieResource {

    private final CategorieService service = CategorieService.getInstance();

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(Categorie c) {
        this.service.ajouter(c);
        return Response.status(Response.Status.CREATED).build(); // Renvoie 201
    }

    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response modifier(Categorie c) {
        this.service.modifier(c);
        return Response.ok().build(); 
    }

    @DELETE
    @Path("/{id}")
    public Response supprimer(@PathParam("id") int id) {
        this.service.supprimer(id);
        return Response.noContent().build(); 
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Path("/{id}")
    public Response trouver(@PathParam("id") int id) {
        Categorie c = this.service.trouver(id);
        return Response.ok(c).build(); 
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Categorie> lister() {
        return this.service.lister(); 
    }

    @GET
    @Path("/compter")
    @Produces(MediaType.TEXT_PLAIN)
    public int compter() {
        return this.service.compter(); 
    }
}
