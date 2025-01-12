package szpunarlauture.logiciel1;

public class AnalyzerMain {
    public static void main(String[] args) {
        CorpusBrowser browser = new CorpusBrowser(args[0], args[1]);
        browser.browseCorpus();
    }
}