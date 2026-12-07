package ma.emsi.hafidi.tp3.rest.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/guide")
public class GuideTouristiqueResource {
    /**
     * Retourne le lieu fourni dans l'URL sous la forme d'un tableau JSON.
     *
     * @param lieu nom de la ville ou du pays
     * @return tableau contenant le nom reçu par la ressource
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String lieu) {
        return new String[]{lieu};
    }
}
