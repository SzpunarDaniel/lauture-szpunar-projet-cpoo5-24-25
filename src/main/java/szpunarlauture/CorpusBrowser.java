package szpunarlauture;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class CorpusBrowser implements CorpusBrowserInterface {
    private final Map<String, String> iterations = new HashMap<>(); //Map qui permet de stocker les données à écrire dans le json

    public Map<String, String> getIterations() {
        return iterations;
    }

    /**browseCorpus permet de parcourir le répertoire des corpus et appeler les fonctions nécessaires pour remplir les données et les écrire dans le json */
    @Override
    public void browseCorpus() {
        File folder = new File("src/main/java/szpunarlauture/corpus"); //Répertoire contenant tout les fichiers textes servant de corpus
        File[] textFiles = folder.listFiles(); //Liste des fichiers
        if (textFiles != null) { //Si il n'y a pas eu de problème  dans la lecture du répertoire
            for (File file : textFiles) { //Pour tout les fichiers
                TextAnalyzer.analyzeFile(file, iterations); //Rempli la map servant de données des n-grammes
            }
        }
        DataExporter.exportToJson(iterations, "src/main/java/szpunarlauture/output.json"); //Ecrit les données dans le json
    }
}

