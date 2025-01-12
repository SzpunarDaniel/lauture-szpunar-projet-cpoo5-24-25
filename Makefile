all : clean compilation
	java -cp ./build/lauture-szpunar-projet-cpoo5-24-25-0.1.jar szpunarlauture.logiciel2.EvaluatorMain

test : 
	mvn test

compilation : clean
	mvn package
	
analyzer : clean compilation
	java -cp ./build/lauture-szpunar-projet-cpoo5-24-25-0.1.jar szpunarlauture.logiciel1.AnalyzerMain

evaluator : clean compilation
	java -cp ./build/lauture-szpunar-projet-cpoo5-24-25-0.1.jar szpunarlauture.logiciel2.EvaluatorMain

clean : 
	mvn clean