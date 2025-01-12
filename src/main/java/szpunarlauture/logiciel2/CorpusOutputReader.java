package szpunarlauture.logiciel2;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CorpusOutputReader {

    /**
     * Lit un fichier JSON de corpus et extrait une map des n-grammes associés à leur fréquence.
     *
     * @param jsonFile Le fichier JSON du corpus.
     * @return Une map associant chaque n-gramme à sa fréquence.
     * @throws IOException Si un problème survient lors de la lecture du fichier.
     */
    public Map<String, Integer> readCorpus(File jsonFile) throws IOException {
        Map<String, Integer> corpusMap = new HashMap<>();  // Map pour stocker les n-grammes et leurs fréquences

        ObjectMapper objectMapper = new ObjectMapper(); // Crée un ObjectMapper pour lire le fichier JSON

        JsonNode rootNode = objectMapper.readTree(jsonFile); // Charge le JSON dans un JsonNode

        if (rootNode.isObject()) { // Vérifie si la racine est un objet JSON
            JsonNode ngramsNode = rootNode.get("ngrams"); // Extrait le nœud "ngrams" du JSON
            if (ngramsNode != null && ngramsNode.isObject()) {
                ngramsNode.fields().forEachRemaining(entry -> {
                    String nGram = entry.getKey();
                    int frequency = entry.getValue().asInt();
                    corpusMap.put(nGram, frequency);  // Ajoute le n-gramme et sa fréquence à la map
                });
            }
        }

        return corpusMap;
    }
}