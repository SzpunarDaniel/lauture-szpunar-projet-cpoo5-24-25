package szpunarlauture.logiciel1;

import java.io.File;

public class TextReaderFactory {
    /**
     * getReader file permet de renvoyer un bon objet de type TextReader qui permet de lire un texte selon son extension selon la patron factory
     * @param file fichier à lire
     * @return objet de type TextReader correspondant au fichier
     */
    public static TextReader getReader(File file){
        if(file.getName().length()<4){ //Trop petit pour un fichier
            return null;
        } 
        else if(".txt".equals(file.getName().substring(file.getName().length()-4))){ //Si on est dans un fichier txt
            return (new Txt(file));
        }
        else if(".pdf".equals(file.getName().substring(file.getName().length()-4))){ //Si on est dans un fichier pdf
            return (new Pdf(file));
        }
        //Possibilité de rajouter tout type de lecteur de fichiers selon l'extension
        return null; //Cas non gérés
    }
}
