package szpunarlauture.logiciel2;

import java.util.ArrayList;

/**
 * La classe InexistantKey implémente le comportement d'une clé inexistante.
 * Elle suit le pattern de conception Singleton pour garantir qu'il n'y a
 * qu'une seule instance de cette clé inexistante. Elle permet de vérifier
 * si cette clé est contenue dans une liste donnée de clés.
 */
public class InexistantKey implements InexistantKeyInterface {

    // Instance unique pour le pattern Singleton
    private static InexistantKey instance;

    // La clé "nulle" représentant l'élément inexistant
    private final Key nullkey;

    /**
     * Constructeur privé pour empêcher la création d'instances en dehors de la classe.
     * Initialise la clé nullkey avec des valeurs spécifiques.
     */
    private InexistantKey(){
        this.nullkey = new Key (-1, -1, 0); // Clé avec des valeurs indiquant l'inexistence
    }

    /**
     * Retourne l'instance unique de `InexistantKey` suivant le pattern Singleton.
     * Si l'instance n'existe pas encore, elle est créée.
     *
     * @return L'instance unique de InexistantKey.
     */
    public static InexistantKey getInstance(){
        if(instance == null){
            instance = new InexistantKey();
        }
        return instance;
    }

    /**
     * Retourne la clé contenue par l'instance de InexistantKey
     *
     * @return La clé nulle.
     */
    public Key getNullkey() {
        return nullkey;
    }

    /**
     * Vérifie si la clé inexistante (nullkey) est présente dans la liste des clés données.
     *
     * @param keys La liste des clés dans laquelle vérifier l'existence de la clé inexistante.
     * @return true si la clé inexistante est contenue dans la liste, false sinon.
     */
    @Override
    public boolean isContained(ArrayList<Key> keys){
        return keys.contains(nullkey);
    }
}