# The Watcher — Forge 1.21.1

Projet de mod d'horreur pour **Minecraft Java 1.21.1 / Forge 52.x**, compilé avec Java 21.

## Fonctionnalités déjà posées

- **Le Veilleur** : zombie personnalisé qui se camoufle lorsqu'il suit une cible à distance et redevient visible à l'approche.
- **Apparitions nocturnes** : faible chance de le faire apparaître près d'un joueur pendant la nuit, à l'écart de celui-ci.
- **Hallucinations** : sons de grotte et volutes de fumée aléatoires, sans apparition d'ennemi.
- **Sanctuaire maudit** : fabrique le bloc avec 4 briques deepslate autour d'une améthyste; un clic droit avec un éclat d'améthyste déclenche le rituel et débloque la progression du joueur.
- **Ambiance** : teinte de brume nocturne et sons inquiétants réutilisant les ressources audio du jeu.

## Construire et lancer

1. Installer un JDK 21 et Gradle 8.8 ou plus récent.
2. À la racine du dépôt, lancer `gradle build`.
3. Lancer `gradle runClient` pour démarrer le client de développement.
4. Le JAR est généré dans `build/libs/`.

Le dépôt ne contient pas le Gradle Wrapper; utilise une installation locale de Gradle.

## Fabrication

Le bloc du sanctuaire est disponible dans l'inventaire créatif, onglet décoration. Le rituel consomme un éclat d'améthyste, active le sanctuaire et marque la progression dans les données persistantes du joueur.
