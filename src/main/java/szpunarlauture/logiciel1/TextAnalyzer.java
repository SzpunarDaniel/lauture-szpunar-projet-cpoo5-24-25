package szpunarlauture.logiciel1;

import java.io.File;
import java.util.Map;

/**
 * Classe responsable de l'analyse d'un fichier texte pour en extraire les n-grammes.
 * Cette classe lit chaque ligne d'un fichier et remplit une map avec les n-grammes et leurs occurrences.
 */
public class TextAnalyzer implements TextAnalyzerInterface {

    private final TextReader fic; // Le fichier à analyser

    /**
     * Constructeur pour initialiser l'analyseur avec un fichier spécifique.
     *
     * @param file Le fichier texte à analyser.
     */
    public TextAnalyzer(File file) {
        this.fic = TextReaderFactory.getReader(file);
    }

    /**
     * Analyse le fichier spécifié et extrait les n-grammes à partir du contenu du fichier.
     * Chaque n-gramme est ajouté à la map des itérations avec sa fréquence.
     *
     * @param iterations La map contenant les n-grammes et leur fréquence d'apparition.
     *                   Cette map sera mise à jour avec les nouveaux n-grammes trouvés dans le fichier.
     */
    @Override
    public void analyzeFile(Map<String, Integer> iterations) {
        String line; // Gestion des erreurs d'entrée/sortie avec un message détaillé
        while ((line = fic.nextLine()) != null) { // Lit le fichier ligne par ligne
            extractNGrams(line, iterations); // Extrait les n-grammes de la ligne lue
        }
        fic.close();
    }

    /**
     * Extrait les n-grammes d'une ligne et les ajoute à la map des itérations.
     * Cette méthode crée des n-grammes de taille 1 à 3 et les ajoute à la map.
     *
     * @param line La ligne de texte à analyser.
     * @param iterations La map contenant les n-grammes et leurs occurrences.
     */
    private void extractNGrams(String line, Map<String, Integer> iterations) {
        for (int i = 0; i < line.length() - 3; i++) { //Parcours tout le texte et ajoute les données des 1-grammes , 2-grammes et 3-grammes
            addToMap(String.valueOf(line.charAt(i)), iterations);
            addToMap(line.substring(i, i + 2), iterations);
            addToMap(line.substring(i, i + 3), iterations);
        }
        if(!line.isEmpty()){ //Ajoute les valeurs non prises en compte au dessus par soucis pratique : pas if qui se feront selon la longueur du texte et tout peut être fait en lisant une fois le texte
            addToMap(String.valueOf(line.charAt(line.length()-1)) , iterations); //Dernier caractère
            if(line.length()>1){
                addToMap(String.valueOf(line.charAt(line.length()-2)), iterations); //Deux derniers caractères
                addToMap(line.substring(line.length()-2), iterations); //Avant dernier caractère
                if(line.length()>2){
                    addToMap(String.valueOf(line.charAt(line.length()-3)), iterations); //Trois derniers caractères
                    addToMap(line.substring(line.length()-3,line.length()-1), iterations); //Avant deux derniers caractères
                    addToMap(line.substring(line.length()-3), iterations); //Troisième caractère à partir de la fin
                }
            }
        }
    }

    /**
     * Ajoute ou met à jour le compteur pour un n-gramme dans la map des itérations.
     * Si le n-gramme existe déjà, sa fréquence est incrémentée de 1.
     * Sinon, il est ajouté à la map avec une fréquence de 1.
     *
     * @param key Le n-gramme à ajouter à la map.
     * @param iterations La map des n-grammes avec leurs occurrences.
     */
    private synchronized void addToMap(String key, Map<String, Integer> iterations) {
        iterations.merge(key, 1, Integer::sum); // Utilise 'merge' pour ajouter ou incrémenter la fréquence du n-gramme
    }
}