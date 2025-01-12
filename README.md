# Projet - CPOO5 - 2024/2025

**Membres du groupe 13**  
- **SZPUNAR Daniel** - 22208162  
- **LAUTURE Marie** - 22200613  

## Description du Projet

Notre projet a été réalisé avec **Maven**. Pour le compiler et l'exécuter, il est préférable de télécharger Maven à partir de ce lien :  
[https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)

Nous disposons également d'un **Makefile** afin de faciliter le lancement du projet. Les commandes suivantes sont disponibles :

### Commandes Makefile

- `make` : Nettoie les fichiers de compilation, compile, lance les tests puis exécute le programme.

- `make test` : Lance les tests.

- `make compilation` : Permet de seulement compiler le projet.

- `make analyzer` : Nettoie les fichiers de compilation, compile et lance le logiciel 1 (Analyzer).

- `make evaluator` : Nettoie les fichiers de compilation, compile et lance le logiciel 2 (Evaluator).

- `make clean` : Nettoie les fichiers de compilation.

**Note :** Ces commandes fonctionnent uniquement sur **Linux**. Pour Windows, il est préférable de tout exécuter manuellement avec les commandes suivantes :

- `mvn package`
- `java -cp .\build\lauture-szpunar-projet-cpoo5-24-25-0.1.jar szpunarlauture.logiciel2.EvaluatorMain`

## Détails des Logiciels

Le projet se divise en deux logiciels distincts : 

### 1. Logiciel 1 : **Analyzer**

Le logiciel **Analyzer** commence par lister les fichiers de corpus. Ensuite, chaque fichier est analysé en parallèle grâce au **multithreading** dans `TextAnalyzer`. 
Le choix du lecteur de fichier est géré par le patron de conception **Factory**, permettant ainsi d'ouvrir différents types de fichiers avec une seule commande.
Chaque type de lecteur de fichier implémente l'interface **TextReader**, qui offre les méthodes suivantes :
- `nextLine()` : Permet de lire la prochaine ligne.
- `close()` : Permet de fermer le fichier si cela est possible.

Pendant l'analyse, nous vérifions la fréquence des **n-grammes** et enregistrons ces données dans une **Map**. 
Cette map est commune à tous les analyseurs de textes au moment de l’analyse, donc nous avons choisi d’utiliser une ConcurrentHashMap pour la rendre thread safe
Finalement, ces informations sont sauvegardées dans un fichier JSON nommé `corpus_analysis.json` sous la forme suivante :

```json
{
  "files": [],
  "ngrams": {"a": 2, "b": 19}
}
```

## Logiciel 2 : Evaluator

Le logigiel **Evaluator** commence par créer une Map à partir du fichier des associations caractère ⇾ touches que nous utiliserons par la suite. 
Nous passons cette Map en paramètre à la fonction d'évaluation d'une association, accompagnée d'un chemin vers un fichier JSON contenant les n-grammes du corpus actuel. Cette fonction vérifie l'existence de ce fichier, ainsi que son contenu. 
-	Si le fichier n'existe pas, on réévalue le corpus en lançant le logiciel1. 
-	S'il existe, on va regarder les fichiers qui ont été parcourus pendant son élaboration. Si tous les fichiers présents dans le corpus ne sont pas présents, on réévalue. 
Après cette étape, on procède à une analyse n-gramme en divisant chaque n-gramme en séquence de touche avec certains caractères de remplacement grâce à la fonction replace (« vers " par exemple). 
Si le caractère n'est pas trouvé, on insère une clé nullkey venant d'un patron singleton et on calcule le score pour cette séquence de touche selon evaluate de MovementEvaluator. 
Enfin, on fait une moyenne pondérée qui sera renvoyée comme note finale de ce corpus (plus la note est basse, plus la disposition est adaptée à ce corpus).
