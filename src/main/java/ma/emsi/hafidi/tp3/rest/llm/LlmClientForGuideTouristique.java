package ma.emsi.hafidi.tp3.rest.llm;

import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Duration;

@ApplicationScoped
public class LlmClientForGuideTouristique {
    private final GuideTouristique assistant = creerAssistant();

    public String demanderInformations(String lieu, int nombre) {
        if (assistant == null) {
            throw new IllegalStateException("La variable GEMINI_KEY est absente.");
        }
        return assistant.informations("Ville ou pays : " + lieu + "\nNombre de lieux à visiter : " + nombre);
    }

    private GuideTouristique creerAssistant() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            return null;
        }

        var modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.2)
                .timeout(Duration.ofSeconds(45))
                .maxRetries(2)
                .responseFormat(ResponseFormat.JSON)
                .build();
        return AiServices.builder(GuideTouristique.class).chatModel(modele).build();
    }
}
