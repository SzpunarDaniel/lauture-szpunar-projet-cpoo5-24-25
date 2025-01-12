package szpunarlauture.logiciel2;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

/**
 * Classe de test pour la classe Key.
 */
public class KeyTest {

    @Test
    public void testKeyCreationValidParameters() {

        Key key = new Key(1, 2, 3);

        assertEquals("Le numéro de ligne doit être 1.", 1, key.getLigne());
        assertEquals("Le numéro de colonne doit être 2.", 2, key.getColonne());
        assertEquals("Le numéro du doigt doit être 3.", 3, key.getDoigt());
    }

    @Test
    public void testKeyCreationInvalidDoigtBelowRange() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new Key(1, 2, -1));
        assertEquals("La valeur du doigt (doigt) doit être comprise entre 0 et 9.", exception.getMessage());
    }

    @Test
    public void testKeyCreationInvalidDoigtAboveRange() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new Key(1, 2, 10));
        assertEquals("La valeur du doigt (doigt) doit être comprise entre 0 et 9.", exception.getMessage());
    }
}
