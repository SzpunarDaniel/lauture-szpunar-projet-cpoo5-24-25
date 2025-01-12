package szpunarlauture.logiciel1;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe de test pour CorpusBrowser.
 */
public class CorpusBrowserTest {

    private File tempFolder;
    private File tempOutputFile;

    @Before
    public void setUp() throws IOException {

        tempFolder = Files.createTempDirectory("corpusTest").toFile();

        File file1 = new File(tempFolder, "file1.txt");
        try (FileWriter writer = new FileWriter(file1)) {
            writer.write("abc\nabcd\n");
        }

        File file2 = new File(tempFolder, "file2.txt");
        try (FileWriter writer = new FileWriter(file2)) {
            writer.write("def\n");
        }

        tempOutputFile = File.createTempFile("output", ".json");
    }

    @After
    public void tearDown() {

        if (tempFolder.exists()) {
            for (File file : tempFolder.listFiles()) {
                file.delete();
            }
            tempFolder.delete();
        }
        if (tempOutputFile.exists()) {
            tempOutputFile.delete();
        }
    }

    @Test
    public void testBrowseCorpus_analyzesFilesCorrectly() {

        CorpusBrowser browser = new CorpusBrowser(tempFolder.getAbsolutePath(), tempOutputFile.getAbsolutePath());

        browser.browseCorpus();

        Map<String, Integer> iterations = browser.getIterations();

        // Vérification des résultats
        assertEquals(2, (int) iterations.get("a"));
        assertEquals(2, (int) iterations.get("b"));
        assertEquals(2, (int) iterations.get("ab"));
        assertEquals(2, (int) iterations.get("abc"));
        assertEquals(2, (int) iterations.get("d"));
        assertEquals(1, (int) iterations.get("def"));
        assert(!iterations.containsKey("abcd"));

        assertTrue("Le fichier de sortie JSON doit être généré.", tempOutputFile.exists());
    }

    @Test
    public void testBrowseCorpus_handlesEmptyFolder() throws IOException {

        File emptyFolder = Files.createTempDirectory("emptyCorpusTest").toFile();
        CorpusBrowser browser = new CorpusBrowser(emptyFolder.getAbsolutePath(), tempOutputFile.getAbsolutePath());

        browser.browseCorpus();

        assertTrue("La map doit être vide si le dossier est vide.", browser.getIterations().isEmpty());
        assertTrue("Le fichier de sortie JSON doit être généré même si le dossier est vide.", tempOutputFile.exists());

        emptyFolder.delete();
    }

    @Test
    public void testBrowseCorpus_handlesInvalidFolder() {
        File invalidFolder = new File("invalidFolder");
        CorpusBrowser browser = new CorpusBrowser(invalidFolder.getAbsolutePath(), tempOutputFile.getAbsolutePath());

        browser.browseCorpus();

        assertTrue("La map doit être vide si le dossier est inexistant.", browser.getIterations().isEmpty());
    }
}
