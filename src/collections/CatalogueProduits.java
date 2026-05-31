package collections;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe CatalogueProduits - Gère le catalogue des produits
 * Démontre l'utilisation intensive des Collections Java:
 * - List: Pour le stockage et la manipulation des produits
 * - Set: Pour l'unicité des produits
 * - Map: Pour l'indexation rapide par référence
 * - Queue: Pour la file d'attente de traitement
 */
public class CatalogueProduits {
    // List pour stocker tous les produits
    private List<Produit> produits;
    
    // Set pour garantir l'unicité des produits
    private Set<Produit> produitsUniques;
    
    // Map pour indexation rapide par référence
    private Map<String, Produit> indexProduits;
    
    // Queue pour simuler le traitement des commandes
    private Queue<Commande> fileCommandes;

    /**
     * Constructeur initialisant les différentes collections
     */
    public CatalogueProduits() {
        this.produits = new ArrayList<>();
        this.produitsUniques = new HashSet<>();
        this.indexProduits = new HashMap<>();
        this.fileCommandes = new LinkedList<>();
    }

    /**
     * Ajouter un produit au catalogue
     * @param produit Le produit à ajouter
     * @return true si ajout réussi
     */
    public boolean ajouterProduit(Produit produit) {
        if (produit == null) {
            return false;
        }
        
        // Vérifier que la référence n'existe pas déjà
        if (indexProduits.containsKey(produit.getReference())) {
            System.out.println("Produit avec référence " + produit.getReference() + " existe déjà!");
            return false;
        }
        
        produits.add(produit);
        produitsUniques.add(produit);
        indexProduits.put(produit.getReference(), produit);
        System.out.println("✓ Produit ajouté: " + produit.getNom());
        return true;
    }

    /**
     * Obtenir un produit par sa référence (recherche rapide avec Map)
     * @param reference La référence du produit
     * @return Le produit trouvé ou null
     */
    public Produit rechercherParReference(String reference) {
        return indexProduits.get(reference);
    }

    /**
     * Modifier les informations principales d'un produit existant.
     * @param reference Reference du produit a modifier
     * @param nouveauNom Nouveau nom du produit
     * @param nouveauPrix Nouveau prix de base
     * @return true si la modification est reussie
     */
    public boolean modifierProduit(String reference, String nouveauNom, double nouveauPrix) {
        Produit produit = indexProduits.get(reference);
        if (produit == null) {
            return false;
        }

        produit.setNom(nouveauNom);
        produit.setPrix(nouveauPrix);
        System.out.println("Produit modifie: " + produit.getNom());
        return true;
    }

    /**
     * Supprimer un produit du catalogue
     * @param reference Référence du produit à supprimer
     * @return true si suppression réussie
     */
    public boolean supprimerProduit(String reference) {
        Produit produit = indexProduits.get(reference);
        if (produit != null) {
            produits.remove(produit);
            produitsUniques.remove(produit);
            indexProduits.remove(reference);
            System.out.println("✓ Produit supprimé: " + produit.getNom());
            return true;
        }
        return false;
    }

    /**
     * Obtenir tous les produits
     * @return Liste de tous les produits
     */
    public List<Produit> obtenirTousProduits() {
        return new ArrayList<>(produits);
    }

    /**
     * Obtenir le nombre de produits dans le catalogue
     * @return Nombre de produits
     */
    public int getNombreProduits() {
        return produits.size();
    }

    /**
     * Trier les produits par prix (ordre croissant)
     * @return Liste triée par prix
     */
    public List<Produit> trierParPrix() {
        return produits.stream()
                .sorted(Comparator.comparingDouble(Produit::getPrix))
                .collect(Collectors.toList());
    }

    /**
     * Trier les produits par nom (ordre alphabétique)
     * @return Liste triée par nom
     */
    public List<Produit> trierParNom() {
        return produits.stream()
                .sorted(Comparator.comparing(Produit::getNom))
                .collect(Collectors.toList());
    }

    /**
     * Filtrer les produits par prix maximum
     * @param prixMax Prix maximum
     * @return Liste des produits dans la limite de prix
     */
    public List<Produit> filtrerParPrix(double prixMax) {
        return produits.stream()
                .filter(p -> p.getPrix() <= prixMax)
                .collect(Collectors.toList());
    }

    /**
     * Filtrer les produits électroniques
     * @return Liste des produits électroniques
     */
    public List<ProduitElectronique> obtenirProduitsElectroniques() {
        return produits.stream()
                .filter(p -> p instanceof ProduitElectronique)
                .map(p -> (ProduitElectronique) p)
                .collect(Collectors.toList());
    }

    /**
     * Filtrer les produits alimentaires
     * @return Liste des produits alimentaires
     */
    public List<ProduitAlimentaire> obtenirProduitsAlimentaires() {
        return produits.stream()
                .filter(p -> p instanceof ProduitAlimentaire)
                .map(p -> (ProduitAlimentaire) p)
                .collect(Collectors.toList());
    }

    /**
     * Regrouper les produits par catégorie
     * @return Map avec catégories en clé
     */
    public Map<String, List<Produit>> regrouperParCategorie() {
        Map<String, List<Produit>> groupes = new HashMap<>();
        
        for (Produit p : produits) {
            String categorie = (p instanceof ProduitElectronique) ? "Électronique" : "Alimentaire";
            groupes.computeIfAbsent(categorie, k -> new ArrayList<>()).add(p);
        }
        
        return groupes;
    }

    /**
     * Ajouter une commande à la file de traitement (Queue)
     * @param commande La commande à traiter
     */
    public void ajouterCommandeAuTraitement(Commande commande) {
        if (commande != null) {
            fileCommandes.add(commande);
            System.out.println("✓ Commande " + commande.getNumeroCommande() + " ajoutée à la file");
        }
    }

    /**
     * Traiter la prochaine commande de la file (Queue)
     * @return La commande traitée ou null si file vide
     */
    public Commande traiterProchainneCommande() {
        Commande commande = fileCommandes.poll();
        if (commande != null) {
            System.out.println("✓ Traitement de la commande " + commande.getNumeroCommande());
        }
        return commande;
    }

    /**
     * Vérifier si la file contient des commandes
     * @return true si la file n'est pas vide
     */
    public boolean aDesCommandesEnAttente() {
        return !fileCommandes.isEmpty();
    }

    /**
     * Afficher le catalogue
     */
    public void afficherCatalogue() {
        System.out.println("\n========== CATALOGUE DE PRODUITS ==========");
        if (produits.isEmpty()) {
            System.out.println("Le catalogue est vide");
        } else {
            produits.forEach(p -> System.out.println("  " + p));
        }
        System.out.println("==========================================\n");
    }
}
