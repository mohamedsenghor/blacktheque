# Blacktheque

Blacktheque est un système de gestion de bibliothèque basé sur Java, prenant en charge les services web SOAP et une architecture modulaire. Il permet la gestion des livres, des utilisateurs et des prêts, avec une séparation claire DTO/entité, des couches DAO/service robustes et les meilleures pratiques Java modernes.

## Structure du projet

```text
blacktheque/
├── metier/                # Logique métier et accès aux données (DAO, entités, DTO, services)
│   ├── src/main/java/dev/black/metier/
│   │   ├── config/        # Utilitaires de configuration et Hibernate
│   │   ├── dao/           # Interfaces et implémentations DAO
│   │   ├── dto/           # Objets de transfert de données pour requêtes/réponses
│   │   ├── entity/        # Entités JPA (Livre, Utilisateur, Prêt, etc.)
│   │   ├── exception/     # Exceptions personnalisées
│   │   ├── mapper/        # Mappers DTO <-> Entité
│   │   └── service/       # Interfaces et implémentations de services
│   └── resources/         # Propriétés de la base de données
│
├── soap/                  # Couche service web SOAP
│   ├── src/main/java/dev/black/soap/webservice/
│   │   └── service/       # Interfaces et implémentations des services SOAP
│   └── src/main/webapp/   # Ressources web (JSP, web.xml, sun-jaxws.xml)
│
├── guide/                 # Documentation et guides fonctionnels
│   ├── features.md        # Fonctionnalités fonctionnelles et techniques
│   └── test.md            # Exemples de requêtes/réponses SOAP
│
├── scripts/               # Scripts SQL pour l'installation et l'initialisation de la base
│   └── seed_data.sql
│
├── docker/                # Docker Compose pour l'orchestration des services
│   └── docker-compose.yml
│
└── pom.xml                # POM parent Maven
```

## Technologies utilisées

- Java 17
- Maven (multi-modules)
- Hibernate (JPA)
- MySQL
- SOAP (JAX-WS, Jakarta)
- Lombok
- SLF4J/Logback
- Docker Compose (pour la base de données et l'orchestration des services)
- IntelliJ IDEA (recommandé)

## Fonctionnalités principales

- Gestion des livres, utilisateurs et prêts (CRUD, recherche, pagination)
- API SOAP pour toutes les opérations métier
- Mapping DTO/entité pour une séparation claire
- Gestion des exceptions et réponses d’erreur personnalisées
- Chargement paresseux des relations entité
- Scripts SQL pour le schéma et les données d’exemple

## Comment exécuter

1. Configurez la base de données avec `scripts/seed_data.sql` et le schéma dans `guide/features.md`.
2. Utilisez Docker Compose (`docker/docker-compose.yml`) pour MySQL et l’orchestration des services si souhaité.
3. Compilez le projet avec Maven :

    ```sh
    mvn clean install
    ```

4. Déployez le `soap.war` sur Tomcat ou un autre conteneur de servlets.
5. Accédez au WSDL SOAP à : `http://localhost:9898/soap_war/bookWebService?wsdl`

    **N'oubliez pas de mettre à jour le port 9898 par votre port Tomcat en marche**

## Exemples de cas de test SOAP

Voici  un flux d'utilisation complet de l'API SOAP de Blacktheque

### Créer un livre

On commence par créer un livre avec ses informations (auteur, titre, ISBN, etc.). Le service retourne les détails du livre créé, y compris son identifiant (id).

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:createBook>
            <request>
                <author>The Gang of 4</author>
                <genre>Éducation</genre>
                <isbn>2740546479836</isbn>
                <price>25.99</price>
                <publicationYear>1994</publicationYear>
                <title>Design Patterns: Elements of Reusable Object-Oriented Software</title>
            </request>
        </ser:createBook>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:createBookResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <author>The Gang of 4</author>
                <genre>Éducation</genre>
                <id>11</id>
                <isbn>2740546479836</isbn>
                <price>25.99</price>
                <publicationYear>1994</publicationYear>
                <title>Design Patterns: Elements of Reusable Object-Oriented Software</title>
            </return>
        </ns2:createBookResponse>
    </S:Body>
</S:Envelope>
```

---

### Rechercher un livre par ISBN

On peut ensuite rechercher ce livre en utilisant son ISBN. Le service retourne les informations du livre correspondant.

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:getBookByIsbn>
            <isbn>2740546479836</isbn>
        </ser:getBookByIsbn>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:getBookByIsbnResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <author>The Gang of 4</author>
                <genre>Éducation</genre>
                <id>11</id>
                <isbn>2740546479836</isbn>
                <price>25.99</price>
                <publicationYear>1994</publicationYear>
                <title>Design Patterns: Elements of Reusable Object-Oriented Software</title>
            </return>
        </ns2:getBookByIsbnResponse>
    </S:Body>
</S:Envelope>
```

---

### Vérifier la disponibilité d'un livre

Avant d’emprunter un livre, on vérifie s’il est disponible. Le service retourne true ou false.

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:isBookAvailable>
            <isbn>2740546479836</isbn>
        </ser:isBookAvailable>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse (Disponible) :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:isBookAvailableResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>true</return>
        </ns2:isBookAvailableResponse>
    </S:Body>
</S:Envelope>
```

**Réponse (Non disponible) :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:isBookAvailableResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>false</return>
        </ns2:isBookAvailableResponse>
    </S:Body>
</S:Envelope>
```

---

### Créer un utilisateur

On crée un utilisateur avec ses informations (email, prénom, nom). Le service retourne les détails de l’utilisateur créé, y compris son identifiant (id).
**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:createUser>
            <request>
                <email>support@black.dev</email>
                <firstName>Support</firstName>
                <lastName>Black DEV TEAM</lastName>
            </request>
        </ser:createUser>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:createUserResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <email>support@black.dev</email>
                <firstName>Support</firstName>
                <id>11</id>
                <lastName>Black DEV TEAM</lastName>
            </return>
        </ns2:createUserResponse>
    </S:Body>
</S:Envelope>
```

---

### Rechercher un utilisateur par email

On peut retrouver un utilisateur à partir de son email. Le service retourne les informations de l’utilisateur.

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:getUserByEmail>
            <email>support@black.dev</email>
        </ser:getUserByEmail>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:getUserByEmailResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <email>support@black.dev</email>
                <firstName>Support</firstName>
                <id>11</id>
                <lastName>Black DEV TEAM</lastName>
            </return>
        </ns2:getUserByEmailResponse>
    </S:Body>
</S:Envelope>
```

---

### Emprunter un livre

Un utilisateur peut emprunter un livre disponible en fournissant l’ISBN du livre et son identifiant utilisateur. Le service retourne les détails du prêt (statut, dates, etc.).

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:borrowBook>
            <request>
                <isbn>2740546479836</isbn>
                <userId>11</userId>
            </request>
        </ser:borrowBook>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:borrowBookResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <bookId>11</bookId>
                <dueDate/>
                <id>11</id>
                <loanDate/>
                <status>ON_LOAN</status>
                <userId>11</userId>
            </return>
        </ns2:borrowBookResponse>
    </S:Body>
</S:Envelope>
```

---

### Retourner un livre

Enfin, l’utilisateur peut retourner le livre emprunté en fournissant l’identifiant du prêt (loanId). Le service retourne les informations mises à jour du prêt (statut RETURNED).

**Requête :**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.webservice.soap.black.dev/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:returnBook>
            <request>
                <loanId>11</loanId>
            </request>
        </ser:returnBook>
    </soapenv:Body>
</soapenv:Envelope>
```

**Réponse :**

```xml
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:returnBookResponse xmlns:ns2="http://service.webservice.soap.black.dev/">
            <return>
                <bookId>11</bookId>
                <dueDate/>
                <id>12</id>
                <loanDate/>
                <returnDate/>
                <status>RETURNED</status>
                <userId>11</userId>
            </return>
        </ns2:returnBookResponse>
    </S:Body>
</S:Envelope>
```
