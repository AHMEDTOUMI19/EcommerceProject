package model;

import java.time.LocalDate;

/**
 * Classe ProduitAlimentaire représentant un produit alimentaire
 * Inclut une date d'expiration
 * Prix final = Prix base (pas de TVA supplémentaire)
 */
public class ProduitAlimentaire extends Produit {
    private LocalDate dateExpiration;

    /**
     * Constructeur
     * @param reference Référence unique
     * @param nom Nom du produit
     * @param prix Prix base
     * @param dateExpiration Date d'expiration du produit
     */
    public ProduitAlimentaire(String reference, String nom, double prix, LocalDate dateExpiration) {
        super(reference, nom, prix);
        this.dateExpiration = dateExpiration;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    /**
     * Vérifier si le produit a expiré
     * @return true si le produit a expiré
     */
    public boolean estExpire() {
        return LocalDate.now().isAfter(dateExpiration);
    }

    /**
     * Calcule le prix final sans TVA supplémentaire
     * @return Prix du produit
     */
    @Override
    public double calculerPrixFinal() {
        return getPrix();
    }

    @Override
    public String toString() {
        return "ProduitAlimentaire{" +
                "reference='" + getReference() + '\'' +
                ", nom='" + getNom() + '\'' +
                ", prix=" + getPrix() +
                ", dateExpiration=" + dateExpiration +
                '}';
    }
}
