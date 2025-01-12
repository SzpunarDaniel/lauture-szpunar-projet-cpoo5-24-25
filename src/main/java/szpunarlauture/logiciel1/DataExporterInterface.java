package szpunarlauture.logiciel1;

import java.util.Map;

/**
 * Interface définissant le contrat pour l'exportation des données vers un fichier JSON.
 * Elle sert de modèle pour toute classe souhaitant implémenter une méthode d'exportation des données sous format JSON.
 */
public interface DataExporterInterface {

    /**
     * Méthode définissant le contrat pour l'exportation des données sous format JSON.
     * Toute classe implémentant cette interface devra fournir une implémentation de cette méthode
     * pour convertir les données et les enregistrer dans un fichier JSON spécifié.
     *
     * @param data     Les données à exporter sous forme de {@link Map<String, Object>}.
     *                 Chaque paire clé-valeur dans cette carte sera convertie et écrite dans le fichier JSON.
     * @param filePath Le chemin complet du fichier où les données doivent être enregistrées.
     *                 Le fichier sera créé ou remplacé si nécessaire. Par exemple : "chemin/vers/fichier/data.json".
     *
     * @throws UnsupportedOperationException Si la méthode n'est pas implémentée dans la classe concrète.
     *                                        Cette exception peut être levée si la méthode n'est pas fournie dans une classe concrète.
     */
    void exportToJson(Map<String, Object> data, String filePath) throws UnsupportedOperationException;
}
