package controller;

import collections.CatalogueProduits;
import collections.StatistiquesService;
import model.*;
import java.util.*;

/**
 * Classe EcommerceController - Orchestrateur principal du système e-commerce
 * Gère l'interaction entre les différents composants
 */
public class EcommerceController {
    private CatalogueProduits catalogue;
    private StatistiquesService statistiques;
    private List<Client> clients;
    private int compteurCommandes;

    /**
     * Constructeur initialisant le contrôleur
     */
    public EcommerceController() {
        this.catalogue = new CatalogueProduits();
        this.statistiques = new StatistiquesService();
        this.clients = new ArrayList<>();
        this.compteurCommandes = 1000;
    }

    // ===== GESTION DES PRODUITS =====

    /**
     * Ajouter un produit au catalogue
     * @param produit Le produit à ajouter
     * @return true si l'ajout est réussi
     */
    public boolean ajouterProduit(Produit produit) {
        return catalogue.ajouterProduit(produit);
    }

    /**
     * Rechercher un produit par référence
     * @param reference Référence du produit
     * @return Le produit trouvé ou null
     */
    public Produit rechercherProduit(String reference) {
        return catalogue.rechercherParReference(reference);
    }

    /**
     * Modifier un produit existant dans le catalogue.
     * @param reference Reference du produit
     * @param nouveauNom Nouveau nom
     * @param nouveauPrix Nouveau prix
     * @return true si la modification est reussie
     */
    public boolean modifierProduit(String reference, String nouveauNom, double nouveauPrix) {
        return catalogue.modifierProduit(reference, nouveauNom, nouveauPrix);
    }

    /**
     * Obtenir tous les produits du catalogue
     * @return Liste des produits
     */
    public List<Produit> obtenirCatalogue() {
        return catalogue.obtenirTousProduits();
    }

    /**
     * Obtenir les produits triés par prix
     * @return Liste triée par prix
     */
    public List<Produit> obtenirProduitsByPrix() {
        return catalogue.trierParPrix();
    }

    /**
     * Obtenir les produits triés par nom
     * @return Liste triée par nom
     */
    public List<Produit> obtenirProduitsByNom() {
        return catalogue.trierParNom();
    }

    /**
     * Filtrer les produits par prix maximum
     * @param prixMax Prix maximum
     * @return Produits filtrés
     */
    public List<Produit> filtrerProduitsParPrix(double prixMax) {
        return catalogue.filtrerParPrix(prixMax);
    }

    /**
     * Regrouper les produits par categorie.
     * @return Map categorie -> produits
     */
    public Map<String, List<Produit>> regrouperProduitsParCategorie() {
        return catalogue.regrouperParCategorie();
    }

    // ===== GESTION DES CLIENTS =====

    /**
     * Enregistrer un nouveau client
     * @param id ID du client
     * @param nom Nom du client
     * @return Le client créé
     */
    public Client enregistrerClient(int id, String nom) {
        Client client = new Client(id, nom);
        clients.add(client);
        System.out.println("✓ Client enregistré: " + nom);
        return client;
    }

    /**
     * Obtenir un client par ID
     * @param id ID du client
     * @return Le client trouvé ou null
     */
    public Client obtenirClient(int id) {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtenir tous les clients
     * @return Liste des clients
     */
    public List<Client> obtenirClients() {
        return new ArrayList<>(clients);
    }

    // ===== GESTION DES COMMANDES =====

    /**
     * Créer une commande normale
     * @param client Le client
     * @return La commande créée
     */
    public CommandeNormale creerCommandeNormale(Client client) {
        CommandeNormale commande = new CommandeNormale(compteurCommandes++);
        client.ajouterCommande(commande);
        System.out.println("✓ Commande normale créée #" + commande.getNumeroCommande());
        return commande;
    }

    /**
     * Créer une commande express
     * @param client Le client
     * @return La commande créée
     */
    public CommandeExpress creerCommandeExpress(Client client) {
        CommandeExpress commande = new CommandeExpress(compteurCommandes++);
        client.ajouterCommande(commande);
        System.out.println("✓ Commande express créée #" + commande.getNumeroCommande());
        return commande;
    }

    /**
     * Ajouter un produit à une commande
     * @param commande La commande
     * @param produit Le produit à ajouter
     */
    public void ajouterProduitACommande(Commande commande, Produit produit) {
        if (produit != null) {
            commande.ajouterProduit(produit);
            System.out.println("✓ Produit ajouté à la commande: " + produit.getNom());
        }
    }

    /**
     * Traiter le paiement d'une commande
     * @param commande La commande à payer
     */
    public void traiterPaiement(Payable payable) {
        payable.payer();
    }

    /**
     * Ajouter une commande à la file de traitement
     * @param commande La commande
     */
    public void ajouterAuTraitement(Commande commande) {
        catalogue.ajouterCommandeAuTraitement(commande);
    }

    /**
     * Traiter la prochaine commande en attente
     */
    public void traiterProchainneCommande() {
        Commande commande = catalogue.traiterProchainneCommande();
        if (commande != null) {
            commande.payer();
        }
    }

    /**
     * Verifier s'il reste des commandes dans la file de traitement.
     * @return true si au moins une commande attend
     */
    public boolean aDesCommandesEnAttente() {
        return catalogue.aDesCommandesEnAttente();
    }

    // ===== AFFICHAGE ET STATISTIQUES =====

    /**
     * Afficher le catalogue
     */
    public void afficherCatalogue() {
        catalogue.afficherCatalogue();
    }

    /**
     * Afficher les statistiques complètes
     */
    public void afficherStatistiques() {
        statistiques.afficherStatistiques(catalogue, clients);
    }

    /**
     * Afficher l'historique des commandes d'un client
     * @param client Le client
     */
    public void afficherHistoriqueClient(Client client) {
        System.out.println("\n========== HISTORIQUE CLIENT ==========");
        System.out.println("Client: " + client.getNom() + " (ID: " + client.getId() + ")");
        System.out.println("Total dépensé: " + String.format("%.2f", client.calculerTotalDepense()) + "€");
        System.out.println("Nombre de commandes: " + client.getNombreCommandes());
        
        System.out.println("\nCommandes:");
        List<Commande> commandes = client.getCommandes();
        if (commandes.isEmpty()) {
            System.out.println("  Aucune commande");
        } else {
            for (Commande c : commandes) {
                System.out.println("  " + c);
            }
        }
        System.out.println("======================================\n");
    }

    /**
     * Afficher tous les clients
     */
    public void afficherClients() {
        System.out.println("\n========== CLIENTS ENREGISTRÉS ==========");
        if (clients.isEmpty()) {
            System.out.println("Aucun client enregistré");
        } else {
            clients.forEach(c -> System.out.println("  " + c));
        }
        System.out.println("========================================\n");
    }
}
