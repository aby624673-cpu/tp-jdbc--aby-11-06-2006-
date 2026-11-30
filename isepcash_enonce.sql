-- =====================================================================
-- TP Java JDBC avec Maven — IsepCash
-- ISEP Amadou Trawaré de Diamniadio · Département Informatique
-- Métier : Développement Back-End
--
-- Script de l'énoncé, pour MySQL 8.
-- Lancement, en administrateur :   mysql -u root -p < isepcash_enonce.sql
--
-- Il crée la base isepcash, l'utilisateur isep (mot de passe isep),
-- la table compte (partie 3) et les comptes de la partie 4.
-- Le programme Java recrée lui-même la table (DROP TABLE IF EXISTS) :
-- ce script sert à préparer le poste et à tester vos requêtes dans le
-- client mysql avant de les écrire en Java.
-- =====================================================================

-- 1. Base et utilisateur (partie « Organisation »)
CREATE DATABASE IF NOT EXISTS isepcash CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'isep'@'localhost' IDENTIFIED BY 'isep';
GRANT ALL PRIVILEGES ON isepcash.* TO 'isep'@'localhost';
FLUSH PRIVILEGES;

USE isepcash;

-- 2. Table compte (partie 3)
DROP TABLE IF EXISTS compte;

CREATE TABLE compte (
    numero    VARCHAR(9)  PRIMARY KEY,
    titulaire VARCHAR(80) NOT NULL,
    type      CHAR(3)     NOT NULL,
    solde     BIGINT      NOT NULL DEFAULT 0
);

-- 3. Comptes de départ (partie 4)
INSERT INTO compte (numero, titulaire, type, solde) VALUES ('771234567', 'Awa Diop',        'STD', 200000);
INSERT INTO compte (numero, titulaire, type, solde) VALUES ('781112233', 'Moussa Fall',     'PRM', 300000);
INSERT INTO compte (numero, titulaire, type, solde) VALUES ('701234500', 'Fatou Sarr',      'MAR',  15000);
INSERT INTO compte (numero, titulaire, type, solde) VALUES ('761010101', 'Ibrahima Ndiaye', 'STD',      0);
INSERT INTO compte (numero, titulaire, type, solde) VALUES ('751112222', 'Khady Ba',        'PRM',      0);

-- 4. Vérification
DESCRIBE compte;
SELECT * FROM compte ORDER BY numero;
