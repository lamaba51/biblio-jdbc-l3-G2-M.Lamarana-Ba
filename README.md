# BiblioJDBCL3 - Gestion des livres

Application console Java (JDBC pur) pour la gestion d'une bibliothèque universitaire.

## Prérequis
- Java 17 (ou 21)
- Maven
- PostgreSQL 15+

## Installation de la base de données
1. Lancer PostgreSQL via Docker (exemple) :
   `docker run --name biblio-pg -e POSTGRES_USER=biblio -e POSTGRES_PASSWORD=biblio -e POSTGRES_DB=biblio_l3 -p 5432:5432 -d postgres:15`
2. Exécuter le script de création :
   `psql -U biblio -d biblio_l3 -f sql/schema-postgres.sql`
3. Insérer les données de test :
   `psql -U biblio -d biblio_l3 -f sql/data.sql`

## Configuration
Copier le fichier `src/main/resources/db.properties.example` vers `src/main/resources/db.properties` et adapter les identifiants.

## Lancement
Compiler le projet :
`mvn clean package`

Lancer l'application :
`java -jar target/biblio-l3-1.0.jar`
