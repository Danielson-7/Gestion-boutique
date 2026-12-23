# Gestion-boutique

Application distribuée de gestion de boutique développée en Java dans le cadre de la Licence 3 Génie Logiciel.

Le dépôt regroupe trois projets Maven complémentaires :

| Dossier | Rôle | Détails principaux |
| :--- | :--- | :--- |
| `boutique/` | **Cœur métier (modèle & services)** | Entités (`Produit`, `Categorie`, `Client`, `Employe`, `Achat`, `ProduitAchete`), adaptateur `LocalDate` et services en mémoire (`ConcurrentHashMap`). |
| `boutique-ws/` | **Service Web (Backend REST)** | API Jakarta RESTful Web Services (JAX-RS) déployée sur GlassFish, exposant les opérations CRUD et la gestion centralisée des erreurs. |
| `boutique-client/` | **Client bureau (Frontend Swing)** | Interface graphique Java Swing (`MainFrame`, panels de gestion) consommant l'API REST via des clients dédiés. |

## Prérequis

- **Java** 21
- **Apache Maven** 3.9+
- **GlassFish** (pour le déploiement de `boutique-ws`)

## Compilation et lancement

1. **Compiler et installer la bibliothèque métier (`boutique`) :**
   ```bash
   cd boutique
   mvn clean install
