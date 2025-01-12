package szpunarlauture.logiciel2;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Interface définissant le contrat pour la création d'une map d'associations entre caractères et leurs positions dans un fichier JSON.
 * La méthode permet de lire un fichier JSON d'association et de convertir son contenu en une Map associant chaque caractère
 * à une liste de positions (sous la forme de paires [ligne, colonne]).
 */
public interface AssocCreatorInterface {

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
    Map<String, List<int[]>> createAssocMap(String filePath) throws IOException;
}
