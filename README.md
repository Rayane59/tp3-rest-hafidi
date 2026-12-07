# TP 3 REST de Hafidi

Service Jakarta REST sur Payara 7, avec Java 25, LangChain4j et Gemini. Le guide fournit une liste de visites et un prix de repas estimé dans la devise du pays.

## Lancer le service

Définir la variable d’environnement `GEMINI_KEY` avant de démarrer Payara. Construire le projet avec Maven (`mvn package`) et déployer `target/tp3-rest-hafidi-1.0-SNAPSHOT.war`. Pour utiliser les URL ci-dessous, choisir `tp3-rest-hafidi` comme contexte de déploiement.

- `GET /tp3-rest-hafidi/api/hello-world` affiche le message de test personnalisé.
- `GET /tp3-rest-hafidi/api/guide/lieu/Nice` renvoie deux endroits, par défaut.
- `GET /tp3-rest-hafidi/api/guide/lieu/Paris?nb=4` renvoie quatre endroits.
- `GET /tp3-rest-hafidi/api/guide/lieu/Paris?nb=0` renvoie une erreur HTTP 400 avec un message JSON.

La racine de l’application répond HTTP 404 car le projet déclare des ressources REST et ne contient pas de page d’accueil.

[L’énoncé du TP 3](http://richard.grin.free.fr/emsi/rabat-ia/tp/tp3-rest/index.html)
