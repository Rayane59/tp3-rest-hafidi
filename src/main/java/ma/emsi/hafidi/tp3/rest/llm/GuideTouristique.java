package ma.emsi.hafidi.tp3.rest.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {
    @SystemMessage("""
            Tu es un guide touristique. Pour la ville ou le pays demandé, indique des endroits
            à visiter et le prix moyen estimé d'un repas dans la devise locale.
            Donne exactement le nombre d'endroits demandé.
            Réponds uniquement avec un objet JSON, sans Markdown, avec exactement ces champs :
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["nom du premier endroit", "nom du deuxième endroit"],
              "prix_moyen_repas": "prix suivi du code de la devise locale"
            }
            """)
    String informations(String demande);
}
