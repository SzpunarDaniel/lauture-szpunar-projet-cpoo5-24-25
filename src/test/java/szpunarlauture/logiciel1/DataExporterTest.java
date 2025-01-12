package szpunarlauture.logiciel1;

import org.junit.After;
import org.junit.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

/**
 * Classe de test pour DataExporter.
 */
public class DataExporterTest {

    private final String testFilePath = "test_output.json";

    @After
    public void cleanUp() {
        File file = new File(testFilePath);
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    public void testExportToJson_createsFile() {

        Map<String, Object> testData = new HashMap<>();
        testData.put("name", "Test User");
        testData.put("age", 30);
        testData.put("active", true);

        DataExporter exporter = new DataExporter();

        exporter.exportToJson(testData, testFilePath);

        File file = new File(testFilePath);
        assertTrue("Le fichier JSON n'a pas été créé.", file.exists());
    }

    @Test
    public void testExportToJson_fileContentIsCorrect() {

        Map<String, Object> testData = new HashMap<>();
        testData.put("name", "exampleName");
        testData.put("age", 100);

        DataExporter exporter = new DataExporter();

        exporter.exportToJson(testData, testFilePath);

        try {
            String fileContent = new String(Files.readAllBytes(Paths.get(testFilePath)));
            assertTrue("Le contenu du fichier ne contient pas le nom attendu.", fileContent.contains("\"name\":\"exampleName\""));
            assertTrue("Le contenu du fichier ne contient pas l'âge attendu.", fileContent.contains("\"age\":100"));
        } catch (Exception e) {
            fail("Une exception s'est produite lors de la lecture du fichier : " + e.getMessage());
        }
    }
}
