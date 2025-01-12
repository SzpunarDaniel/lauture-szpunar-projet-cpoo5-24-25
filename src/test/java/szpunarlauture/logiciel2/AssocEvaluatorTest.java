package szpunarlauture.logiciel2;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.File;
import java.io.IOException;
import java.util.*;

import static org.junit.Assert.*;

/**
 * Classe de test pour la classe AssocEvaluator.
 */
public class AssocEvaluatorTest {

    private AssocEvaluator assocEvaluator;
    private Map<String, List<int[]>> keyAssociations;
    private String jsonOutputPath;
    private String folderPath;

    @Before
    public void setUp() throws IOException {
        keyAssociations = createMockKeyAssociations();
        jsonOutputPath = "test_json_output.json";
        String keyboardPath = "test_keyboard.json";
        folderPath = "test_corpus";

        assocEvaluator = new AssocEvaluator(keyAssociations, jsonOutputPath, keyboardPath, folderPath);
    }

    @After
    public void cleanUp(){
        File jsonFile = new File(jsonOutputPath);
        if(jsonFile.exists()){
            jsonFile.delete();
        }
    }

    @Test
    public void testHandleOutputWithMissingJsonFile() {
        // Teste si handleOutput() crée un nouveau fichier JSON si nécessaire

        File jsonFile = new File(jsonOutputPath);
        if (jsonFile.exists()) {
            jsonFile.delete();
        }

        File outputFile = assocEvaluator.handleOutput();

        // Vérifie que le fichier a été créé
        assertNotNull("Le fichier de sortie doit être créé.", outputFile);
        assertTrue("Le fichier de sortie doit exister.", outputFile.exists());
    }

    @Test
    public void testReplaceChar() {
        // Teste si la méthode replaceChar remplace correctement les caractères spéciaux

        assertEquals("Le caractère ‘ doit être remplacé par '", '\'', assocEvaluator.replaceChar('‘'));
        assertEquals("Le caractère ” doit être remplacé par \"", '\"', assocEvaluator.replaceChar('”'));
        assertEquals("Le caractère ' doit rester inchangé", 'a', assocEvaluator.replaceChar('a'));
    }

    // Méthodes auxiliaires pour créer des données de test

    private Map<String, List<int[]>> createMockKeyAssociations() {
        // Crée une map d'exemples d'associations caractères -> positions des touches
        Map<String, List<int[]>> mockAssociations = new HashMap<>();
        mockAssociations.put("a", Arrays.asList(new int[]{0, 1}, new int[]{1, 2}));
        mockAssociations.put("b", List.of(new int[]{2, 3}));
        return mockAssociations;
    }
}
