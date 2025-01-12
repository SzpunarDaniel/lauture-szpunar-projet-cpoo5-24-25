package szpunarlauture.logiciel2;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * Classe de test pour la classe AssocCreator.
 */
public class AssocCreatorTest {

    private AssocCreator assocCreator;
    private File validJsonFile;
    private File invalidJsonFile;

    @Before
    public void setUp() throws IOException {

        assocCreator = new AssocCreator();

        validJsonFile = new File("valid_associations.json");
        if (!validJsonFile.exists()) {
            validJsonFile.createNewFile();
        }

        invalidJsonFile = new File("invalid_associations.json");
        if (!invalidJsonFile.exists()) {
            invalidJsonFile.createNewFile();
        }
    }

    @After
    public void cleanUp() {

        if (validJsonFile.exists()) {
            validJsonFile.delete();
        }
        if (invalidJsonFile.exists()) {
            invalidJsonFile.delete();
        }
        File emptyFile = new File("empty.json");
        File missingFieldsFile = new File("missing_fields.json");

        if (emptyFile.exists()){
            emptyFile.delete();
        }
        if (missingFieldsFile.exists()){
            missingFieldsFile.delete();
        }

    }

    @Test
    public void testCreateAssocMapEmptyFile() throws IOException {
        File emptyFile = new File("empty.json");
        emptyFile.createNewFile();

        Map<String, List<int[]>> assocMap = assocCreator.createAssocMap(emptyFile.getAbsolutePath());
        assertNotNull("La map ne devrait pas être nulle.", assocMap);
        assertTrue("La map devrait être vide.", assocMap.isEmpty());
    }

    @Test
    public void testCreateAssocMapMissingFields() throws IOException {
        File missingFieldsFile = new File("missing_fields.json");
        missingFieldsFile.createNewFile();

        Map<String, List<int[]>> assocMap = assocCreator.createAssocMap(missingFieldsFile.getAbsolutePath());
        assertNotNull("La map ne devrait pas être nulle.", assocMap);
        assertTrue("La map devrait être vide si des champs sont manquants.", assocMap.isEmpty());
    }
}