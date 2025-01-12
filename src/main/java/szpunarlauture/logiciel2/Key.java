package szpunarlauture.logiciel2;

/**
 * La classe {@code Key} représente une touche géométrique sur un clavier.
 * Chaque touche est définie par sa position (ligne et colonne), le doigt utilisé pour l'activer
 * et ses coordonnées. La classe est immuable et sécurisée pour les threads.
 */
public final class Key implements KeyInterface {

    private final int ligne; // Le numéro de ligne de la touche sur le clavier.
    private final int colonne; // Le numéro de colonne de la touche sur le clavier.

    // Le doigt assigné à cette touche.
    // Les valeurs vont de 0 à 4 pour la main gauche, et de 5 à 9 pour la main droite.
    private final int doigt;

    /**
     * Construit un nouvel objet {@code Key} avec les paramètres spécifiés.
     *
     * @param l le numéro de ligne de la touche
     * @param c le numéro de colonne de la touche
     * @param d le doigt utilisé pour appuyer sur la touche (0-9)
     * @throws IllegalArgumentException si la valeur du doigt n'est pas entre 0 et 9,
     *                                  ou si le tableau de coordonnées est null ou de longueur différente de 2
     */
    public Key(int l, int c, int d) {
        if (d < 0 || d > 9) {
            throw new IllegalArgumentException("La valeur du doigt (doigt) doit être comprise entre 0 et 9.");
        }

        this.ligne = l;
        this.colonne = c;
        this.doigt = d;
    }

    /**
     * Retourne le numéro de ligne de la touche.
     * @return le numéro de ligne
     */
    @Override
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne le numéro de colonne de la touche.
     * @return le numéro de colonne
     */
    @Override
    public int getColonne() {
        return colonne;
    }

    /**
     * Retourne le doigt assigné à cette touche.
     * @return le numéro du doigt (0-9)
     */
    @Override
    public int getDoigt() {
        return doigt;
    }

}