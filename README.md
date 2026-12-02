# Simulation d'un feu de forêt

Ce projet est une simulation de la propagation d'un feu de forêt
réalisée en Java avec une interface graphique Swing.

## Prérequis

- Java 17
- Maven

## Lancement du projet

Depuis la racine du projet :

```bash
mvn compile
java -cp target/classes com.forestfire.Main
```

On peut aussi lancer directement la classe `Main` depuis IntelliJ,
en utilisant la racine du projet comme répertoire de travail.

## Configuration

Les paramètres de la simulation se trouvent dans le fichier
`config/simulation.properties`.

```properties
height=5
width=7
probability=0.5
initialFires=2,3
```

- `height` : nombre de lignes.
- `width` : nombre de colonnes.
- `probability` : probabilité de propagation du feu (entre 0 et 1).
- `initialFires` : position des cases initialement en feu.

Pour ajouter plusieurs foyers,
il suffit de séparer les positions par un point-virgule.

```properties
initialFires=2,3;4,5
```

Il suffit de relancer le programme après avoir modifié le fichier.

## Fonctionnement

Chaque case de la forêt est représentée par une couleur :

- Vert : arbre intact.
- Rouge : arbre en feu.
- Gris : cendre.

Le bouton `Next step` permet de passer à l'étape suivante.
Le feu peut se propager aux quatre voisins directs d'une case en feu,
selon la probabilité définie dans le fichier de configuration.

La simulation se termine lorsqu'il ne reste plus de cases en feu.

## Organisation du projet

- `CellState` : les différents états d'une case.
- `Forest` : la grille de la forêt.
- `FireSimulation` : la propagation du feu.
- `SimulationConfig` : la lecture du fichier de configuration.
- `SimulationWindow` : l'interface graphique.
- `Main` : le lancement du programme.

## Diagramme de classes

![Diagramme de classes](docs/class-diagram.png)

[Diagramme PlantUML](docs/class-diagram.puml)

## Choix techniques

J'ai utilisé un tableau à deux dimensions pour représenter la forêt.

À chaque étape, je crée une nouvelle grille pour ne pas modifier
la grille que je suis en train de parcourir. Cela permet d'éviter
que le feu se propage plusieurs fois pendant la même étape.

J'ai choisi Swing pour avoir une interface graphique simple,
sans ajouter de dépendance supplémentaire.

## Tests

Pour lancer les tests unitaires :

```bash
mvn test
```

Les tests portent principalement sur la création de la forêt,
la propagation du feu, la condition d'arrêt et la lecture
du fichier de configuration.