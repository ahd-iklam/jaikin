Division du Projet Chaikin's Algorithm (3 Étudiants)
👨‍💻 Student 1: Canvas Setup & Point Management
Responsabilités:

Créer la fenêtre et le canvas (library choice: JavaFX, Swing, ou Processing)
Gérer l'input de la souris:

Détecter les clics gauches pour ajouter des points
Stocker les coordonnées des points dans une structure de données (ArrayList<Point>)


Afficher les points de contrôle:

Dessiner des petits cercles pour chaque point
Gérer l'affichage visuel des points


Bonus 1: Implémenter la fonctionnalité "Clear screen" (ex: bouton ou touche 'C')

Livrables:

Classe CanvasManager.java avec méthodes:

addPoint(int x, int y)
drawPoints(Graphics g)
clearPoints()
getPoints() → retourne la liste des points




👨‍💻 Student 2: Chaikin's Algorithm Implementation
Responsabilités:

Implémenter l'algorithme de Chaikin:

Fonction qui prend une liste de points et retourne une nouvelle liste après une itération
Calculer les points Q (25% du segment) et R (75% du segment)


Gérer les cas spéciaux:

1 point: retourner le point tel quel
2 points: retourner une ligne droite
3+ points: appliquer l'algorithme


Gérer les itérations:

Créer une méthode qui applique l'algorithme N fois (jusqu'à 7 étapes)
Stocker chaque étape dans une liste pour l'animation



Livrables:

Classe ChaikinAlgorithm.java avec méthodes:

chaikinStep(List<Point> points) → une itération
generateSteps(List<Point> initialPoints, int maxSteps) → génère toutes les étapes
drawCurve(Graphics g, List<Point> points) → dessine la courbe




👨‍💻 Student 3: Animation & Keyboard Controls
Responsabilités:

Gérer l'animation:

Cycle à travers les 7 étapes de l'algorithme
Timer/Thread pour contrôler la vitesse de l'animation
Restart automatique après l'étape 7


Gérer le clavier:

Enter: démarrer/arrêter l'animation
Escape: fermer la fenêtre
Gérer le cas où Enter est pressé sans points (afficher message optionnel)


Intégration finale:

Connecter tous les modules
Gérer le flow de l'application


Bonus 2: Implémenter le drag-and-drop des points de contrôle

Livrables:

Classe AnimationController.java avec méthodes:

startAnimation()
stopAnimation()
nextStep() → passe à l'étape suivante


Classe Main.java pour intégrer tout le projet
Gestion des KeyListeners/KeyEvents


📋 Structure Recommandée du Projet
ChaikinProject/
├── Main.java                    (Student 3 - Point d'entrée)
├── CanvasManager.java           (Student 1 - Gestion canvas & points)
├── ChaikinAlgorithm.java        (Student 2 - Algorithme)
├── AnimationController.java     (Student 3 - Animation)
└── Point.java                   (Commun - classe simple pour x,y)