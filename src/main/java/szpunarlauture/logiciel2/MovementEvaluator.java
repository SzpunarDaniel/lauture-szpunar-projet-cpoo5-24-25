package szpunarlauture.logiciel2;

import java.util.ArrayList;

/**
 * La classe {@code MovementEvaluator} évalue une séquence de touches sur un clavier
 * et lui attribue un score basé sur la difficulté ou la fluidité du mouvement.
 * Elle prend en compte différents types de mouvements entre les touches, ainsi que des critères
 * comme la position des touches, l'utilisation du même doigt, ou l'alternance entre les mains.
 */
public class MovementEvaluator implements MovementEvaluatorInterface {

    private final ArrayList<Key> keys;

    /**
     * Constructeur de la classe {@code MovementEvaluator}.
     *
     * Initialise un objet avec une liste de touches à évaluer.
     * Si la liste est nulle ou vide, une exception est levée.
     *
     * @param keys Liste des touches à évaluer.
     * @throws IllegalArgumentException Si la liste des touches est nulle ou vide.
     */
    public MovementEvaluator(ArrayList<Key> keys) {
        if (keys == null || keys.isEmpty()) {
            throw new IllegalArgumentException("La liste des touches ne peut pas être nulle ou vide.");
        }
        this.keys = new ArrayList<>(keys); // Copie les données pour éviter toute modification extérieure
    }

    /**
     * Évalue la séquence de touches encapsulée et retourne un score d'évaluation.
     * Le score dépend de plusieurs critères, tels que la fluidité des mouvements,
     * l'alternance entre les mains et d'autres facteurs.
     *
     * @return Le score d'évaluation de la séquence de touches.
     */
    @Override
    public double evaluate() {
        double score = 0.0;
        InexistantKey nullkey = InexistantKey.getInstance();

        // Si la séquence contient une clé inexistante, un score élevé est retourné.
        if(nullkey.isContained(keys)){
            return 20.0;
        }

        switch(keys.size()){
            case 1 -> score += evaluateSingleKey(keys.get(0)); // Évaluation pour une seule touche
            case 2 -> score += evaluateMovement(keys.get(0), keys.get(1)); // Évaluation pour un mouvement entre deux touches
            case 3 -> score += evaluateThreeKeySequence(keys.get(0), keys.get(1), keys.get(2)); // Évaluation pour une séquence de trois touches
        }
        return score;
    }

    /**
     * Évalue le mouvement entre deux touches.
     * Prend en compte différents critères de mouvements, tels que les mouvements à un seul doigt,
     * les mouvements en ciseau, les extensions latérales, l'alternance entre les mains et les roulades.
     *
     * @param key1 La première touche.
     * @param key2 La deuxième touche.
     * @return Le score d'évaluation du mouvement entre les deux touches.
     */
    private double evaluateMovement(Key key1, Key key2) {
        double score = 0.0;
        boolean mauvaismouvement = false;

        // Mouvement à un seul doigt
        if (key1.getDoigt() == key2.getDoigt()) {
            score += 10; // Mauvais mouvement (SFB)
            mauvaismouvement = true;
        }

        // Mouvement ciseau
        if (Math.abs(key1.getLigne() - key2.getLigne()) > 1 && !isDifferentHand(key1, key2)) {
            score += 5; // Mauvais mouvement ciseau
            mauvaismouvement = true;
        }

        // Mouvement à extension latérale
        if (key1.getDoigt() != key2.getDoigt() &&
                Math.abs(key1.getColonne() - key2.getColonne()) > 1) {
            score += 8; // Mauvais mouvement (LSB)
            mauvaismouvement = true;
        }

        if(!mauvaismouvement){
            // Alternance entre mains
            if (isDifferentHand(key1, key2)) {
                score -= 3; // Récompense pour alternance entre les mains
            }

            // Roulements
            if (isRolling(key1, key2)) {
                score -= 2; // Récompense pour les roulades
            }
        }

        return score;
    }

    /**
     * Évalue une séquence de trois touches.
     * Analyse les redirections possibles dans la séquence et les "skipgrammes" (mouvements entre doigts différents).
     *
     * @param key1 La première touche.
     * @param key2 La deuxième touche.
     * @param key3 La troisième touche.
     * @return Le score d'évaluation de la séquence de trois touches.
     */
    private double evaluateThreeKeySequence(Key key1, Key key2, Key key3) {
        double score = 0.0;

        // Mauvaises redirections
        if (isRedirection(key1, key2, key3)) {
            if (key1.getDoigt()!=3 && key1.getDoigt()!=6 //si aucun doit n'est un index
                    && key2.getDoigt()!=3 && key2.getDoigt()!=6
                    && key3.getDoigt()!=3 && key3.getDoigt()!=6){
                score += 5; // malus supplémentaire
            }
            score += 15;
        }

        // Skipgrammes sur le même doigt
        if (key1.getDoigt() == key3.getDoigt() && key1.getDoigt() != key2.getDoigt()) {
            score += 12;
        }

        return score;
    }

    /**
     * Évalue la difficulté d'accès d'une touche, basée sur sa ligne et sa colonne.
     * Le score de difficulté est calculé par rapport à la position de la touche sur le clavier.
     *
     * @param key La touche à évaluer.
     * @return Le score de difficulté d'accès de la touche.
     */
    private double evaluateSingleKey(Key key) {
        return (Math.abs(2-key.getLigne()) + Math.abs(13-key.getColonne())); // Pas très précis pour l'instant, à affiner
    }

    /**
     * Vérifie si deux touches sont sur des mains différentes.
     *
     * @param key1 La première touche.
     * @param key2 La deuxième touche.
     * @return true si les touches sont sur des mains différentes, false sinon.
     */
    private boolean isDifferentHand(Key key1, Key key2) {
        return (key1.getDoigt() <= 4 && key2.getDoigt() > 4) ||
                (key1.getDoigt() > 4 && key2.getDoigt() <= 4);
    }

    /**
     * Vérifie si le mouvement entre deux touches est un roulement.
     *
     * @param key1 La première touche.
     * @param key2 La deuxième touche.
     * @return true si le mouvement est un roulement, false sinon.
     */
    private boolean isRolling(Key key1, Key key2) {
        return key1.getDoigt() != key2.getDoigt() && !isDifferentHand(key1, key2)
                && ((key1.getDoigt() > key2.getDoigt() && key1.getDoigt() > 4)
                ||(key1.getDoigt() < key2.getDoigt() && key1.getDoigt() <= 4)) ;
    }

    /**
     * Vérifie si une séquence de trois touches implique une redirection.
     * Une redirection se produit lorsque la direction du mouvement change entre deux touches consécutives.
     *
     * @param key1 La première touche.
     * @param key2 La deuxième touche.
     * @param key3 La troisième touche.
     * @return true si la séquence implique une redirection, false sinon.
     */
    private boolean isRedirection(Key key1, Key key2, Key key3) {
        boolean direction1 = (key2.getColonne() > key1.getColonne());
        boolean direction2 = (key3.getColonne() < key2.getColonne());
        boolean samehand = !isDifferentHand(key1, key2) && !isDifferentHand(key1, key3);
        return (direction1 != direction2)&& samehand;
    }

}
