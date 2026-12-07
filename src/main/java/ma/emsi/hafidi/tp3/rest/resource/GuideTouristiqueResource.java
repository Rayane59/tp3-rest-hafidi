package ma.emsi.hafidi.tp3.rest.resource;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.hafidi.tp3.rest.llm.LlmClientForGuideTouristique;

import java.io.StringReader;

@Path("/guide")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
public class GuideTouristiqueResource {
    @Inject
    private LlmClientForGuideTouristique client;

    /**
     * Donne des idées de visites et le prix moyen d'un repas pour le lieu demandé.
     *
     * @param lieu nom de la ville ou du pays
     * @param nb nombre de visites demandé, deux par défaut
     * @return objet JSON contenant la destination, les endroits et le prix d'un repas
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String lieu,
                                     @DefaultValue("2") @QueryParam("nb") String nb) {
        int nombre;
        try {
            nombre = Integer.parseInt(nb);
        } catch (NumberFormatException e) {
            return erreur(Response.Status.BAD_REQUEST, "Le paramètre nb doit être un entier positif.");
        }
        if (nombre < 1) {
            return erreur(Response.Status.BAD_REQUEST, "Le paramètre nb doit être un entier positif.");
        }
        if (lieu.isBlank()) {
            return erreur(Response.Status.BAD_REQUEST, "Indiquez une ville ou un pays.");
        }
        try {
            String reponse = client.demanderInformations(lieu, nombre);
            try (var lecteur = Json.createReader(new StringReader(reponse))) {
                JsonObject objet = lecteur.readObject();
                if (!formatValide(objet, nombre)) {
                    return erreur(Response.Status.BAD_GATEWAY, "Gemini a renvoyé des données incomplètes.");
                }
                return Response.ok(objet).build();
            }
        } catch (IllegalStateException e) {
            return erreur(Response.Status.SERVICE_UNAVAILABLE, "Le service Gemini est indisponible.");
        } catch (RuntimeException e) {
            return erreur(Response.Status.BAD_GATEWAY, "Impossible de récupérer les informations de Gemini.");
        }
    }

    private boolean formatValide(JsonObject objet, int nombre) {
        var endroits = objet.getJsonArray("endroits_a_visiter");
        return objet.size() == 3 && endroits != null && endroits.size() == nombre
                && endroits.stream().allMatch(v -> v.getValueType() == JsonValue.ValueType.STRING)
                && !objet.getString("ville_ou_pays", "").isBlank()
                && !objet.getString("prix_moyen_repas", "").isBlank();
    }

    private Response erreur(Response.Status statut, String message) {
        return Response.status(statut).entity(Json.createObjectBuilder().add("erreur", message).build()).build();
    }
}
