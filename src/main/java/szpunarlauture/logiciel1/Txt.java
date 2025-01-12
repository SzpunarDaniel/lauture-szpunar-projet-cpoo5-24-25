package szpunarlauture.logiciel1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Txt implements TextReader {
    private FileReader file; 
    private BufferedReader reader;

    public Txt(File f){
        try {
            this.file = new FileReader(f);
            this.reader = new BufferedReader(file);
        } catch (FileNotFoundException e) {
            System.out.println("Erreur lors de la lecture du fichier");
        }
    }

    /**
     * nextLine lit la prochaine ligne du fichier
     * @return la prochaine ligne
     */
    @Override
    public String nextLine() {
        try{
            return reader.readLine();
        } catch (IOException e) {
            return null; //Renvoie null en cas d'échec
        }
    }

    /**
     * close permet de fermer le fichier qu'on lit
     */
    @Override
    public void close(){
        try{
            reader.close();
        } catch (IOException e) {
            System.out.println("Erreur lors de la fermeture du fichier");
        }
    }

}
