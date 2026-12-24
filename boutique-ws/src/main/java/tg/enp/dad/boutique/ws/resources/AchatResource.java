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
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.service.AchatService;

/**
 *
 * @author dathub
 */
@Path("/achats")
public class AchatResource {

    private final AchatService service = AchatService.getInstance();

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(Achat a) {
        this.service.ajouter(a);
        return Response
                .status(Response.Status.CREATED).build(); 
    }

    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response modifier(Achat a) {
        this.service.modifier(a);
        return Response.ok().build(); 
    }

    @DELETE
    @Path("/{id}")
    public Response supprimer(@PathParam("id") long id) {
        this.service.supprimer(id);
        return Response.noContent().build(); 
    }

    @GET
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("id") long id) {
        Achat a = this.service.trouver(id);
        return Response.ok(a).build(); 
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Achat> lister() {
        return this.service.lister(); 
    }

    @GET
    @Path("/compter")
    @Produces(MediaType.TEXT_PLAIN)
    public int compter() {
        return this.service.compter(); 
    }
}
