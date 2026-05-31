package model;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Classe abstraite Commande représentant une commande
 * Implémente l'interface Payable
 * Utilise une List pour gérer les produits
 */
public abstract class Commande implements Payable {
    protected int numeroCommande;
    protected List<Produit> listeProduits;
    protected boolean payee;
    protected LocalDateTime dateCommande;

    /**
     * Constructeur de Commande
     * @param numeroCommande Numéro unique de la commande
     */
    public Commande(int numeroCommande) {
        this.numeroCommande = numeroCommande;
        this.listeProduits = new ArrayList<>();
        this.payee = false;
        this.dateCommande = LocalDateTime.now();
    }

    // Getters
    public int getNumeroCommande() {
        return numeroCommande;
    }

    public List<Produit> getListeProduits() {
        return new ArrayList<>(listeProduits); // Copie pour l'encapsulation
    }

    public boolean estPayee() {
        return payee;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    /**
     * Ajouter un produit à la commande
     * @param produit Le produit à ajouter
     */
    public void ajouterProduit(Produit produit) {
        if (produit != null) {
            listeProduits.add(produit);
        }
    }

    /**
     * Retirer un produit de la commande
     * @param produit Le produit à retirer
     */
    public void retirerProduit(Produit produit) {
        listeProduits.remove(produit);
    }

    /**
     * Obtenir le nombre de produits dans la commande
     * @return Nombre de produits
     */
    public int getNombreProduits() {
        return listeProduits.size();
    }

    /**
     * Méthode abstraite pour calculer le total de la commande
     * @return Total à payer
     */
    public abstract double calculerTotal();

    /**
     * Implémentation de l'interface Payable
     * Marque la commande comme payée
     */
    @Override
    public void payer() {
        if (!payee) {
            payee = true;
            System.out.println("Commande " + numeroCommande + " payée. Montant: " + String.format("%.2f", calculerTotal()) + "€");
        }
    }

    /**
     * Retourner le montant à payer (implémentation de Payable)
     */
    @Override
    public double getMontantAPayer() {
        return calculerTotal();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{" +
                "numeroCommande=" + numeroCommande +
                ", nombreProduits=" + listeProduits.size() +
                ", total=" + String.format("%.2f", calculerTotal()) + "€" +
                ", payee=" + payee +
                '}';
    }
}
