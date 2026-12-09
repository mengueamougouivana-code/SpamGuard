# SpamGuard

## Binôme

- **Étudiant A ITT3 RC** : Prénom Nom Mengue Amougou Ivana  `mengueamougouivana-code`
- **Étudiant B ITT3 RC** : Prénom Nom Boubakary Yaya `yayaboubakary245-afk`

TP Développement des Services et Applications Mobiles — Licence 3 — Sup'Ptic
Année académique 2025-2026

Application de détection de SMS frauduleux (TP Développement des Services et Applications Mobiles - L3, Sup'Ptic).

## Structure

- `ml/` : entraînement du modèle (TF-IDF + classifieur)
- `api/` : API FastAPI qui sert le modèle
- `android/` : application Android (MVVM + Retrofit)

## Dataset

SMS Spam Collection (UCI ML Repository, CC BY 4.0).
Almeida, T. & Hidalgo, J. (2011). SMS Spam Collection [Dataset]. UCI Machine Learning Repository. https://doi.org/10.24432/C5CC84

## Résultats de l'entraînement (Étape 1)

Dataset : 5 574 SMS (4 827 ham + 747 spam), soit 13,40 % de spams.
Découpage : 80 % entraînement (4 459) / 20 % test (1 115), stratifié.

| Modèle | Exactitude | Précision spam | Rappel spam | F1 spam |
|---|---|---|---|---|
| Naive Bayes | 0,9874 | 0,9927 | 0,9128 | **0,9510** |
| Régression logistique | 0,9830 | 0,9392 | 0,9329 | 0,9360 |

**Modèle retenu : Naive Bayes** (meilleur F1 spam).

### Réponses aux questions de cours

**Q1.** Un modèle qui répond toujours `ham` aurait une exactitude de ~86,6 %
(4 827/5 574). L'exactitude seule est trompeuse car un tel modèle ne détecte
aucun spam : il semble "bon" à cause du déséquilibre du dataset (13 % de spams)
mais il est inutile pour un filtre anti-arnaque. Il faut surveiller le rappel
et le F1 sur la classe spam.

**Q2.** Le faux négatif (arnaque qui passe) est plus grave que le faux positif
(message légitime bloqué). On surveille en priorité le **rappel sur la classe
spam**, et le **F1** pour arbitrer. Nuance : Naive Bayes a le meilleur F1 mais
rate 13 arnaques ; la régression logistique en rate 10. Si l'objectif est de ne
rater aucune arnaque, la régression logistique serait préférable.
