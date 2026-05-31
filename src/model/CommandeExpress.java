package model;

/**
 * Classe CommandeExpress représentant une commande avec livraison express
 * Le total inclut les frais de livraison fixes
 */
public class CommandeExpress extends Commande {
    private static final double FRAIS_LIVRAISON = 15.0; // Frais fixes en euros

    /**
     * Constructeur d'une commande express
     * @param numeroCommande Numéro unique de la commande
     */
    public CommandeExpress(int numeroCommande) {
        super(numeroCommande);
    }

    public static double getFraisLivraison() {
        return FRAIS_LIVRAISON;
    }

    /**
     * Calcule le total avec frais de livraison express
     * Utilise les streams Java pour traiter la liste
     * @return Total des prix finaux + frais de livraison
     */
    @Override
    public double calculerTotal() {
        return listeProduits.stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum() + FRAIS_LIVRAISON;
    }
}
