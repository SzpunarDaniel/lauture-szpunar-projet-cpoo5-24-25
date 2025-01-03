package szpunarlauture;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Analyzer {
    public static void main( String[] args ){
        System.out.println("On est dans le premier logiciel !");
        browseCorpus();
    }

    public static void browseCorpus (){
        Map<String, String> iterationsCorpus = new HashMap<>(); 
        File dossier  = new File("src/main/java/szpunarlauture/corpus");
        File[] listeTextes = dossier.listFiles();
        for(File texte : listeTextes){
            troisPremiersGrammes(texte,iterationsCorpus);
        }
        for(String cle : iterationsCorpus.keySet()){
            System.out.println(cle + " : " + iterationsCorpus.get(cle));
        }
        System.out.println("Ecrire les valeurs stockées dans le json");
    }

    public static void troisPremiersGrammes (File texte , Map<String, String> donnees) {
        try{
            FileReader fileReader = new FileReader(texte.getAbsolutePath());
			BufferedReader reader = new BufferedReader(fileReader);
			String line = reader.readLine();
			while (line != null) {
                for(int i=0;i<line.length()-3;i++){
                    String gramme1 = String.valueOf(line.charAt(i));
                    implementationDonneeMap(gramme1, donnees);
                    String gramme2 = line.substring(i,i+2);
                    implementationDonneeMap(gramme2, donnees);
                    String gramme3 = line.substring(i,i+3);
                    implementationDonneeMap(gramme3, donnees);
                }
                if(line.length()>0){
                    String gramme1 = String.valueOf(line.charAt(line.length()-1));
                    implementationDonneeMap(gramme1, donnees);
                    if(line.length()>1){
                        gramme1 = String.valueOf(line.charAt(line.length()-2));
                        implementationDonneeMap(gramme1, donnees);
                        String gramme2 = line.substring(line.length()-2);
                        implementationDonneeMap(gramme2, donnees);
                        if(line.length()>2){
                            gramme1 = String.valueOf(line.charAt(line.length()-3));
                            implementationDonneeMap(gramme1, donnees);
                            gramme2 = line.substring(line.length()-3,line.length()-1);
                            implementationDonneeMap(gramme2, donnees);
                            String gramme3 = line.substring(line.length()-3);
                            implementationDonneeMap(gramme3, donnees);
                        }
                    }
                }
				line = reader.readLine();
			}
            reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

    public static void implementationDonneeMap(String cle , Map<String, String> donnees){
        if(donnees.containsKey(cle)){
            donnees.put(cle , String.valueOf(Integer.valueOf(donnees.get(cle))+1) );
        } else {
            donnees.put(cle , "1");
        }
    }
}
