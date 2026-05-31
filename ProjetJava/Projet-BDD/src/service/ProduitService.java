package service;

import dao.ProduitDAO;
import entity.Produit;
import java.math.BigDecimal;
import java.util.List;

public class ProduitService {

    private ProduitDAO produitDAO;

    public ProduitService() {
        this.produitDAO = new ProduitDAO();
    }

   public void ajouterProduit(Produit produit) {
        if (produit.getNomProduit() == null || produit.getNomProduit().trim().isEmpty()) {
            System.out.println("Erreur : Le nom du produit ne peut pas être vide.");
            return; 
        }
        
        if (produit.getPrix() == null || produit.getPrix().compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Erreur : Le prix du produit doit être strictement positif.");
            return;
        }
        produitDAO.save(produit);
    }

    public Produit obtenirProduit(Integer id) {
        if (id == null || id <= 0) {
            System.out.println("Erreur : L'ID spécifié est invalide.");
            return null;
        }
        return produitDAO.getById(id);
    }

    public List<Produit> obtenirTousLesProduits() {
        // On pourrait par exemple trier la liste ici avant de l'envoyer à la vue
        return produitDAO.getAll();
    }

    public void mettreAJourProduit(Produit produit) {
        if (produit.getIdProduit() == null) {
            System.out.println("Erreur : Impossible de mettre à jour un produit sans ID.");
            return;
        }
        produitDAO.update(produit);
    }

    public void supprimerProduit(Integer id) {
        if (id != null && id > 0) {
            produitDAO.delete(id);
        } else {
            System.out.println("Erreur : ID invalide pour la suppression.");
        }
    }
}