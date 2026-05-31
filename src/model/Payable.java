package model;

/**
 * Interface Payable - Contrat pour les objets qui peuvent être payés
 */
public interface Payable {
    /**
     * Effectue le paiement
     */
    void payer();

    /**
     * Retourne le montant à payer
     * @return Montant total
     */
    double getMontantAPayer();
}
