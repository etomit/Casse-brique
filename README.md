# Casse-briques

Petit casse-briques en Java (Swing/AWT), écrit en 2023. Renvoyez la balle avec
la barre et détruisez les 40 briques pour gagner.

![Capture du jeu](docs/capture.png)

## Règles

- 4 rangées de 10 briques. Plus une brique est basse, plus elle est solide :
  de 1 coup (rangée du haut, verte) à 4 coups (rangée du bas, bleu foncé).
  La couleur change à chaque coup reçu.
- Si la balle passe sous la barre, elle est replacée au-dessus de la barre
  (pas de vies ni de fin de partie).
- « Victoire! » s'affiche quand toutes les briques sont détruites.

## Commandes

| Touche  | Action                   |
|---------|--------------------------|
| ←       | Déplacer la barre à gauche |
| →       | Déplacer la barre à droite |

Fermer la fenêtre pour quitter.

## Compiler et lancer

Il faut un JDK 8 ou plus récent. Depuis la racine du dépôt :

```sh
javac -d out src/*.java
java -cp out CasseBriqueJeu
```

## Technique

- Java, Swing/AWT (bibliothèque standard uniquement, aucune dépendance)
- Boucle de jeu cadencée par un `javax.swing.Timer` (~100 images/s)
- `src/` : `CasseBriqueJeu` (fenêtre, boucle, collisions), `Sprite` (classe
  de base), `Balle`, `Barre`, `Brique`
