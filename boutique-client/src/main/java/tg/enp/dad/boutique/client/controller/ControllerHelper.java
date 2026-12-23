package tg.enp.dad.boutique.client.controller;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.function.Supplier;

/**
 *
 * @author dathub
 */
public final class ControllerHelper {

    private ControllerHelper() {
    }

    // Pour les méthodes qui retournent un résultat (lister, trouver, compter)
    public static <T> T executer(Supplier<T> action) {
        try {
            return action.get();
        } catch (WebApplicationException e) {
            throw new RuntimeException(messageErreur(e), e);
        } catch (ProcessingException e) {
            throw new RuntimeException("Impossible de joindre le serveur.", e);
        }
    }

    // Pour les méthodes void (ajouter, modifier, supprimer)
    public static void executer(Runnable action) {
        try {
            action.run();
        } catch (WebApplicationException e) {
            throw new RuntimeException(messageErreur(e), e);
        } catch (ProcessingException e) {
            throw new RuntimeException("Impossible de joindre le serveur.", e);
        }
    }

        private static String messageErreur(WebApplicationException e) {
        return e.getMessage();
    }
}
