package szpunarlauture;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

public class TextAnalyzer implements TextAnalyzerInterface {

    /**analyzeFile permet de lire le fichier mis en argument et d'appeler la fonction qui rempli la map mise en commentaire selon le texte
     * @param file 
     * @param iterations
     */
    public static void analyzeFile(File file, Map<String, String> iterations) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) { //Lit le texte ligne par ligne
                extractNGrams(line, iterations); //Appelle la fonction qui rempli la map avec les n-grammes
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**extractNGrams lit la ligne en argument et ajoute les données à la map en argument
     * @param line
     * @param iterations
     */
    private static void extractNGrams(String line, Map<String, String> iterations) {
        for (int i = 0; i < line.length() - 3; i++) { //Parcours tout le texte et ajoute les données des 1-grammes , 2-grammes et 3-grammes
            addToMap(String.valueOf(line.charAt(i)), iterations);
            addToMap(line.substring(i, i + 2), iterations);
            addToMap(line.substring(i, i + 3), iterations);
        }
        if(line.length()>0){ //Ajoute les valeurs non prises en compte au dessus par soucis pratique : pas if qui se feront selon la longueur du texte et tout peut être fait en lisant une fois le texte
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

    /**addToMap permet d'ajouter 1 au nombre d'occurences du parametre 'cle' dans la map 'donnees' 
     * @param cle
     * @param donnees
    */
    public static void addToMap(String cle , Map<String, String> donnees){
        if(donnees.containsKey(cle)){ //Si la clé est déjà présente
            donnees.put(cle , String.valueOf(Integer.parseInt(donnees.get(cle))+1) ); //Alors on implémente sa valeur de 1
        } else {
            donnees.put(cle , "1"); //Sinon on la crée avec 1 comme valeur de base
        }
    }
}

