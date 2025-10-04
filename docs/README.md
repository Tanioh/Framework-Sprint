# Framework MVC from Scratch - Sprint 1

## 🎯 Objectif du Sprint 1

Mettre en place la base du framework MVC avec un **FrontServlet** capable d'intercepter toutes les requêtes HTTP de l'application de test.

> **Objectif principal :** Peu importe l'URL tapée par l'utilisateur, elle doit passer par le FrontServlet qui se contente d'afficher l'URL demandée.

## 📁 Structure du Projet

```
mvc-framework-project/
├── framework/                 # Le framework MVC (packagé en JAR)
│   ├── src/main/java/com/yourframework/core/
│   │   └── FrontServlet.java
│   └── pom.xml
├── test-project/              # Projet de test utilisant le framework (packagé en WAR)
│   ├── src/main/webapp/
│   │   ├── WEB-INF/web.xml
│   │   └── index.html
│   └── pom.xml
└── docs/                      # Documentation du framework
    ├── README.md
    └── DEPLOYMENT.md
```

## 🚀 Fonctionnalités Implémentées

### ✅ FrontServlet
- **Classe :** `com.yourframework.core.FrontServlet`
- **Fonction :** Intercepte toutes les requêtes HTTP vers `/*`
- **Affichage :** URL demandée avec détails complets de la requête
- **Méthodes supportées :** GET et POST

### ✅ Configuration Maven
- **Framework :** Packaging JAR (`mvc-framework-1.0.0-SNAPSHOT.jar`)
- **Test-project :** Packaging WAR (`test-mvc-app.war`)
- **Dépendances :** Servlet API 4.0.1, JSTL, JSP API

### ✅ Configuration Web
- **web.xml :** Configuration complète du FrontServlet
- **URL Pattern :** `/*` pour intercepter toutes les requêtes
- **Encodage :** UTF-8 configuré
- **Gestion d'erreurs :** Pages 404 et 500

## 🛠️ Prérequis

- **Java :** JDK 8 ou supérieur
- **Maven :** 3.6+ pour la compilation
- **Tomcat :** 9.0+ pour le déploiement
- **IDE :** IntelliJ IDEA, Eclipse, ou VS Code

## 📦 Build et Déploiement

### 1. Build du Framework (JAR)

```bash
cd framework
mvn clean install
```

**Résultat :** `framework/target/mvc-framework-1.0.0-SNAPSHOT.jar`

### 2. Build du Projet Test (WAR)

```bash
cd test-project
mvn clean package
```

**Résultat :** `test-project/target/test-mvc-app.war`

### 3. Déploiement sur Tomcat

1. Copier `test-mvc-app.war` dans `TOMCAT_HOME/webapps/`
2. Démarrer Tomcat
3. Accéder à : `http://localhost:8080/test-mvc-app/`

## 🧪 Tests

### URLs de Test

Une fois déployé, tester ces URLs :

- `http://localhost:8080/test-mvc-app/abc`
- `http://localhost:8080/test-mvc-app/hello`
- `http://localhost:8080/test-mvc-app/world`
- `http://localhost:8080/test-mvc-app/test/nested`
- `http://localhost:8080/test-mvc-app/users/123`
- `http://localhost:8080/test-mvc-app/products?category=electronics`

### Résultat Attendu

Le **FrontServlet** doit intercepter chaque requête et afficher :
- L'URL complète demandée
- Le context path
- Le servlet path
- Les paramètres de requête
- La méthode HTTP utilisée

## 🏗️ Architecture Technique

### FrontServlet
```java
public class FrontServlet extends HttpServlet {
    // Intercepte GET et POST
    // Affiche les détails de la requête
    // Log dans la console du serveur
}
```

### Configuration web.xml
```xml
<servlet-mapping>
    <servlet-name>FrontServlet</servlet-name>
    <url-pattern>/*</url-pattern>
</servlet-mapping>
```

## 📋 Checklist Sprint 1

- [x] ✅ Créer le FrontServlet
- [x] ✅ Configurer Maven (framework JAR + test-project WAR)
- [x] ✅ Configurer web.xml avec mapping `/*`
- [x] ✅ Créer page d'accueil de test
- [x] ✅ Structure de projet complète
- [ ] ⏳ Build et test avec Maven (nécessite installation Maven)
- [ ] ⏳ Déploiement sur Tomcat (nécessite Tomcat)

## 🔄 Prochaines Étapes (Sprint 2+)

1. **Routing :** Système de routes avec annotations
2. **Controllers :** Gestion des contrôleurs MVC
3. **Views :** Système de templates et vues
4. **Models :** Intégration base de données
5. **Middleware :** Filtres et intercepteurs

## 📞 Support

Pour toute question ou problème :
1. Vérifier la configuration Tomcat
2. Contrôler les logs du serveur
3. Valider le déploiement du WAR
4. Tester les URLs de base

---

**Version :** 1.0.0-SNAPSHOT  
**Sprint :** 1  
**Status :** ✅ Complété