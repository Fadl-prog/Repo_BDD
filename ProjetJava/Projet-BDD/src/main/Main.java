package main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // On charge le fichier FXML qui se trouve dans le <default package> (à la racine)
            // Le "/" au début est très important car ton fichier n'est pas dans un sous-dossier
            Parent root = FXMLLoader.load(getClass().getResource("/ProduitView.fxml"));
            
            // On crée la scène avec notre interface
            Scene scene = new Scene(root);
            
            // Configuration de la fenêtre principale
            primaryStage.setTitle("Application de Gestion des Produits");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false); // Optionnel : empêche de redimensionner la fenêtre
            primaryStage.show();
            
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'interface graphique !");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Lance l'application JavaFX
        launch(args);
    }
}