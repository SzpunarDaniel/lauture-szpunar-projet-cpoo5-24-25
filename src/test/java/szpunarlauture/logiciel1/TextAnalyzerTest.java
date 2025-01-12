package szpunarlauture.logiciel1;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe de test pour TextAnalyzer.
 */
public class TextAnalyzerTest {

    private File tempFile;

    @Before
    public void setUp() throws IOException {
        tempFile = File.createTempFile("test", ".txt");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("abc\n");
            writer.write("abcd\n");
        }
    }

    @After
    public void cleanUp() {
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    public void testAnalyzeFile_extractsCorrectNGrams() {

        Map<String, Integer> iterations = new HashMap<>();
        TextAnalyzer analyzer = new TextAnalyzer(tempFile);

        analyzer.analyzeFile(iterations);

        // Vérification des résultats
        assertEquals(2, (int) iterations.get("a")); // 1-grammes
        assertEquals(2, (int) iterations.get("b"));
        assertEquals(2, (int) iterations.get("ab")); // 2-grammes
        assertEquals(2, (int) iterations.get("abc"));
        assertEquals(1, (int) iterations.get("bcd"));
        assert(!iterations.containsKey("abcd")); // Vérifie que les 4-gramme ne sont pas mis
    }

    @Test
    public void testAnalyzeFile_emptyFile() throws IOException {

        File emptyFile = File.createTempFile("empty", ".txt");
        Map<String, Integer> iterations = new HashMap<>();
        TextAnalyzer analyzer = new TextAnalyzer(emptyFile);

        analyzer.analyzeFile(iterations);

        assertTrue("La map doit être vide pour un fichier vide.", iterations.isEmpty());

        emptyFile.delete();
    }

    @Test
    public void testAnalyzeFile_handlesIOException() {

        File invalidFile = new File("nonexistent.txt");
        Map<String, Integer> iterations = new HashMap<>();
        TextAnalyzer analyzer = new TextAnalyzer(invalidFile);

        analyzer.analyzeFile(iterations);
        assertTrue("La map doit être vide si le fichier est inexistant.", iterations.isEmpty());
    }
}
