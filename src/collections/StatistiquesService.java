package collections;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe StatistiquesService - Fournit des statistiques et analyses
 * Utilise les streams et les Collections pour traiter les données
 */
public class StatistiquesService {

    /**
     * Compter le nombre total de produits
     * @param catalogue Le catalogue à analyser
     * @return Nombre de produits
     */
    public int compterProduits(CatalogueProduits catalogue) {
        return catalogue.getNombreProduits();
    }

    /**
     * Trouver le produit le plus cher
     * @param catalogue Le catalogue à analyser
     * @return Le produit le plus cher
     */
    public Produit obtenirProduitPlusCher(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .max(Comparator.comparingDouble(Produit::getPrix))
                .orElse(null);
    }

    /**
     * Trouver le produit le moins cher
     * @param catalogue Le catalogue à analyser
     * @return Le produit le moins cher
     */
    public Produit obtenirProduitMoinsCher(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .min(Comparator.comparingDouble(Produit::getPrix))
                .orElse(null);
    }

    /**
     * Calculer le prix moyen des produits
     * @param catalogue Le catalogue à analyser
     * @return Prix moyen
     */
    public double calculerPrixMoyen(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .mapToDouble(Produit::getPrix)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculer le total des ventes (somme de tous les prix)
     * @param catalogue Le catalogue à analyser
     * @return Total des ventes potentielles
     */
    public double calculerTotalVentes(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .mapToDouble(Produit::getPrix)
                .sum();
    }

    /**
     * Obtenir la valeur totale avec prix finals (incluant TVA)
     * @param catalogue Le catalogue à analyser
     * @return Total avec prix finaux
     */
    public double calculerTotalAvecPrixFinaux(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum();
    }

    /**
     * Compter les produits par catégorie
     * @param catalogue Le catalogue à analyser
     * @return Map avec comptage par catégorie
     */
    public Map<String, Integer> compterParCategorie(CatalogueProduits catalogue) {
        return catalogue.obtenirTousProduits().stream()
                .collect(Collectors.groupingBy(
                        p -> (p instanceof ProduitElectronique) ? "Électronique" : "Alimentaire",
                        Collectors.summingInt(p -> 1)
                ));
    }

    /**
     * Calculer le total des ventes par client
     * @param clients Liste des clients
     * @return Montant total dépensé par tous les clients
     */
    public double calculerTotalVentesClients(List<Client> clients) {
        return clients.stream()
                .mapToDouble(Client::calculerTotalDepense)
                .sum();
    }

    /**
     * Trouver le client ayant dépensé le plus
     * @param clients Liste des clients
     * @return Le client le plus dépensier
     */
    public Client obtenirClientPlusDependsier(List<Client> clients) {
        return clients.stream()
                .max(Comparator.comparingDouble(Client::calculerTotalDepense))
                .orElse(null);
    }

    /**
     * Obtenir les statistiques détaillées
     * @param catalogue Le catalogue
     * @param clients Liste des clients
     */
    public void afficherStatistiques(CatalogueProduits catalogue, List<Client> clients) {
        System.out.println("\n========== STATISTIQUES GLOBALES ==========");
        
        // Statistiques sur les produits
        System.out.println("\n--- PRODUITS ---");
        System.out.println("Nombre total de produits: " + compterProduits(catalogue));
        
        Produit plusCher = obtenirProduitPlusCher(catalogue);
        if (plusCher != null) {
            System.out.println("Produit le plus cher: " + plusCher.getNom() + " (" + String.format("%.2f", plusCher.getPrix()) + "€)");
        }
        
        Produit moinsCher = obtenirProduitMoinsCher(catalogue);
        if (moinsCher != null) {
            System.out.println("Produit le moins cher: " + moinsCher.getNom() + " (" + String.format("%.2f", moinsCher.getPrix()) + "€)");
        }
        
        System.out.println("Prix moyen: " + String.format("%.2f", calculerPrixMoyen(catalogue)) + "€");
        System.out.println("Total des prix de base: " + String.format("%.2f", calculerTotalVentes(catalogue)) + "€");
        System.out.println("Total avec prix finaux: " + String.format("%.2f", calculerTotalAvecPrixFinaux(catalogue)) + "€");
        
        // Produits par catégorie
        System.out.println("\n--- CATÉGORIES ---");
        Map<String, Integer> parCategorie = compterParCategorie(catalogue);
        parCategorie.forEach((cat, count) -> System.out.println(cat + ": " + count + " produits"));
        
        // Statistiques sur les clients et ventes
        System.out.println("\n--- CLIENTS ET VENTES ---");
        System.out.println("Nombre de clients: " + clients.size());
        System.out.println("Total des ventes: " + String.format("%.2f", calculerTotalVentesClients(clients)) + "€");
        
        if (!clients.isEmpty()) {
            Client meilleurClient = obtenirClientPlusDependsier(clients);
            if (meilleurClient != null) {
                System.out.println("Client le plus dépensier: " + meilleurClient.getNom() + 
                        " (" + String.format("%.2f", meilleurClient.calculerTotalDepense()) + "€)");
            }
        }
        
        System.out.println("\n==========================================\n");
    }
}
