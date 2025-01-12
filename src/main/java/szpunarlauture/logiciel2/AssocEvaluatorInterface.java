package szpunarlauture.logiciel2;

import java.io.IOException;

/**
 * Interface AssocEvaluatorInterface : Déclare une méthode pour évaluer les n-grammes.
 * Les classes implémentant cette interface devront définir l'évaluation basée sur les n-grammes.
 */
public interface AssocEvaluatorInterface {

    /**
     * Évalue les n-grammes en fonction des mouvements associés aux touches.
     *
     * @return Le score d'évaluation, généralement calculé comme une moyenne pondérée.
     * @throws IOException Si une erreur se produit lors du traitement des fichiers ou des données.
     */
    double evaluate() throws IOException;
}