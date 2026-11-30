        Partie 1
Question 1 – À quoi servent groupId, artifactId et version ?
groupId : identifie le groupe  auquel appartient le projet.

artifactId : c'est le nom du projet.

version : la version actuelle du projet.

Question 2 – Où Maven a-t-il rangé le fichier mysql-connector-j-9.1.0.jar ?
    C:\Users\Hp\.m2\repository\com\mysql\mysql-connector-j\9.1.0\mysql-connector-j-9.1.0.jar

 Question 3
La commande mvn dependency:tree affiche les dépendances du projet.
La dépendance indirecte trouvée est com.google.protobuf:protobuf-java:4.26.1.
Elle apparaît parce que le pilote MySQL Connector/J utilise cette bibliothèque. Maven la télécharge automatiquement car elle est nécessaire au fonctionnement du pilote.

 Question 4

Après l'exécution de mvn compile, Maven crée le dossier target.
Ce dossier contient notamment :
    classes/ : les fichiers Java compilés, comme Main.java Main.class ;
    generated-sources/ : les sources générées ;
    maven-status/ : les informations de compilation ;
    test-classes/ : les classes compilées des tests.

Il ne faut pas envoyer le dossier target sur GitHub, car il est généré automatiquement par Maven et peut être recréé à tout moment avec la commande mvn compile.

