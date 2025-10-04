# Guide de Déploiement - Framework MVC Sprint 1

## 🎯 Objectif

Ce guide vous accompagne pour déployer et tester le framework MVC Sprint 1 sur Apache Tomcat.

## 📋 Prérequis

### Logiciels Requis

1. **Java Development Kit (JDK)**
   - Version : JDK 8 ou supérieur
   - Vérification : `java -version` et `javac -version`

2. **Apache Maven**
   - Version : 3.6 ou supérieur
   - Vérification : `mvn -version`
   - Installation : [https://maven.apache.org/install.html](https://maven.apache.org/install.html)

3. **Apache Tomcat**
   - Version : 9.0 ou supérieur
   - Téléchargement : [https://tomcat.apache.org/download-90.cgi](https://tomcat.apache.org/download-90.cgi)

## 🛠️ Installation et Configuration

### 1. Installation de Maven (si nécessaire)

#### Windows
```powershell
# Télécharger Maven depuis le site officiel
# Extraire dans C:\Program Files\Apache\maven
# Ajouter au PATH : C:\Program Files\Apache\maven\bin
```

#### Linux/Mac
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install maven

# macOS avec Homebrew
brew install maven
```

### 2. Installation de Tomcat

#### Windows
1. Télécharger Tomcat 9.0 (ZIP)
2. Extraire dans `C:\Program Files\Apache\Tomcat`
3. Définir `CATALINA_HOME=C:\Program Files\Apache\Tomcat`

#### Linux/Mac
```bash
# Télécharger et extraire
wget https://downloads.apache.org/tomcat/tomcat-9/v9.0.x/bin/apache-tomcat-9.0.x.tar.gz
tar -xzf apache-tomcat-9.0.x.tar.gz
sudo mv apache-tomcat-9.0.x /opt/tomcat
```

## 🚀 Processus de Build

### Étape 1 : Build du Framework

```bash
# Naviguer vers le dossier framework
cd mvc-framework-project/framework

# Nettoyer et compiler le framework
mvn clean install

# Vérifier la génération du JAR
ls target/mvc-framework-1.0.0-SNAPSHOT.jar
```

**Résultat attendu :**
- ✅ `framework/target/mvc-framework-1.0.0-SNAPSHOT.jar` créé
- ✅ JAR installé dans le repository Maven local

### Étape 2 : Build du Projet Test

```bash
# Naviguer vers le dossier test-project
cd ../test-project

# Compiler et packager l'application
mvn clean package

# Vérifier la génération du WAR
ls target/test-mvc-app.war
```

**Résultat attendu :**
- ✅ `test-project/target/test-mvc-app.war` créé
- ✅ WAR prêt pour déploiement

## 📦 Déploiement sur Tomcat

### Méthode 1 : Déploiement Manuel

```bash
# Copier le WAR dans webapps
cp test-project/target/test-mvc-app.war $CATALINA_HOME/webapps/

# Démarrer Tomcat
$CATALINA_HOME/bin/startup.sh    # Linux/Mac
$CATALINA_HOME/bin/startup.bat   # Windows
```

### Méthode 2 : Déploiement via Manager

1. Accéder à `http://localhost:8080/manager/html`
2. Utiliser "Deploy" pour uploader `test-mvc-app.war`
3. Vérifier le déploiement dans la liste des applications

### Méthode 3 : Déploiement Maven (Optionnel)

```bash
# Dans test-project/
mvn tomcat7:deploy
```

## 🧪 Tests et Validation

### 1. Vérification du Déploiement

```bash
# Vérifier que Tomcat est démarré
curl http://localhost:8080/

# Vérifier l'application
curl http://localhost:8080/test-mvc-app/
```

### 2. Tests du FrontServlet

Ouvrir un navigateur et tester ces URLs :

#### Tests de Base
- `http://localhost:8080/test-mvc-app/` → Page d'accueil
- `http://localhost:8080/test-mvc-app/ou/test` → FrontServlet

#### Tests Avancés
- `http://localhost:8080/test-mvc-app/abc`
- `http://localhost:8080/test-mvc-app/hello/world`
- `http://localhost:8080/test-mvc-app/users/123`
- `http://localhost:8080/test-mvc-app/products?id=456`

### 3. Validation des Résultats

Pour chaque URL testée, vérifier :
- ✅ Le FrontServlet intercepte la requête
- ✅ L'URL complète est affichée
- ✅ Les détails de la requête sont visibles
- ✅ Aucune erreur 404 ou 500

## 🔧 Dépannage

### Problème : Maven non trouvé
```bash
# Vérifier l'installation
mvn -version

# Si erreur, vérifier le PATH
echo $PATH | grep maven
```

### Problème : Port 8080 occupé
```bash
# Changer le port dans server.xml
vim $CATALINA_HOME/conf/server.xml
# Modifier : <Connector port="8080" → <Connector port="8081"
```

### Problème : WAR non déployé
```bash
# Vérifier les logs Tomcat
tail -f $CATALINA_HOME/logs/catalina.out

# Vérifier les permissions
ls -la $CATALINA_HOME/webapps/
```

### Problème : Erreur 404 sur /ou/*
1. Vérifier `web.xml` : mapping correct
2. Vérifier logs : FrontServlet chargé
3. Tester URL exacte : `/test-mvc-app/ou/test`

## 📊 Logs et Monitoring

### Logs Tomcat
```bash
# Logs principaux
tail -f $CATALINA_HOME/logs/catalina.out

# Logs d'accès
tail -f $CATALINA_HOME/logs/localhost_access_log.*.txt
```

### Logs Application
Le FrontServlet log chaque requête :
```
FrontServlet - Requête interceptée : /test-mvc-app/ou/test [GET]
```

## ✅ Checklist de Déploiement

- [ ] JDK installé et configuré
- [ ] Maven installé et fonctionnel
- [ ] Tomcat installé et configuré
- [ ] Framework compilé (JAR généré)
- [ ] Application compilée (WAR généré)
- [ ] WAR déployé dans Tomcat
- [ ] Tomcat démarré
- [ ] Page d'accueil accessible
- [ ] FrontServlet répond aux requêtes /ou/*
- [ ] Tests de validation passés

## 🎉 Résultat Final

Une fois tous les tests passés, vous devriez avoir :

1. **Framework MVC** opérationnel
2. **FrontServlet** interceptant toutes les requêtes `/ou/*`
3. **Application de test** déployée et fonctionnelle
4. **Base solide** pour les prochains sprints

---

**Prochaine étape :** Sprint 2 - Système de routing et contrôleurs