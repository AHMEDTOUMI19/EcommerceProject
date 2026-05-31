import controller.EcommerceController;
import model.Client;
import model.CommandeExpress;
import model.ProduitAlimentaire;
import model.ProduitElectronique;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EcommerceController app = new EcommerceController();

        ProduitElectronique ordinateur = new ProduitElectronique("E001", "Ordinateur", 1200, 24);
        ProduitElectronique casque = new ProduitElectronique("E002", "Casque", 150, 12);
        ProduitAlimentaire cafe = new ProduitAlimentaire("A001", "Cafe", 8, LocalDate.of(2026, 12, 31));

        app.ajouterProduit(ordinateur);
        app.ajouterProduit(casque);
        app.ajouterProduit(cafe);

        Client client = app.enregistrerClient(1, "Ahmed");
        CommandeExpress commande = app.creerCommandeExpress(client);

        app.ajouterProduitACommande(commande, ordinateur);
        app.ajouterProduitACommande(commande, cafe);
        app.traiterPaiement(commande);

        app.afficherCatalogue();
        app.afficherHistoriqueClient(client);
        app.afficherStatistiques();

        System.out.println("Application executee avec succes.");
    }
}
