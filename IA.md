# Utilisation de l’IA — TP 3 REST

J’ai demandé à l’IA de réaliser le TP 3. Elle a préparé le projet Maven, écrit le service REST et le bonus, exécuté les tests sur Payara avec Gemini, puis créé et poussé les quatre commits. Ce fichier a également été mis en forme avec l’IA.

## 1. Chemin trop long lors du commit Git

- **Problème rencontré** — Le projet compilait, mais `git add` refusait `GuideTouristiqueResource.java` avec le message `Filename too long`.
- **Raison de l’utilisation de l’IA** — L’erreur est apparue pendant la publication de l’étape REST que j’avais confiée à l’IA.
- **Prompt utilisé** — « non realise tout le TP3 toi meme avec la meme facon que tu a fais TP1 et TP0 ». La publication faisait partie de cette demande. Reformulation pour ce problème — « Regle moi le probleme de commit avec explication ».
- **Réponse de l’IA** — Elle a exécuté `git config --local core.longpaths true` dans le dépôt du TP 3. Git a ensuite accepté le fichier et le commit de l’étape REST a été poussé.
- **Ce que j’ai appris** — Un projet peut compiler alors que Git refuse un de ses fichiers à cause de la longueur du chemin sous Windows. L’option `--local` applique le réglage au dépôt courant.

## 2. Vérification des réponses REST et JSON

- **Problème rencontré** — Il fallait vérifier que la route lisait le lieu dans l’URL et que sa réponse avait le bon format, d’abord avec un tableau, puis avec les données de Gemini.
- **Raison de l’utilisation de l’IA** — J’ai demandé à l’IA de réaliser et de tester l’intégration REST avant de publier le code.
- **Prompt utilisé** — Même demande de réalisation du TP 3, citée en section 1. Reformulation pour les essais — « realise le teste pour eviter les erreur et pour savoir si mon code est bien fait ».
- **Réponse de l’IA** — Sur Payara, la route avec `Maroc` a d’abord renvoyé `Maroc` en texte, puis `["Maroc"]` en JSON. Après l’intégration de Gemini, l’IA a vérifié que la réponse pour Nice contenait la destination, deux lieux à visiter et le prix estimé d’un repas. Le HTTP 404 à la racine était attendu puisque le projet n’a pas de page d’accueil.
- **Ce que j’ai appris** — JAX-RS peut convertir un tableau Java en tableau JSON. Tester la route avec une réponse simple permet de vérifier le routage avant d’ajouter l’appel à Gemini.
