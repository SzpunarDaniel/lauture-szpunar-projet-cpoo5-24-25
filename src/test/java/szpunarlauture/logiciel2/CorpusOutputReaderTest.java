package szpunarlauture.logiciel2;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * Classe de test pour la classe CorpusOutputReader.
 */
public class CorpusOutputReaderTest {

    private CorpusOutputReader reader;
    private File validJsonFile;

    @Before
    public void setUp() throws IOException {
        reader = new CorpusOutputReader();

        validJsonFile = File.createTempFile("validCorpus", ".json");
        validJsonFile.deleteOnExit();

        String validJsonContent = """
                {
                    "ngrams": {
                        "a": 5,
                        "ab": 3,
                        "abc": 2
                    }
                }
                """;

        new ObjectMapper().writeValue(validJsonFile, new ObjectMapper().readTree(validJsonContent));

    }

    @Test
    public void testReadCorpusValidJson() throws IOException {
        // Teste la lecture d'un fichier JSON valide
        Map<String, Integer> result = reader.readCorpus(validJsonFile);

        assertNotNull("Le résultat ne doit pas être null pour un JSON valide.", result);
        assertEquals("La map doit contenir 3 n-grammes.", 3, result.size());
        assertEquals("La fréquence du n-gramme 'a' doit être 5.", Integer.valueOf(5), result.get("a"));
        assertEquals("La fréquence du n-gramme 'ab' doit être 3.", Integer.valueOf(3), result.get("ab"));
        assertEquals("La fréquence du n-gramme 'abc' doit être 2.", Integer.valueOf(2), result.get("abc"));
    }

    @Test
    public void testReadCorpusEmptyJson() throws IOException {
        // Teste la lecture d'un JSON vide
        File emptyJsonFile = File.createTempFile("emptyCorpus", ".json");
        emptyJsonFile.deleteOnExit();
        new ObjectMapper().writeValue(emptyJsonFile, new ObjectMapper().readTree("{}"));

        Map<String, Integer> result = reader.readCorpus(emptyJsonFile);

        assertNotNull("Le résultat ne doit pas être null pour un JSON vide.", result);
        assertTrue("La map doit être vide pour un JSON vide.", result.isEmpty());
    }
}