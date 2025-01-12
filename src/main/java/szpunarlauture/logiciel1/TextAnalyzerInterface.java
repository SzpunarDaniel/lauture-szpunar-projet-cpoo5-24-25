package szpunarlauture.logiciel1;

import java.util.Map;

/**
 * Interface définissant le contrat pour l'analyse d'un fichier texte et l'extraction de n-grammes.
 * Toute classe implémentant cette interface devra fournir une méthode pour analyser un fichier
 * et remplir une structure de données (une Map) avec les n-grammes extraits et leur fréquence.
 */
public interface TextAnalyzerInterface {

    /**
     * Analyse le fichier et extrait les n-grammes qu'il contient.
     * La méthode doit remplir la map donnée en paramètre avec les n-grammes trouvés et leur fréquence.
     *
     * @param data La map dans laquelle les n-grammes et leur fréquence seront stockés.
     *             La clé est le n-gramme, et la valeur est sa fréquence d'apparition dans le fichier.
     */
    void analyzeFile(Map<String, Integer> data);
}
