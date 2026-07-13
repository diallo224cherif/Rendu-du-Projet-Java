# TP Lambda & Flux

### Récupérer le projet

`git clone git@github.com:KeligMartin/tp-stream-iabd.git`

### Contexte

Vous disposez d'un code à trou, le but de ce TP est de remplir le code afin de le faire fonctionner, évidemment, mais surtout de comprendre et manipuler les streams et lambdas, comme le veut le cours.

Chaque méthode possède un commentaire expliquant le comportement que celle ci doit avoir.

Je reste évidemment disponible pour répondre à toute question si besoin. Bon courage !

### Attentes

Chaque méthode doit être correctement développée à l'aide de streams mais aussi de lambdas, qui sont déclarés en haut de chaque fichier, mais pas encore développée, vous allez donc devoir développer les lambdas ET les streams.

Si les lambdas fournies (en tant que variables) ne sont pas utilisées dans les streams, mais que vous les utilisez à la volée (ex: `list.stream().map(obj -> obj.toOtherObj()`) seule la moitié des points sera accordée.

### Pré-requis

Java 25 & Maven

### Structure du projet

```
src/main/java/fr/esgi
│   
└───exo
│   │   part1   <-- Filtre et transformation (à modifier !)
│   │   part2   <-- Aggrégation et statistiques (à modifier !)
│   │   part3   <-- Tri et Top (à modifier !)
│   │   part4   <-- Parallélisme (à modifier !)
│   │   part5   <-- Utilitaires (à modifier !)
│ 
└───models
│       │   Category.java       <-- catégorie des Products, pratique pour grouper n'est-ce pas ? (pas touche ! 😡) 
│       │   Product.java        <-- Product contenu dans une transaction (pas touche ! 😡) 
│       │   Purchasable.java    <-- Interface qui définit les méthodes d'un Product (pas touche ! 😡) 
│       │   Transaction.java    <-- La transaction (ce que vous allez manipuler pendant les exercices) (pas touche ! 😡) 
│       │   User.java           <-- La personne qui a fait la transaction (pas touche ! 😡) 
│ 
└───utils
│   │   TransactionGenerator.java  <-- genere les générations dans le App.java (pas touche ! 😡) 
│
│   App.java <-- c'est là que je lance votre code (pas touche ! 😡) 
```

### Notation

Chaque méthode correctement dévelopée rapportera 1 point, pour un total de 17 points. Les 3 points restants correspondent au bonus de la partie 5 et seront obtenables SI ET SEULEMENT SI les 17 points précédents sont obtenus.

### Rendu

Le rendu doit-être fait via github, dont le lien du repository doit être envoyé par mail à l'adresse suivante : kmartin16@myges.fr avec le format suivant : NOM - Prénom - CLASSE - TP Lambdas & Streams

exemple : MARTIN - Kelig - IABD1 - TP Lambdas et Streams

