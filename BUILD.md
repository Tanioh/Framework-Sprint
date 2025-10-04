# 🚀 Build Rapide - Framework MVC Sprint 1

## Commandes Essentielles

### 1. Build du Framework
```bash
cd framework
mvn clean install
```

### 2. Build de l'Application Test
```bash
cd test-project
mvn clean package
```

### 3. Déploiement
```bash
# Copier le WAR dans Tomcat
cp test-project/target/test-mvc-app.war $CATALINA_HOME/webapps/

# Démarrer Tomcat
$CATALINA_HOME/bin/startup.sh
```

### 4. Test
Ouvrir : `http://localhost:8080/test-mvc-app/hello`

## Structure Générée

```
framework/target/
└── mvc-framework-1.0.0-SNAPSHOT.jar

test-project/target/
└── test-mvc-app.war
```

## Prérequis
- Java 8+
- Maven 3.6+
- Tomcat 9.0+

📖 **Documentation complète :** `docs/README.md` et `docs/DEPLOYMENT.md`