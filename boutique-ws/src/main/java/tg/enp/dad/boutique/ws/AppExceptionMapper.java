/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.ws;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dathub
 */
@Provider
public class AppExceptionMapper implements ExceptionMapper<Exception> {

    private static final Logger LOGGER = Logger.getLogger(AppExceptionMapper.class.getName());

    @Override
    public Response toResponse(Exception e) {
        if (e == null) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur interne du serveur.")
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
        if (e instanceof WebApplicationException we) {
            return we.getResponse();
        }

        Response.Status statut;
        String message = e.getMessage();

        if (e instanceof IllegalArgumentException) {
            statut = Response.Status.BAD_REQUEST; // 400
        } else if (e instanceof NoSuchElementException) {
            statut = Response.Status.NOT_FOUND; // 404
        } else if (e instanceof IllegalStateException) {
            statut = Response.Status.CONFLICT; // 409
        } else {
            LOGGER.log(Level.SEVERE, "Erreur serveur non gérée", e);
            statut = Response.Status.INTERNAL_SERVER_ERROR; // 500
            message = "Erreur interne du serveur.";
        }

        return Response.status(statut)
                .entity(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }
}
