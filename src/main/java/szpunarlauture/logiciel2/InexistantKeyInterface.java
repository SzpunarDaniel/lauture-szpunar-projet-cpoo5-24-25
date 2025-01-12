package szpunarlauture.logiciel2;

import java.util.ArrayList;

/**
 * Interface définissant un comportement pour vérifier la présence d'une clé inexistante
 * dans une liste donnée de clés.
 * Les classes qui implémentent cette interface doivent définir la méthode
 * isContained qui permet de tester si une clé spécifique est contenue dans une liste.
 */
public interface InexistantKeyInterface {

    /**
     * Vérifie si une clé inexistante est contenue dans une liste de clés.
     *
     * @param keys La liste des clés à vérifier.
     * @return true si la clé inexistante est présente dans la liste, false sinon.
     */
    public boolean isContained(ArrayList<Key> keys);
}
