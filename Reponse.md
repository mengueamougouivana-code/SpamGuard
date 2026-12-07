# Rapport de réponses - Travaux Dirigés SpamGuard

Ce document regroupe les réponses aux questions posées dans les différentes parties du TP.

## Partie 1 : Machine Learning et API

### Q1 : Un « modèle » qui répond toujours ham aurait quelle exactitude sur ce dataset ? Pourquoi l'exactitude seule est-elle donc trompeuse ?
Le dataset SMS Spam Collection contient environ 13 % de spams et 87 % de messages normaux (ham). Un modèle qui prédit toujours "ham" aurait donc une exactitude d'environ **87 %**. 
Cependant, l'exactitude seule est trompeuse car elle ne montre pas que le modèle est incapable de détecter la moindre arnaque. Son rappel (recall) pour la classe spam serait de **0**. Dans un contexte de sécurité, un modèle avec 87 % d'exactitude mais 0 % de rappel est inutile.

### Q2 : Pour un filtre anti-arnaque, quelle erreur est la plus grave : un faux positif ou un faux négatif ? Quelle métrique faut-il surveiller en priorité ?
*   **Faux négatif** (un spam classé comme ham) : C'est l'erreur la plus grave car l'utilisateur reçoit l'arnaque et risque de se faire piéger.
*   **Faux positif** (un message normal classé comme spam) : C'est gênant mais moins dangereux (l'utilisateur peut vérifier par lui-même).
Il faut donc surveiller en priorité le **Rappel (Recall)** de la classe spam (la capacité à attraper un maximum d'arnaques), ou le **F1-score** si l'on souhaite un bon équilibre entre précision et rappel.

---

## Partie 3 : Android et Architecture

### Q3 : Fermez complètement l'application puis rouvrez-la. Que devient l'historique ? Pourquoi ? Comment le conserver ?
*   **Que devient l'historique ?** Il disparaît totalement (la liste est vide au redémarrage).
*   **Pourquoi ?** L'historique est stocké dans une liste `MutableLiveData` en mémoire vive, gérée par le `AnalyseRepository` (qui est un Singleton). Lorsque l'application est fermée, le processus Android est tué par le système et la mémoire est vidée. Rien n'est sauvegardé sur le disque.
*   **Comment le conserver ?** Comme dans le TP « Carnet de Personnes », il faudrait utiliser une base de données locale comme **Room** (ou SQLite) pour sauvegarder chaque analyse au moment de son ajout, et recharger cette liste depuis la base de données au démarrage de l'application.

---

## Explications techniques et Architecture (Pour la soutenance)

### 1. Le Singleton `AnalyseRepository`
Le Repository est un Singleton (`getInstance()`). Cela permet de partager la même instance de la classe entre `MainActivity` et `HistoriqueActivity`. Ainsi, quand on ajoute une analyse dans `MainActivity`, elle est immédiatement disponible dans la liste observable de `HistoriqueActivity` sans avoir à recharger les données depuis le réseau.

### 2. L'utilisation de `DiffUtil` et `ListAdapter`
Dans l'écran Historique, l'adaptateur hérite de `ListAdapter` et utilise `DiffUtil`. C'est une optimisation : au lieu de recréer toute la liste à chaque modification (ce qui est coûteux), `DiffUtil` calcule la différence entre l'ancienne et la nouvelle liste et ne met à jour que les éléments qui ont changé (identifiés ici par l'horodatage).

### 3. La gestion du conflit Git (Étapes 5 et 6)
Les Étapes 5 (Historique, Étudiant A) et 6 (À propos du modèle, Étudiant B) modifiaient les mêmes fichiers (`menu_main.xml` et `AndroidManifest.xml`). Lors de la fusion des Pull Requests, GitHub a détecté un conflit. Nous l'avons résolu en utilisant l'éditeur web de GitHub : nous avons supprimé les marqueurs de conflit (`<<<<<<<`, `=======`, `>>>>>>>`) et conservé les modifications des deux branches (les deux items de menu et les deux déclarations `<activity>`).

### 4. Le rôle du `@SerializedName`
L'API Python renvoie des données au format `snake_case` (ex: `probabilite_spam`), mais les conventions Java privilégient le `camelCase` (ex: `probabiliteSpam`). L'annotation `@SerializedName` indique à la librairie Gson le nom de la clé JSON à lire, permettant de garder un code Java propre.

### 5. Le pipeline de Machine Learning
Le modèle est un pipeline `scikit-learn` qui associe un `TfidfVectorizer` (pour convertir le texte en vecteurs de nombres) et un classifieur Naive Bayes. L'API FastAPI charge ce modèle une seule fois au démarrage (`joblib.load`) pour des raisons de performance, et expose des routes REST permettant de faire des prédictions (POST /api/analyser) et de récupérer les métriques (GET /api/modele).