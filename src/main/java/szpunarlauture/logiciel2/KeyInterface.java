package szpunarlauture.logiciel2;

/**
 * Interface définissant les méthodes de base pour une touche (key) d'un clavier.
 * Toute classe implémentant cette interface doit fournir les méthodes permettant
 * d'obtenir les propriétés de la touche : la ligne, la colonne et le doigt associé.
 */
public interface KeyInterface {

    /**
     * Retourne le numéro de ligne de la touche.
     *
     * @return le numéro de ligne de la touche
     */
    int getLigne();

    /**
     * Retourne le numéro de colonne de la touche.
     *
     * @return le numéro de colonne de la touche
     */
    int getColonne();

    /**
     * Retourne le doigt assigné à cette touche.
     *
     * @return le numéro du doigt (0-9)
     */
    int getDoigt();
}