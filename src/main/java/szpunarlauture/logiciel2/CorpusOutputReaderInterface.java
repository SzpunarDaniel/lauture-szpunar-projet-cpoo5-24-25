package szpunarlauture.logiciel2;

import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Interface permettant de lire un corpus à partir d'un fichier JSON
 * et de renvoyer une carte (Map) contenant des paires clé-valeur,
 * où la clé est une chaîne de caractères et la valeur est un entier.
 *
 * L'interface définit une méthode pour lire un fichier JSON contenant
 * des données de corpus et retourner ces données sous forme de map.
 */
public interface CorpusOutputReaderInterface {

    /**
     * Lit un fichier JSON représentant un corpus et retourne une map
     * contenant des paires de données clé-valeur.
     *
     * @param jsonFile Le fichier JSON à lire, contenant les données du corpus.
     * @return Une Map où chaque clé est une chaîne de caractères et la valeur
     *         est un entier associé.
     * @throws IOException Si une erreur survient lors de la lecture du fichier.
     */
    Map<String, Integer> readCorpus(File jsonFile) throws IOException;
}