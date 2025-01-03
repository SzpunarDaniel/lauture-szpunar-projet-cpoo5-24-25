package szpunarlauture;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Exporte des données sous forme de fichier JSON en utilisant la bibliothèque.
 */
public class DataExporter implements DataExporterInterface {

    /**
     * Convertit une carte (Map) en un fichier JSON et le sauvegarde
     * à l'emplacement indiqué.
     *
     * @param data     les données à exporter, sous forme de Map<String, String>.
     *                 Chaque paire clé-valeur sera écrite dans le fichier JSON.
     * @param filePath le chemin du fichier où les données doivent être enregistrées.
     *                 Inclut le chemin complet et le nom du fichier avec extension
     *                 (par exemple, "data.json").
     */
    public static void exportToJson(Map<String, String> data, String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writeValue(new File(filePath), data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
