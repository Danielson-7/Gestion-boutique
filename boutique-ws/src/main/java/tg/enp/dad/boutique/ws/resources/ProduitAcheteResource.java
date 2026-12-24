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
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.service.ProduitAcheteService;

/**
 *
 * @author dathub
 */
@Path("/produits-achetes")
public class ProduitAcheteResource {

    private final ProduitAcheteService service = ProduitAcheteService.getInstance();

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(ProduitAchete pa) {
        this.service.ajouter(pa);
        return Response
                .status(Response.Status.CREATED).build();
    }

    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response modifier(ProduitAchete pa) {
        this.service.modifier(pa);
        return Response
                .ok()
                .build();
    }

    @DELETE
    @Path("/{idAchat}/{idProduit}")
    public Response supprimer(@PathParam("idAchat") long idAchat, @PathParam("idProduit") long idProduit) {
        this.service.supprimer(idAchat, idProduit);
        return Response
                .noContent()
                .build();
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Path("/{idAchat}/{idProduit}")
    public Response trouver(@PathParam("idAchat") long idAchat, @PathParam("idProduit") long idProduit) {
        ProduitAchete pa = this.service.trouver(idAchat, idProduit);
        return Response
                .ok(pa)
                .build();
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<ProduitAchete> lister() {
        return this.service.lister();
    }

    @GET
    @Path("/compter")
    @Produces(MediaType.TEXT_PLAIN)
    public int compter() {
        return this.service.compter();
    }
}
