package model;

/**
 * Classe CommandeNormale représentant une commande standard sans frais de livraison
 * Le total est calculé comme la somme des prix finaux des produits
 */
public class CommandeNormale extends Commande {
    /**
     * Constructeur d'une commande normale
     * @param numeroCommande Numéro unique de la commande
     */
    public CommandeNormale(int numeroCommande) {
        super(numeroCommande);
    }

    /**
     * Calcule le total sans frais de livraison supplémentaires
     * Utilise les streams Java pour traiter la liste
     * @return Total des prix finaux
     */
    @Override
    public double calculerTotal() {
        return listeProduits.stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum();
    }
}
