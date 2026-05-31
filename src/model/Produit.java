package model;

/**
 * Classe abstraite Produit représentant un produit dans le catalogue
 * Respecte l'encapsulation avec attributs privés et méthodes publiques
 */
public abstract class Produit {
    private String reference;
    private String nom;
    private double prix;

    /**
     * Constructeur de Produit
     * @param reference Identifiant unique du produit
     * @param nom Nom du produit
     * @param prix Prix base du produit
     */
    public Produit(String reference, String nom, double prix) {
        this.reference = reference;
        this.nom = nom;
        this.prix = prix;
    }

    // Getters
    public String getReference() {
        return reference;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        if (prix >= 0) {
            this.prix = prix;
        }
    }

    /**
     * Méthode abstraite pour calculer le prix final (peut inclure TVA, réduction, etc.)
     * @return Prix final du produit
     */
    public abstract double calculerPrixFinal();

    @Override
    public String toString() {
        return "Produit{" +
                "reference='" + reference + '\'' +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produit)) return false;
        Produit produit = (Produit) o;
        return reference.equals(produit.reference);
    }

    @Override
    public int hashCode() {
        return reference.hashCode();
    }
}
