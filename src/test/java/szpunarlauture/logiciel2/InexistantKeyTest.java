package szpunarlauture.logiciel2;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Classe de test pour la classe InexistantKey.
 */
public class InexistantKeyTest {

    @Test
    public void testSingletonInstance() {
        // Vérifie que l'instance est unique
        InexistantKey instance1 = InexistantKey.getInstance();
        InexistantKey instance2 = InexistantKey.getInstance();

        assertSame("Les deux instances doivent être les mêmes (Singleton).", instance1, instance2);
    }

}