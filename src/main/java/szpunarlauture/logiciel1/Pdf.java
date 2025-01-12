package szpunarlauture.logiciel1;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

import java.io.File;
import java.io.IOException;

public class Pdf implements TextReader {
    private final File file;
    private String text;
    private String[] lines;
    private int index;

    public Pdf(File f){
        this.file = f;
        this.index = -1;
        try {
            PdfReader reader = new PdfReader(file.getName());
            int pages = reader.getNumberOfPages(); //On lit un pdf par page
            for(int i=1;i<=pages;i++){
                text = text + PdfTextExtractor.getTextFromPage(reader,i); //On rassemble tout le texte dans une variable
            }
            lines = text.split("\n"); //On divise le texte en lignes
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier pdf :"+file.getName());
        }
    }

    @Override
    public String nextLine(){
        index++;
        return(lines[index]);
    }

    @Override
    public void close(){
        //On a pas besoin de fermer ce type de fichier
    }
}
