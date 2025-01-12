package szpunarlauture.logiciel1;

/**
 * Interface définissant le comportement nécessaire pour parcourir un corpus de fichiers texte
 * et analyser les n-grammes présents dans chaque fichier.
 * Cette interface doit être implémentée par toute classe désirant fournir une méthode de parcours du corpus.
 */
public interface CorpusBrowserInterface {

    /**
     * Méthode pour parcourir le corpus et analyser les n-grammes présents dans chaque fichier.
     * Cette méthode doit être implémentée pour exécuter l'analyse sur le corpus spécifié.
     * Elle s'occupe de la gestion du parcours des fichiers, de la collecte des n-grammes
     * et de l'exportation des résultats sous un format approprié (par exemple JSON).
     */
    void browseCorpus();
}

