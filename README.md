# Spring Hibernate Demo

## Description

Ce projet est une application Java utilisant **Spring** et **Hibernate** pour gérer la persistance des données dans une base **MySQL**.
Il montre comment configurer l’injection de dépendances, la gestion des transactions et l’implémentation d’un DAO pour effectuer des opérations CRUD sur une entité.

## Technologies utilisées

* Java
* Spring Framework
* Hibernate ORM
* Maven
* MySQL

## Structure du projet

```
src/
 └── main/
     ├── java/
     │   ├── dao/
     │   │   └── IDao.java
     │   ├── entities/
     │   │   └── Product.java
     │   ├── metier/
     │   │   └── ProductDaoImpl.java
     │   └── util/
     │       └── HibernateConfig.java
     └── resources/
         └── application.properties

```

## Entité

L’entité principale du projet est **Product** :

* id : identifiant
* name : nom du produit
* price : prix

Hibernate crée automatiquement la table correspondante dans la base de données.

## DAO

Une interface générique `IDao<T>` définit les opérations CRUD :

* create()
* delete()
* update()
* findById()
* findAll()

La classe `ProductDaoImpl` implémente ces méthodes pour l’entité Product.

## Configuration Spring et Hibernate

La classe `HibernateConfig` configure :

* la connexion MySQL
* le SessionFactory Hibernate
* le TransactionManager
* le scan des composants Spring

## Test du projet

La classe `Presentation2` permet de tester l’application :

1. Charger le contexte Spring
2. Récupérer le DAO
3. Créer un produit
4. Sauvegarder le produit dans la base de données

Si tout est correctement configuré, le produit sera enregistré dans MySQL et un message s’affichera dans la console.

## Extension possible

Ajouter une entité `Category` et créer une relation avec `Product` en utilisant l’annotation `@ManyToOne`.
---
<img width="1920" height="1080" alt="Screenshot (764)" src="https://github.com/user-attachments/assets/ad16223c-0eab-4887-b317-0e7c2356248b" />
<img width="1920" height="1080" alt="Screenshot (765)" src="https://github.com/user-attachments/assets/0c8d68a1-e3e6-4807-80ab-3d6994d2ec77" />
<img width="1920" height="1080" alt="Screenshot (766)" src="https://github.com/user-attachments/assets/8dff60fc-aebf-48f6-bbf5-25eb3478a6c9" />
<img width="1920" height="1080" alt="Screenshot (767)" src="https://github.com/user-attachments/assets/cc8d255d-d1d4-43fd-b5a7-eedbf00b39ea" />
<img width="1920" height="1080" alt="Screenshot (768)" src="https://github.com/user-attachments/assets/d2c04aa7-94cb-42cc-8d73-820fe8a14f17" />
<img width="1920" height="1080" alt="Screenshot (769)" src="https://github.com/user-attachments/assets/24505939-c718-46c7-b8d3-966a8e26bfbe" />

## Auteur

Projet réalisé dans le cadre du TP Spring et Hibernate.
