package szpunarlauture.logiciel2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Classe AssocCreator qui est responsable de la conversion d'un fichier JSON
 * d'association caractère → touches en une Map<String, List<int[]>>.
 * Elle permet de récupérer les positions des touches associées à chaque caractère.
 */
public class AssocCreator implements AssocCreatorInterface {

    /**
     * Convertit un fichier JSON d'association caractère → touches en une Map<String, List<int[]>>.
     * Chaque entrée de la Map associe un caractère à une liste de positions sous la forme de paires [ligne, colonne].
     *
     * @param filePath Le chemin du fichier JSON à lire.
     *                 Le fichier doit être correctement formé avec des associations entre
     *                 caractères et leurs positions dans le format attendu.
     * @return Une Map contenant les associations entre caractères et leurs positions (ligne, colonne).
     *         La clé est le caractère, et la valeur est une liste de tableaux contenant les positions.
     * @throws IOException Si le fichier JSON est invalide, inaccessible ou mal formé.
     *                     Cela pourrait être causé par un problème de lecture du fichier ou une erreur de formatage JSON.
     */
    @Override
    public Map<String, List<int[]>> createAssocMap(String filePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        // Lecture du contenu JSON à partir du fichier
        JsonNode rootNode;
        try {
            rootNode = objectMapper.readTree(new File(filePath)); // Racine du JSON
        } catch (IOException e) {
            throw new IOException("Erreur lors de la lecture du fichier JSON à l'emplacement : " + filePath, e);
        }

        // Map pour stocker les associations entre caractères et leurs positions
        Map<String, List<int[]>> assocMap = new HashMap<>();

        // Parcours des éléments du JSON
        for (JsonNode entry : rootNode) {
            String character = entry.get("char").asText(); // Récupération du caractère
            JsonNode keylistArray = entry.get("keylist"); // Récupération de la liste de positions

            // Liste pour stocker les positions (ligne, colonne) associées à un caractère
            List<int[]> positionsList = new ArrayList<>();

            // Parcours du tableau de positions
            for (JsonNode positionNode : keylistArray) {
                int ligne = positionNode.get(0).asInt();
                int colonne = positionNode.get(1).asInt();
                positionsList.add(new int[]{ligne, colonne});
            }

            // Ajout à la map
            assocMap.put(character, positionsList);
        }

        return assocMap;
    }
}