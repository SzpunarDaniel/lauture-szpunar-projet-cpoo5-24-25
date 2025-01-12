package szpunarlauture.logiciel2;

/**
 * Interface définissant les méthodes nécessaires pour évaluer une séquence de touches sur un clavier.
 * Toute classe implémentant cette interface doit fournir une méthode pour évaluer la séquence et retourner un score.
 */
public interface MovementEvaluatorInterface {

    /**
     * Évalue la séquence de touches encapsulée et retourne un score d'évaluation.
     * Le score est calculé en fonction de différents critères, comme la fluidité des mouvements, l'alternance entre les mains,
     * et d'autres facteurs influençant la facilité du mouvement.
     *
     * @return Le score d'évaluation de la séquence de touches.
     */
    double evaluate();
}