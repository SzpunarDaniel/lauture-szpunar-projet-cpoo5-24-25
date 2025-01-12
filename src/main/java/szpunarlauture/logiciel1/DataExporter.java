package szpunarlauture.logiciel1;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Classe responsable de l'exportation des données sous forme de fichier JSON.
 * Utilise la bibliothèque Jackson pour la sérialisation des objets Java en JSON.
 */
public class DataExporter implements DataExporterInterface {

    /**
     * Exporte les données sous forme de fichier JSON.
     * Cette méthode prend une carte (Map) et la convertit en format JSON, puis
     * l'enregistre à l'emplacement spécifié par le chemin de fichier.
     *
     * @param data     Les données à exporter, sous forme de Map<String, Object>.
     *                 Chaque paire clé-valeur sera sérialisée dans le fichier JSON.
     * @param filePath Le chemin complet du fichier où les données doivent être enregistrées.
     *                 Par exemple : "chemin/vers/fichier/data.json".
     */
    @Override
    public void exportToJson(Map<String, Object> data, String filePath) {

        ObjectMapper mapper = new ObjectMapper();

        try {
            mapper.writeValue(new File(filePath), data);
        } catch (IOException e) {
            System.err.println("Échec de l'exportation des données vers le fichier JSON à l'emplacement : " + filePath);
            System.err.println("Détails de l'exception : " + e.getMessage());
            e.printStackTrace();
        }
    }
}