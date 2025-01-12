package szpunarlauture.logiciel1;

import java.io.File;
import java.util.*;
import java.util.concurrent.*;

/**
 * Classe permettant de parcourir un corpus de fichiers texte et d'analyser les n-grammes présents dans chaque fichier.
 * Les résultats sont stockés dans une structure de données partagée et exportés au format JSON.
 */
public class CorpusBrowser implements CorpusBrowserInterface {

    private final Map<String, Integer> iterations = new ConcurrentHashMap<>(); // Utilisation d'une structure concurrente pour les n-grammes
    private final String folderPath; // Chemin du dossier contenant les fichiers texte
    private final String outputPath; // Chemin du fichier de sortie pour l'exportation JSON

    /**
     * Constructeur de la classe CorpusBrowser.
     *
     * @param folderPath Le chemin vers le dossier contenant les fichiers à analyser.
     * @param outputPath Le chemin vers lequel le fichier JSON sera exporté.
     */
    public CorpusBrowser(String folderPath, String outputPath) {
        this.folderPath = folderPath;  // Chemin du dossier contenant les fichiers à analyser
        this.outputPath = outputPath;  // Chemin du fichier où les résultats seront exportés
    }

    /**
     * Récupère les n-grammes analysés dans le corpus.
     *
     * @return Une map contenant les n-grammes et leur fréquence d'apparition.
     */
    public Map<String, Integer> getIterations() {
        return Collections.unmodifiableMap(iterations);  // Renvoi une vue non modifiable des n-grammes
    }

    /**
     * Méthode principale qui parcourt le corpus de fichiers et lance l'analyse sur chaque fichier
     * dans un thread séparé. Après l'analyse, les résultats sont exportés en JSON.
     */
    @Override
    public void browseCorpus() {
        File folder = new File(folderPath); // Répertoire contenant les fichiers textes
        File[] textFiles = folder.listFiles(); // Liste des fichiers texte dans le dossier
        List<String> fileNames = new ArrayList<>(); // Liste des noms de fichiers pour l'exportation

        if (textFiles != null && textFiles.length > 0) { // Vérifie si des fichiers sont présents dans le dossier
            List<Thread> threads = getThreadList(textFiles, fileNames);

            for (Thread thread : threads) { // Attend de la fin de l'exécution de tous les threads
                try {
                    thread.join(); // Attend la fin de chaque thread avant de continuer
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Ré-interrompre le thread courant
                    System.err.println("L'exécution du thread a été interrompue : " + e.getMessage());
                }
            }
        } else {
            System.err.println("Aucun fichier trouvé dans le dossier spécifié.");
        }

        // Prépare les données pour l'exportation en format JSON
        Map<String, Object> jsonData = new HashMap<>();
        jsonData.put("files", fileNames); // Ajoute la liste des fichiers analysés
        jsonData.put("ngrams", iterations); // Ajoute les n-grammes trouvés

        // Exporte les résultats dans un fichier JSON de manière asynchrone
        try {
            new DataExporter().exportToJson(jsonData, outputPath);
        } catch (Exception e) {
            System.err.println("Erreur lors de l'exportation des données vers JSON : " + e.getMessage());
        }
    }

    /**
     * Crée une liste de threads pour analyser chaque fichier texte du corpus.
     * Chaque thread va analyser un fichier et remplir la map des n-grammes de manière concurrente.
     *
     * @param textFiles Le tableau des fichiers à analyser.
     * @param fileNames La liste des noms de fichiers qui sera mise à jour après l'analyse.
     * @return Une liste de threads.
     */
    private List<Thread> getThreadList(File[] textFiles, List<String> fileNames) {
        List<Thread> threads = new ArrayList<>(); // Liste pour stocker les threads

        for (File file : textFiles) { // Crée un thread pour chaque fichier
            Thread thread = new Thread(() -> {
                try {
                    // Analyse le fichier et remplir la map des n-grammes
                    TextAnalyzer analyzer = new TextAnalyzer(file);
                    analyzer.analyzeFile(iterations);

                    // Ajoute le nom du fichier à la liste de manière synchronisée
                    synchronized (fileNames) {
                        fileNames.add(file.getName());
                    }
                } catch (Exception e) {
                    System.err.println("Erreur lors de l'analyse du fichier " + file.getName() + " : " + e.getMessage());
                }
            });
            threads.add(thread);
            thread.start(); // Lance le thread pour analyser le fichier
        }
        return threads;
    }
}