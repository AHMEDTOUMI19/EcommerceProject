# Projet E-Commerce Java - POO & Collections

> Mode interactif: le programme demande les produits, clients, commandes, references et paiements au clavier.

Une application Java complète pour une plateforme de vente en ligne, démontrant les principes de la Programmation Orientée Objet (POO) et l'utilisation intensive des Collections Java.

## 📋 Caractéristiques Principales

### 1. **Architecture POO**

#### Classes Abstraites et Héritage
- **`Produit`** (abstraite): Classe mère avec attributs privés (`reference`, `nom`, `prix`) et encapsulation complète
  - Méthode abstraite `calculerPrixFinal()`
  - Implémentation de `equals()` et `hashCode()`

- **`ProduitElectronique`**: Hérite de `Produit`
  - Attribut supplémentaire: `garantie` (en mois)
  - Prix final avec TVA 18%

- **`ProduitAlimentaire`**: Hérite de `Produit`
  - Attribut supplémentaire: `dateExpiration`
  - Vérification d'expiration
  - Prix final sans TVA supplémentaire

#### Interfaces et Implémentation
- **`Payable`**: Interface définissant le contrat de paiement
  - `payer()`: Effectue le paiement
  - `getMontantAPayer()`: Retourne le montant à payer

#### Commandes
- **`Commande`** (abstraite): Implémente `Payable`
  - Attributs: `numeroCommande`, `listeProduits`, `payee`, `dateCommande`
  - Gestion des produits (ajouter, retirer, compter)
  - Méthode abstraite `calculerTotal()`

- **`CommandeNormale`**: Calcul du total sans frais
- **`CommandeExpress`**: Calcul du total avec frais de livraison fixes (15€)

#### Gestion des Clients
- **`Client`**: Classe pour représenter un client
  - Attributs: `id`, `nom`, `List<Commande>`
  - Calcul du total dépensé
  - Historique complet des commandes

### 2. **Utilisation des Collections Java**

```java
// List (ArrayList) - Stockage et manipulation dynamique
private List<Produit> produits = new ArrayList<>();

// Set (HashSet) - Garantir l'unicité
private Set<Produit> produitsUniques = new HashSet<>();

// Map (HashMap) - Indexation et recherche rapide
private Map<String, Produit> indexProduits = new HashMap<>();

// Queue (LinkedList) - File FIFO pour traitement
private Queue<Commande> fileCommandes = new LinkedList<>();
```

### 3. **Fonctionnalités Implémentées**

#### Catalogue (`CatalogueProduits`)
- ✅ Ajout/Suppression de produits
- ✅ Recherche par référence (Map)
- ✅ Tri par prix
- ✅ Tri par nom
- ✅ Filtrage par prix maximum
- ✅ Regroupement par catégorie
- ✅ File de traitement des commandes (Queue)

#### Statistiques (`StatistiquesService`)
- ✅ Comptage des produits
- ✅ Produit le plus cher / le moins cher
- ✅ Prix moyen
- ✅ Total des ventes
- ✅ Comptage par catégorie
- ✅ Statistiques des clients
- ✅ Affichage détaillé des statistiques

#### Contrôleur (`EcommerceController`)
- ✅ Orchestration complète de l'application
- ✅ Gestion des produits, clients et commandes
- ✅ Création de commandes (normales et express)
- ✅ Traitement des paiements
- ✅ Affichage des historiques

### 4. **Polymorphisme Démontré**

```java
// Même interface, comportements différents
Produit smartphone = new ProduitElectronique(...);
Produit tomate = new ProduitAlimentaire(...);

double prixElectro = smartphone.calculerPrixFinal();  // +18% TVA
double prixAlim = tomate.calculerPrixFinal();         // sans TVA

// Interface Payable avec implémentation polymorphe
Payable payable = new CommandeNormale(...);
payable.payer();  // Comportement polymorphe
```

## 📂 Structure du Projet

```
EcommerceProject/
├── src/
│   ├── Main.java                           # Point d'entrée avec simulation complète
│   ├── model/
│   │   ├── Produit.java                   # Classe abstraite (POO)
│   │   ├── ProduitElectronique.java       # Héritage
│   │   ├── ProduitAlimentaire.java        # Héritage
│   │   ├── Payable.java                   # Interface
│   │   ├── Client.java                    # Gestion des clients
│   │   ├── Commande.java                  # Classe abstraite
│   │   ├── CommandeNormale.java           # Implémentation concrète
│   │   └── CommandeExpress.java           # Implémentation concrète
│   ├── collections/
│   │   ├── CatalogueProduits.java         # Gestion avec Collections
│   │   └── StatistiquesService.java       # Statistiques et analyses
│   └── controller/
│       └── EcommerceController.java       # Orchestrateur principal
└── README.md                               # Cette documentation
```

## 🚀 Compilation et Exécution

### Compilation
```bash
cd src
javac Main.java model/*.java collections/*.java controller/*.java
```

### Exécution
```bash
java Main
```

## 📊 Simulation Complète

Le programme principal (`Main.java`) démontre:

1. **Création de 8 produits**: 4 électroniques + 4 alimentaires
2. **Enregistrement de 3 clients**: Alice, Bob, Carol
3. **Démonstration des Collections**:
   - Tri par prix et par nom
   - Filtrage par gamme de prix
   - Recherche par référence
4. **Création de 4 commandes**: 2 normales + 2 express
5. **Polymorphisme**: Calcul des prix finaux pour différentes catégories
6. **Simulation de paiements**: Marquage des commandes comme payées
7. **Affichage d'historiques**: Par client
8. **Statistiques complètes**: Prix moyen, total des ventes, etc.
9. **File de traitement**: Démonstration de la Queue en FIFO

## 🎯 Principes POO Appliqués

| Concept | Exemple | Fichier |
|---------|---------|---------|
| **Encapsulation** | Attributs privés + getters/setters | `Produit.java` |
| **Héritage** | ProduitElectronique extends Produit | `ProduitElectronique.java` |
| **Polymorphisme** | calculerPrixFinal() différent par type | `Produit*.java` |
| **Abstraction** | Classe et méthodes abstraites | `Commande.java` |
| **Interface** | Implémentation de Payable | `Payable.java` |

## 💾 Structures de Données Utilisées

| Structure | Utilisation | Bénéfice |
|-----------|-------------|----------|
| **ArrayList** | Stockage des produits/clients | Accès rapide par index |
| **HashSet** | Unicité des produits | Pas de doublons |
| **HashMap** | Index par référence | Recherche O(1) |
| **LinkedList (Queue)** | File de traitement | FIFO naturel |

## 📝 Normes de Codage

- ✅ Code commenté en français
- ✅ Noms de variables explicites
- ✅ Méthodes courtes et spécialisées
- ✅ Utilisation de `@Override`
- ✅ Gestion des null checks
- ✅ Formatage cohérent

## 🔍 Points Clés du Projet

### Collections
- **List**: Manipulation dynamique avec `stream()`, `filter()`, `sorted()`
- **Set**: Garantie d'unicité avec `HashSet`
- **Map**: Recherche O(1) par clé
- **Queue**: FIFO pour traitement séquentiel

### Patterns Utilisés
- **Strategy Pattern**: Calcul polymorphe des prix
- **Template Method**: Commande abstraite
- **Factory Pattern**: Création de commandes (via contrôleur)

## 📈 Extensibilité

Le projet peut facilement être étendu avec:
- Persistance en base de données (JDBC/JPA)
- Interface web (Spring Boot)
- Service REST (Jersey/Spring REST)
- Logging (Log4j/SLF4J)
- Tests unitaires (JUnit/Mockito)

## 👨‍💻 Auteur

Projet éducatif démontrant les meilleures pratiques Java avec POO et Collections.

## 📄 Licence

Libre d'utilisation à titre éducatif.

---

**Statut**: ✅ Projet complété et testé - Prêt pour GitHub
