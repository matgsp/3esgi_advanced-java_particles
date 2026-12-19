# Particules

Application JavaFX qui affiche 150 particules colorées se déplaçant en plein écran,
rebondissant sur les bords et entre elles.

Lancement : `mvn javafx:run`
Touches : **Espace** met en pause / relance, **Échap** quitte.

## Classes

### `eductive.model` (logique, aucun import JavaFX)

- **`Particle`** : une particule (position, vitesse, rayon, couleur). Sait se déplacer,
  rebondir sur les bords d'un rectangle, détecter une collision avec une autre particule
  et résoudre cette collision (choc élastique, masses égales).
- **`ParticleColor`** : une couleur RGB indépendante de toute technologie d'affichage,
  avec une fabrique `random(Random)` qui tire une teinte au hasard.
- **`Simulation`** : le monde. Crée les 150 particules à des positions libres (sans
  chevauchement), avec une vitesse initiale de 150 px/s dans une direction aléatoire ;
  fait avancer le temps (`update(dt)`), gère la pause, et calcule la somme des carrés
  des vitesses (utile pour vérifier que les collisions conservent l'énergie).

### `eductive.view` (affichage, ~90 lignes)

- **`ParticlesApp`** : point d'entrée JavaFX. Crée la `Simulation` et un `Circle` par
  particule, les garde synchronisés à chaque frame d'une `AnimationTimer`, et traduit
  les touches Espace/Échap en appels au modèle. Ne contient aucune logique de
  déplacement ou de collision : elle lit l'état du modèle et dessine.

## Choix de conception

- **Pas de `Circle` dans `Particle`** : le modèle ne connaît que des coordonnées et une
  couleur abstraite (`ParticleColor`). C'est `ParticlesApp` qui crée et positionne les
  `Circle` JavaFX à partir de l'état des particules, jamais l'inverse.
- **Vitesse en pixels par seconde, pas par frame** : `Particle.move(dt)` utilise un
  delta de temps réel calculé à partir de l'horloge de l'`AnimationTimer`, donc le
  mouvement ne dépend pas du framerate.
- **Masses égales** : comme toutes les particules ont le même rayon et la même masse,
  la collision élastique se réduit à un échange des composantes de vitesse le long de
  la normale de contact — pas besoin de champ `mass` séparé.
- **Pas de `instanceof`** : une seule classe `Particle` au comportement uniforme, donc
  le besoin ne s'est jamais présenté.
