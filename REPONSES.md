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


    Partie 2
Question 5 
Cela nous a permis de constater qu'un mauvais mot de passe provoque une SQLException et un BUILD FAILURE.Ceux qui bloque la connection avec la base de donnees


Question 6 Que se passe-t-il si on retire la dépendance mysql-connector-j du pom.xml ?

    Si on retire la dépendance mysql-connector-j, le programme ne dispose plus du pilote JDBC necessaire pour communiquer avec MySQL.
    java.sql.SQLException: No suitable driver found for jdbc:mysql://localhost:3306/isepcash...
    Cette erreur signifie que Java ne trouve aucun pilote capable de gérer l'URL de connexion MySQL.
    Il faut donc ajouter à nouveau la dépendance mysql-connector-j dans le fichier pom.xml pour permettre à Java de communiquer avec MySQL.

    Qestion 7 Pourquoi ne faut-il jamais pousser un vrai mot de passe dans db.properties sur GitHub ?
    C'est parce que faut jamais mettre certains de ces informations personnelles sur Github.Cela peut causer certains attaques on peut aussi acceder a ta bqse de donnees tout en modifiant ou supprimer des donnees.

        Partie 3 
    Question 8 — Pourquoi commencer par DROP TABLE IF EXISTS ?
        on verifie d'abord si lq table comte existe avant de le creer.Si la table existe on le supprime et on cree a nouveau la table compte.
    Qestion 9 Pourquoi colonnes() utilise-t-elle executeQuery et pas executeUpdate ?            
        Parce que SHOW COLUMNS FROM compte renvoie les lignes obtenues (ResultSet ) de la table compte et la fonction colonnes() execute une requete avec SHOW.Alors que pour executeUpdate elle execute des requetes avec CREATE , DROP, UPDATE , DELETE, ALTER, INSERT et renvoie le nombre de lignes touchees.
        Parie 4
    Question 10
        Le doublon indique que le numero de telephone inserer existe deja car ici dans la table compte c'est le numero qui est le cle primaire et un cle primaire doit etre unique pqs de repetition.L'exception signqle est le SQLIntegrityConstraintViolationException.
    Question 11
    Lorsqu'on ajoute  Ndeye N'Diaye avec l apostrophe, MySQL déclenche une exception SQLSyntaxErrorException.C'est parce que les apostrophe peut perturber les requetes SQL.Pour résoudre ce problème, il faut utiliser les requête préparée.

        Partie 5
    Question 12 Que se passe-t-il si on appelle rs.getString("numero") sans appeler rs.next() ?
    Une exception SQLException se produit, car le curseur du ResultSet n'est pas encore positionné sur une ligne.
    Question 13 Pourquoi if (rs.next()) suffit-il dans trouver() ?
        Parce qu'on recherche un seul compte à partir de son clé primaire.Si le compte existe, rs.next() retourne true et sinon rs.next() retourne false.
    Question 14 Pourquoi utiliser SUM() en SQL plutôt que de calculer la somme en Java ?
        Parce que MySQL effectue directement le calcul avec sa fonction SUM() sur les données de la base.

         Partie 6

    Question 15: Pourquoi utiliser solde = solde + 50000 plutôt que de lire   le solde en Java, de faire l'addition puis de réécrire le résultat ?
        Cette méthode permet de réaliser directement le calcul dans la base de données. Elle évite de faire plusieurs opérations (lecture, calcul et écriture) et réduit les risques de problèmes lorsque plusieurs utilisateurs modifient le même compte enconre et encore .

    Question 16: Que se passerait-il si on oubliait la clause WHERE dans bonusParType ? Comment la valeur retournée permettrait-elle de le savoir ?
        Sans WHERE, le bonus serait ajouté au solde de tous les comptes au lieu des seuls comptes du type demandé. La méthode retournerait le nombre total de comptes modifiés. On pourrait donc détecter une anomalie en comparant ce nombre au nombre de comptes du type concerné.
        Partie 7
        Question 17: Quelle est la différence entre DELETE, TRUNCATE et DROP ?
             -DELETE FROM compte : supprime les lignes, mais conserve la      structure de la table.
            - TRUNCATE TABLE compte : vide toute la table, mais conserve sa structure.
            - DROP TABLE compte : supprime complètement la table et sa structure.
        Question 18: Quelle précaution prendre avant un DELETE avec un WHERE complexe ?
            Exécuter d'abord un SELECT avec la même condition pour vérifier les lignes concernées 
                SELECT * FROM compte WHERE solde = 0;Cela nous permet de verifier les comptes qui seront supprimes