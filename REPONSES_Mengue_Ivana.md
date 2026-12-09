# Rapport de TP - Partie Finale
**Étudiante :** Mengue Amougou Ivana
**Compte GitHub :** @mengueamougouivana-code

## Partie A : Analyse des routes API

Voici l'état des routes testées via Swagger et l'application :

| Méthode | URL | Requête (Body) | Statut HTTP | Résultat |
| :--- | :--- | :--- | :--- | :--- |
| GET | /api/sante | Aucun | 200 | `{"statut":"ok"}` |
| GET | /api/modele | Aucun | 200 | `{"algorithme":"...","exactitude":...}` |
| POST | /api/analyser | `{"texte":"test"}` | 200 | `{"spam":false,"label":"ham",...}` |

**Correspondance dans le code :**
L'interface `ApiService.java` gère les appels Retrofit. La classe `ReponseAnalyse.java` mappe la réponse JSON de l'analyseur grâce aux annotations `@SerializedName`.

---

## Partie D : Tableau des erreurs réseau

J'ai testé les cas d'erreur en modifiant temporairement le code ou l'environnement.

| # | Test effectué | Callback touché | Exception / Code | Explication |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Mode avion activé | `onFailure` | `UnknownHostException` | L'appareil n'a aucune route réseau vers l'extérieur. |
| 2 | Domaine modifié | `onFailure` | `UnknownHostException` | Le serveur DNS ne peut pas résoudre ce nom. |
| 3 | HTTP au lieu de HTTPS | `onFailure` | `SSLHandshakeException` | Le serveur refuse une connexion non chiffrée. |
| 4 | URL erronée (`/api/sant`) | `onResponse` | Erreur 404 (Not Found) | La requête atteint le serveur, mais la route n'existe pas. |
| 5 | Texte vide (espaces) | `onResponse` | Erreur 422 (Unprocessable) | Le serveur bloque car la validation Pydantic échoue. |

---

## Questions de compréhension

**1. Pourquoi une seule ligne a suffi pour changer de serveur ?**
Le projet respecte le principe de séparation des responsabilités. L'URL est stockée dans une constante `BASE_URL` dans `RetrofitClient`. Cela permet de changer d'environnement (local vers production) sans altérer la logique métier (ViewModel) ou l'interface (Activity).

**2. Pourquoi l'IP 10.0.2.2 ne fonctionne pas sur un mobile physique ?**
C'est une adresse IP virtuelle de l'émulateur qui pointe vers la machine hôte. Sur un smartphone réel, elle ne correspond à aucun serveur. Il faut une adresse IP publique ou un nom de domaine (comme `spamguard.sikapal.org`).

**3. `onFailure` vs `onResponse` (404/422) ?**
`onFailure` est une erreur de transport : la requête n'a jamais pu aboutir (panne réseau, DNS, SSL). `onResponse` signifie que le serveur a répondu, mais a renvoyé un code d'erreur HTTP (ex: 404 pour une mauvaise URL, 422 pour des données invalides).

**4. Pourquoi supprimer `network_security_config.xml` ?**
Ce fichier autorisait le trafic HTTP non sécurisé vers le PC local. Maintenant que le serveur utilise HTTPS (chiffré), Android l'autorise par défaut. Le fichier devient obsolète et inutile.