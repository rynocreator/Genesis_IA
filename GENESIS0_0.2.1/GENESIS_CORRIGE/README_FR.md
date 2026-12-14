# GENESIS 0.2.0

## Ce que contient cette version
Cette archive est un prototype Android natif :
- écran d'accueil GENESIS ;
- affichage de la mémoire système Android ;
- bouton d'actualisation ;
- présentation des rôles prévus pour l'écosystème.

## Ce qui n'est pas encore implémenté
- aucun modèle de langage n'est embarqué ou connecté ;
- les rôles affichés ne sont pas encore des agents autonomes ;
- pas de chat utilisateur/GENESIS ni de chat interne ;
- pas de recherche Internet ;
- pas d'observation automatique de l'écran ;
- pas de mesure RAM par agent ;
- pas d'auto-amélioration ou de création automatique d'agents.

Ces limites sont affichées volontairement pour ne pas faire croire que des fonctions sont déjà opérationnelles.

## Compatibilité de compilation
- Android Gradle Plugin : 8.7.3
- Gradle requis : 8.9
- JDK requis : 17
- compileSdk : 35
- minSdk : 26
- Kotlin : 2.0.21

## Ouvrir dans Android Studio
1. Extraire entièrement le ZIP dans un dossier simple, par exemple `C:\Users\VotreNom\Downloads\GENESIS_CORRIGE`.
2. Dans Android Studio, choisir **Open** puis sélectionner le dossier `GENESIS_CORRIGE` (celui qui contient `settings.gradle`).
3. Accepter la synchronisation Gradle et laisser Android Studio télécharger les composants nécessaires.
4. Si Android Studio demande un JDK, sélectionner JDK 17.
5. Pour générer l'APK : **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. L'APK debug est normalement créé dans `app/build/outputs/apk/debug/app-debug.apk`.

## Important : Gradle Wrapper
Cette archive ne contient pas `gradlew`, `gradlew.bat` ni `gradle-wrapper.jar`. Le fichier binaire officiel n'était pas disponible dans l'environnement de préparation. Android Studio doit donc disposer d'une installation/configuration Gradle utilisable pour synchroniser le projet. Si la synchronisation échoue en indiquant que le wrapper est absent, il faudra générer le wrapper Gradle 8.9 depuis une installation Gradle locale, ou me transmettre le message d'erreur exact.

## Sécurité
Le prototype ne demande aucune permission sensible. Les fonctions de capture d'écran, d'accessibilité, de réseau et d'exécution de code ne doivent être ajoutées qu'avec des permissions explicites, des contrôles visibles et des limites de sécurité.
