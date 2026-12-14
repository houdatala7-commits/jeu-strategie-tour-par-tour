#  Jeu de stratégie au tour par tour

Jeu de combat au tour par tour sur un plateau en grille, développé en Java (Swing) à l'Université de Caen Normandie, dans le cadre du cours de méthodes de conception. Le projet met l'accent sur une architecture propre et l'utilisation de nombreux design patterns.

![Aperçu du jeu](vue.png)

## Le jeu
- Plusieurs **profils de combattants** : Tank, Sniper, Poseur, Équilibré…
- **Actions** : déplacement, tir, bouclier, pose de bombes, de mines et d'explosifs
- **Joueurs humains ou robots**, avec plusieurs stratégies (manuelle, aléatoire, chasseur…)
- Chaque joueur dispose de **sa propre vue du plateau** (visibilité des éléments)
- Partie en mode **pas à pas** ou **automatique**
- Paramètres de la partie chargés depuis un fichier **XML** (`config.xml`)

##  Architecture et design patterns
Architecture **MVC** (`modele`, `vue`, `controleur`), avec :

| Pattern | Utilisation |
|---------|-------------|
| **Fabrique** | Création des combattants selon leur profil (`FabriqueTank`, `FabriqueSniper`…) |
| **Stratégie** | Comportement des joueurs (`StrategieManuelle`, `StrategieChasseur`…) et remplissage du plateau |
| **État** | Cycle de vie de la partie (`EtatEnCours`, `EtatTerminee`) |
| **Proxy** | Vue restreinte du plateau pour chaque joueur (`ProxyJoueur`) |
| **Composite** | Zones d'effet des explosions (`ZoneCase`, `ZoneComposite`) |
| **Observateur** | Notification des vues lors des événements de la partie (`EcouteurPartie`) |

## Lancer le projet

Prérequis : Java (JDK) et Apache Ant.

```bash
cd livraison
ant run
```

📄 Le rapport de conception est disponible dans [livraison/rapport](livraison/rapport/).
