package szpunarlauture.logiciel2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import szpunarlauture.logiciel1.AnalyzerMain;

/**
 * Classe AssocEvaluator : Évalue les n-grammes d'un fichier JSON en fonction de l'association des touches.
 * Cette classe calcule un score d'évaluation basé sur les mouvements des touches associées à chaque n-gramme.
 *
 * L'idée est de convertir un n-gramme en un ensemble de touches et d'évaluer les mouvements associés à ces touches,
 * avant de retourner un score moyen pondéré.
 */
public class AssocEvaluator implements AssocEvaluatorInterface {

    private final Map<String, List<int[]>> keyAssociations;  // Map des caractères à leurs coordonnées de touches
    private final String jsonOutputPath;                     // Chemin du fichier JSON de sortie
    private final String keyboardPath;                       // Chemin du fichier JSON décrivant le clavier
    private final String folderPath;                         // Chemin du dossier contenant les fichiers à analyser

    /**
     * Constructeur d'AssocEvaluator.
     *
     * @param keyAssociations La map des caractères et de leurs coordonnées de touches.
     * @param jsonOutputPath Le chemin du fichier JSON où les résultats seront sauvegardés.
     * @param keyboardPath Le chemin du fichier JSON décrivant les touches du clavier.
     * @param folderPath Le chemin du répertoire contenant les fichiers à analyser.
     */
    public AssocEvaluator(Map<String, List<int[]>> keyAssociations, String jsonOutputPath, String keyboardPath, String folderPath) {
        this.keyAssociations = keyAssociations;
        this.jsonOutputPath = jsonOutputPath;
        this.keyboardPath = keyboardPath;
        this.folderPath = folderPath;
    }

    /**
     * Évalue les n-grammes en fonction de l'association des touches et des mouvements associés.
     *
     * @return Le score total de l'évaluation, calculé comme une moyenne pondérée des scores des n-grammes.
     * @throws IOException Si une erreur se produit lors de la lecture des fichiers ou du traitement JSON.
     */
    @Override
    public double evaluate() throws IOException {
        File toEvaluate = handleOutput(); // Récupère ou génère le fichier JSON à analyser

        // Charge le corpus et la map du clavier
        CorpusOutputReader corpusReader = new CorpusOutputReader();
        Map<String, Integer> corpusMap = corpusReader.readCorpus(toEvaluate);
        Map<Pair, Integer> keyboardMap = parseJsonToHashMap();

        double totalScore = 0.0; // Score global de l'évaluation
        int totalOccurrences = 0; // Nombre total d'occurrences des n-grammes

        // Évalue chaque n-gramme du corpus
        for (Map.Entry<String, Integer> entry : corpusMap.entrySet()) {
            String nGram = entry.getKey();
            int frequency = entry.getValue();
            totalOccurrences += frequency;

            // Convertir le n-gramme en une liste de touches
            ArrayList<Key> keys = convertToKeys(nGram, keyboardMap);

            // Évaluer le mouvement associé aux touches du n-gramme
            MovementEvaluator evaluator = new MovementEvaluator(keys);
            totalScore += evaluator.evaluate() * frequency;
        }

        // Retourne le score moyen pondéré des n-grammes
        return totalOccurrences > 0 ? totalScore / totalOccurrences : 0.0;
    }

    /**
     * Gère la récupération du fichier de sortie (output JSON) ou en génère un si nécessaire.
     *
     * @return Le fichier JSON à analyser.
     */
    protected File handleOutput() {
        File jsonFile = new File(jsonOutputPath);
        if (jsonFile.exists()) {
            File folder = new File(folderPath);
            List<String> fileNames = new ArrayList<>();
            if (folder.exists() && folder.isDirectory()) {
                File[] textFiles = folder.listFiles();
                if (textFiles != null) {
                    for (File file : textFiles) {
                        fileNames.add(file.getName());
                    }
                }
            } else {
                System.err.println("Le répertoire 'corpus' est introuvable.");
                return null;
            }

            // Lire et vérifier le contenu du fichier JSON
            try {
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(jsonFile);
                List<String> jsonFileNames = new ArrayList<>();
                JsonNode filesNode = rootNode.get("files");
                if (filesNode != null && filesNode.isArray()) {
                    for (JsonNode file : filesNode) {
                        jsonFileNames.add(file.asText());
                    }
                }

                Collections.sort(fileNames);
                Collections.sort(jsonFileNames);

                // Comparer les fichiers du répertoire avec ceux listés dans le JSON
                if (fileNames.equals(jsonFileNames)) {
                    return jsonFile;
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
                return null;
            }
        }

        // Si nécessaire, réévaluer le corpus
        String[] args = {folderPath, jsonOutputPath};
        AnalyzerMain.main(args);
        return new File(jsonOutputPath);
    }

    /**
     * Convertit un n-gramme en une liste de touches en fonction des positions des touches.
     *
     * @param nGram Le n-gramme à convertir.
     * @param keyboardMap La map des positions des touches du clavier.
     * @return La liste des touches correspondantes aux positions.
     */
    protected ArrayList<Key> convertToKeys(String nGram, Map<Pair, Integer> keyboardMap) {
        ArrayList<Key> keys = new ArrayList<>();
        for (char c : nGram.toCharArray()) {
            char replacement = replaceChar(c);
            List<int[]> coordinates = keyAssociations.get(String.valueOf(replacement));
            if (coordinates != null && !coordinates.isEmpty()) {
                for (int[] coord : coordinates) {
                    int doigt = keyboardMap.get(new Pair(coord[0], coord[1]));
                    keys.add(new Key(coord[0], coord[1], doigt));
                }
            } else {
                keys.add(InexistantKey.getInstance().getNullkey()); // Utilise la clé inexistante
            }
        }

        if (keys.isEmpty()) {
            System.out.println("Le n-gramme est vide ou invalide : " + nGram);
        }

        return keys;
    }

    /**
     * Remplace certains caractères spéciaux par des caractères standards pour la conversion en touches.
     *
     * @param c Le caractère à remplacer.
     * @return Le caractère standardisé.
     */
    protected char replaceChar(char c) {
        return switch (c) {
            case '‘', '’' -> '\'';  // Guillemet simple
            case '“', '”', '«', '»' -> '\"'; // Guillemet double
            case '—' -> '-'; // Tiret long
            default -> c;
        };
    }

    /**
     * Parse le fichier JSON du clavier pour en extraire la map des positions de touches.
     *
     * @return La map des positions des touches.
     * @throws IOException Si le fichier JSON est invalide ou inaccessible.
     */
    private Map<Pair, Integer> parseJsonToHashMap() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File jsonFile = new File(keyboardPath);

        if (!jsonFile.exists()) {
            throw new IOException("Le fichier spécifié n'existe pas : " + keyboardPath);
        }

        JsonNode rootNode = objectMapper.readTree(jsonFile);
        Map<Pair, Integer> keyMap = new HashMap<>();
        JsonNode keysNode = rootNode.get("keys");

        if (keysNode != null && keysNode.isArray()) {
            for (JsonNode keyNode : keysNode) {
                int ligne = keyNode.get("ligne").asInt();
                int colonne = keyNode.get("colonne").asInt();
                int doigt = keyNode.get("doigt").asInt();
                Pair position = new Pair(ligne, colonne);
                keyMap.put(position, doigt);
            }
        } else {
            throw new IOException("Le fichier JSON ne contient pas de noeud 'keys' ou le noeud n'est pas un tableau.");
        }

        return keyMap;
    }

    /**
     * Enregistre une paire (ligne, colonne) pour les positions des touches.
     * La classe Pair est une structure immuable qui représente une position sur un clavier.
     */
    protected record Pair(int ligne, int colonne) {}
}