package model;

/**
 * Classe ProduitElectronique représentant un produit électronique
 * Inclut un attribut de garantie en mois
 * Prix final inclut TVA de 18%
 */
public class ProduitElectronique extends Produit {
    private int garantie; // Garantie en mois

    /**
     * Constructeur
     * @param reference Référence unique
     * @param nom Nom du produit
     * @param prix Prix base
     * @param garantie Durée de garantie en mois
     */
    public ProduitElectronique(String reference, String nom, double prix, int garantie) {
        super(reference, nom, prix);
        this.garantie = garantie;
    }

    public int getGarantie() {
        return garantie;
    }

    public void setGarantie(int garantie) {
        this.garantie = garantie;
    }

    /**
     * Calcule le prix final avec TVA 18%
     * @return Prix avec TVA appliquée
     */
    @Override
    public double calculerPrixFinal() {
        return getPrix() * 1.18;
    }

    @Override
    public String toString() {
        return "ProduitElectronique{" +
                "reference='" + getReference() + '\'' +
                ", nom='" + getNom() + '\'' +
                ", prix=" + getPrix() +
                ", garantie=" + garantie + " mois" +
                '}';
    }
}
