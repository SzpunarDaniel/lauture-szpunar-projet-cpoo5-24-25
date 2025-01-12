package szpunarlauture.logiciel2;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Classe principale pour évaluer le corpus.
 * Cette classe appelle les classes AssocCreator, AssocEvaluator et
 * évalue un corpus de textes en analysant les associations, les claviers
 * et en calculant un score d'évaluation.
 */
public class EvaluatorMain {

    /**
     * Méthode principale de l'application.
     *
     * Cette méthode initialise les chemins vers les fichiers nécessaires,
     * crée une carte d'associations à l'aide de AssocCreator, puis évalue
     * le score du corpus de textes avec l'outil AssocEvaluator. Le score
     * calculé est ensuite affiché à la sortie standard.
     *
     * @param args Les arguments de ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Création de l'instance d'AssocCreator pour gérer les associations
        AssocCreator creator = new AssocCreator();

        // Définition des chemins d'accès aux fichiers nécessaires
        String assocFilePath = "src/main/java/szpunarlauture/keyboards/association.json";
        String keyboardFilePath = "src/main/java/szpunarlauture/keyboards/keyboard.json";
        String corpusDirPath = "src/main/java/szpunarlauture/corpus";
        String jsonFilePath = "src/main/java/szpunarlauture/corpus_analysis.json";

        try {
            // Création de la carte d'associations en lisant le fichier JSON
            Map<String, List<int[]>> assocMap = creator.createAssocMap(assocFilePath);

            // Initialisation de l'évaluateur d'associations avec les fichiers nécessaires
            AssocEvaluator evaluator = new AssocEvaluator(assocMap, jsonFilePath, keyboardFilePath, corpusDirPath);

            // Calcul du score d'évaluation pour le corpus
            double score = evaluator.evaluate();

            // Affichage du score de l'évaluation
            System.out.println("Score pour ce corpus de textes : " + score);

        } catch (IOException e) {
            // Gestion des erreurs d'entrée/sortie
            throw new RuntimeException(e);
        }
    }
}
