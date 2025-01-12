package szpunarlauture.logiciel2;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import java.io.File;
import java.util.ArrayList;

import static org.junit.Assert.*;

/**
 * Classe de test pour la classe MovementEvaluator.
 */
public class MovementEvaluatorTest {

    private ArrayList<Key> validKeys;
    private ArrayList<Key> invalidKeys;
    private File outputFile;

    @Before
    public void setUp() {
        validKeys = new ArrayList<>();
        validKeys.add(new Key(3, 5, 0)); // Touche (3, 5) avec le doigt 0 (main gauche)
        validKeys.add(new Key(3, 6, 1)); // Touche (3, 6) avec le doigt 1 (main gauche)
        validKeys.add(new Key(4, 4, 3)); // Touche (4, 4) avec le doigt 3 (main droite)

        invalidKeys = new ArrayList<>();

        outputFile = new File("test_output.json");
    }

    @After
    public void tearDown() {
        if (outputFile.exists()) {
            boolean deleted = outputFile.delete();
            if (!deleted) {
                System.err.println("Échec de la suppression du fichier de test : " + outputFile.getAbsolutePath());
            }
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorWithEmptyKeys() {
        // Teste la gestion d'une liste de touches vide
        new MovementEvaluator(invalidKeys);
    }

    @Test
    public void testEvaluateSingleKey() {
        // Teste l'évaluation d'une seule touche
        ArrayList<Key> singleKey = new ArrayList<>();
        singleKey.add(new Key(3, 5, 0)); // Touche simple à la ligne 3, colonne 5

        MovementEvaluator evaluator = new MovementEvaluator(singleKey);
        double score = evaluator.evaluate();

        // L'évaluation pour une seule touche devrait retourner un score basé sur sa position
        assertTrue("Le score pour une seule touche devrait être un nombre positif", score >= 0);
    }

    @Test
    public void testEvaluateMovementWithSameFinger() {
        // Teste un mouvement où les deux touches sont pressées par le même doigt
        ArrayList<Key> sameFingerKeys = new ArrayList<>();
        sameFingerKeys.add(new Key(3, 5, 0)); // Touche (3, 5) avec le doigt 0
        sameFingerKeys.add(new Key(3, 6, 0)); // Touche (3, 6) avec le doigt 0

        MovementEvaluator evaluator = new MovementEvaluator(sameFingerKeys);
        double score = evaluator.evaluate();

        // Le score devrait être élevé car le même doigt est utilisé pour ces touches
        assertTrue("Le score pour un mouvement avec le même doigt devrait être élevé", score > 0);
    }

    @Test
    public void testEvaluateMovementWithDifferentHands() {
        // Teste un mouvement entre deux touches utilisant des mains différentes
        ArrayList<Key> differentHandsKeys = new ArrayList<>();
        differentHandsKeys.add(new Key(3, 5, 0)); // Touche (3, 5) avec le doigt 0 (main gauche)
        differentHandsKeys.add(new Key(4, 5, 5)); // Touche (4, 5) avec le doigt 5 (main droite)

        MovementEvaluator evaluator = new MovementEvaluator(differentHandsKeys);
        double score = evaluator.evaluate();

        // Le score devrait être négatif si les touches sont pressées avec des mains différentes
        assertTrue("Le score pour un mouvement entre deux mains devrait être négatif", score < 0);
    }

    @Test
    public void testEvaluateMovementWithRolling() {
        // Teste un mouvement avec un roulement entre les doigts
        ArrayList<Key> rollingKeys = new ArrayList<>();
        rollingKeys.add(new Key(3, 5, 0)); // Touche (3, 5) avec le doigt 0
        rollingKeys.add(new Key(4, 5, 1)); // Touche (4, 5) avec le doigt 1 (roulement)

        MovementEvaluator evaluator = new MovementEvaluator(rollingKeys);
        double score = evaluator.evaluate();

        // Le score devrait être négatif si le mouvement implique un roulement
        assertTrue("Le score pour un mouvement avec un roulement devrait être négatif", score < 0);
    }

    @Test
    public void testEvaluateMovementWithRedirection() {
        // Teste un mouvement qui implique une redirection entre trois touches
        ArrayList<Key> redirectionKeys = new ArrayList<>();
        redirectionKeys.add(new Key(3, 5, 0)); // Touche (3, 5) avec le doigt 0
        redirectionKeys.add(new Key(3, 6, 1)); // Touche (3, 6) avec le doigt 1
        redirectionKeys.add(new Key(2, 7, 2)); // Touche (2, 7) avec le doigt 2

        MovementEvaluator evaluator = new MovementEvaluator(redirectionKeys);
        double score = evaluator.evaluate();

        // Le score devrait être élevé si une redirection est détectée
        assertTrue("Le score pour une redirection devrait être élevé", score > 0);
    }
}
