

import entity.Produit;
import service.ProduitService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.math.BigDecimal;
import java.util.List;

public class ProduitViewController {

    
    @FXML private TextField txtId;
    @FXML private TextField txtNom;
    @FXML private TextField txtCategorie;
    @FXML private TextField txtMarque;
    @FXML private TextField txtPrix;
    @FXML private TextField txtQuantite;

    @FXML private TableView<Produit> tableProduits;
    @FXML private TableColumn<Produit, Integer> colId;
    @FXML private TableColumn<Produit, String> colNom;
    @FXML private TableColumn<Produit, String> colCategorie;
    @FXML private TableColumn<Produit, String> colMarque;
    @FXML private TableColumn<Produit, BigDecimal> colPrix;
    @FXML private TableColumn<Produit, Integer> colQuantite;

    private ProduitService produitService;
    private ObservableList<Produit> listeProduits; 
    @FXML
    public void initialize() {
        produitService = new ProduitService();

        colId.setCellValueFactory(new PropertyValueFactory<>("idProduit"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomProduit"));
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colMarque.setCellValueFactory(new PropertyValueFactory<>("marque"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantiteStock"));

        rafraichirTable();

        tableProduits.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                remplirFormulaire(newSelection);
            }
        });
    }



    @FXML
    public void handleAjouter() {
        try {
            Produit p = new Produit();
            p.setNomProduit(txtNom.getText());
            p.setCategorie(txtCategorie.getText());
            p.setMarque(txtMarque.getText());
            p.setPrix(new BigDecimal(txtPrix.getText())); 
            p.setQuantiteStock(Integer.parseInt(txtQuantite.getText()));

            produitService.ajouterProduit(p);
            
            rafraichirTable();
            handleVider();
        } catch (Exception e) {
            afficherErreur("Erreur de saisie", "Veuillez vérifier que le prix et la quantité sont bien des nombres.");
        }
    }

    @FXML
    public void handleModifier() {
        if (txtId.getText().isEmpty()) {
            afficherErreur("Action impossible", "Veuillez sélectionner un produit dans le tableau pour le modifier.");
            return;
        }

        try {
            Produit p = new Produit();
            p.setIdProduit(Integer.parseInt(txtId.getText())); 
            p.setNomProduit(txtNom.getText());
            p.setCategorie(txtCategorie.getText());
            p.setMarque(txtMarque.getText());
            p.setPrix(new BigDecimal(txtPrix.getText()));
            p.setQuantiteStock(Integer.parseInt(txtQuantite.getText()));

            produitService.mettreAJourProduit(p);
            rafraichirTable();
            handleVider();
        } catch (Exception e) {
            afficherErreur("Erreur de saisie", "Veuillez vérifier vos données.");
        }
    }

    @FXML
    public void handleSupprimer() {
        if (txtId.getText().isEmpty()) {
            afficherErreur("Action impossible", "Veuillez sélectionner un produit à supprimer.");
            return;
        }
        
        Integer id = Integer.parseInt(txtId.getText());
        produitService.supprimerProduit(id);
        rafraichirTable();
        handleVider();
    }

    @FXML
    public void handleVider() {
        txtId.clear();
        txtNom.clear();
        txtCategorie.clear();
        txtMarque.clear();
        txtPrix.clear();
        txtQuantite.clear();
    }


    private void rafraichirTable() {
        List<Produit> produitsDB = produitService.obtenirTousLesProduits();
        
        listeProduits = FXCollections.observableArrayList(produitsDB);
        tableProduits.setItems(listeProduits);
    }

    private void remplirFormulaire(Produit p) {
        txtId.setText(String.valueOf(p.getIdProduit()));
        txtNom.setText(p.getNomProduit());
        txtCategorie.setText(p.getCategorie());
        txtMarque.setText(p.getMarque());
        txtPrix.setText(p.getPrix().toString());
        txtQuantite.setText(String.valueOf(p.getQuantiteStock()));
    }

    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}