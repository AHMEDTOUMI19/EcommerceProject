package model;

import java.util.*;

/**
 * Classe Client représentant un client de la plateforme e-commerce
 * Gère l'historique des commandes via une List
 */
public class Client {
    private int id;
    private String nom;
    private List<Commande> commandes;

    /**
     * Constructeur de Client
     * @param id Identifiant unique du client
     * @param nom Nom complet du client
     */
    public Client(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.commandes = new ArrayList<>();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public List<Commande> getCommandes() {
        return new ArrayList<>(commandes); // Copie pour l'encapsulation
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Ajouter une commande au client
     * @param commande La commande à ajouter
     */
    public void ajouterCommande(Commande commande) {
        if (commande != null) {
            commandes.add(commande);
        }
    }

    /**
     * Calculer le montant total dépensé par ce client
     * @return Total des commandes
     */
    public double calculerTotalDepense() {
        return commandes.stream()
                .mapToDouble(Commande::calculerTotal)
                .sum();
    }

    /**
     * Obtenir le nombre de commandes du client
     * @return Nombre de commandes
     */
    public int getNombreCommandes() {
        return commandes.size();
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", nombreCommandes=" + commandes.size() +
                '}';
    }
}
