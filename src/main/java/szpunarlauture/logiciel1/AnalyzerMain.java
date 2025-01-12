package szpunarlauture.logiciel1;

public class AnalyzerMain {
    public static void main(String[] args) {
        CorpusBrowser browser;
        if(args.length == 0){
            String corpusDirPath = "src/main/java/szpunarlauture/corpus";
            String jsonFilePath = "src/main/java/szpunarlauture/corpus_analysis.json";
            browser = new CorpusBrowser(corpusDirPath, jsonFilePath);
        }else{
            browser = new CorpusBrowser(args[0], args[1]);
        }
        browser.browseCorpus();
    }
}