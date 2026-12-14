# Easy Vote

Une application de vote en Java / JavaFX, avec authentification par code. Chaque électeur ne voit que son propre bulletin, et l'administrateur ne voit jamais qui a voté pour qui.

## Comment ça marche

Au lancement, deux fenêtres de connexion s'ouvrent, par exemple une pour l'administrateur et une pour un électeur. Le code saisi détermine la vue affichée.

L'élection passe par trois étapes, que l'administrateur fait avancer :

| Étape | Modifier les candidats | Voter | Voir les résultats |
|---|:---:|:---:|:---:|
| En préparation | ✅ | ❌ | ❌ |
| Ouverte | ❌ | ✅ | ❌ |
| Clôturée | ❌ | ❌ | ✅ |

## Fonctionnalités

1. **Authentification** par code personnel, avec un rôle administrateur ou électeur, et déconnexion.
2. **Vote en deux temps** : l'électeur choisit un candidat, puis valide. Un vote validé est définitif.
3. **Gestion de l'élection** par l'administrateur : ajouter ou supprimer des candidats, passer à l'étape suivante.
4. **Tri des candidats** : alphabétique, aléatoire, par nombre de propositions ou par pertinence des propositions.
5. **Résultats** après la clôture : gagnant(s), ex æquo compris, scores détaillés et graphique.
6. **Mise à jour en direct** de toutes les fenêtres ouvertes.
7. **Chargement des données** depuis des fichiers YAML. Seuls les citoyens majeurs peuvent voter.

## Build

Prérequis : JDK 21 ou plus récent, et Maven.

```bash
git clone https://github.com/TopHT24/easy_vote.git
cd easy_vote/vote
mvn javafx:run
```

Lancez les commandes depuis le dossier `vote`, car l'application y lit ses fichiers de données.

Pour lancer les tests :

```bash
mvn test
```

Codes de démonstration :

| Rôle | Code | Fichier |
|---|---|---|
| Administrateur | `DEMO-ADMIN` | `vote/admin/admin.yaml` |
| Électrice (Alice) | `K7F2-9QXM` | `vote/citoyens/citoyen1.yaml` |

Les codes des autres électeurs sont dans `vote/citoyens/`, et les candidats dans `vote/candidats/`.

## Choix techniques

L'application suit le modèle **MVC-pull** : le modèle prévient les vues qu'il a changé, puis chaque vue va lire elle-même les données dont elle a besoin. Les actions de l'utilisateur passent par les contrôleurs.

| Design pattern | Où | Pourquoi |
|---|---|---|
| **Stratégie** | `StrategieTri`, `StrategieAuth` | Changer de méthode de tri pendant l'exécution, et pouvoir ajouter d'autres modes d'authentification sans toucher au contrôleur. |
| **Observateur** | `ObservateurVote` | Permettre aux interfaces de se mettre à jour à chaque changement, sans que le modèle dépende de JavaFX. |
| **Fabrique** | `FabriqueModele` | Regrouper la création du modèle et le chargement des fichiers YAML. |
| **État** | `EtatElection` | Définir ce qui est permis à chaque étape de l'élection, sans multiplier les conditions dans le modèle. |
| **Proxy** | `LoginView` | Contrôler l'accès : la fenêtre de vote n'est créée qu'après une authentification réussie. |

## Architecture

![Schéma d'architecture d'Easy Vote](assets/election.png)
