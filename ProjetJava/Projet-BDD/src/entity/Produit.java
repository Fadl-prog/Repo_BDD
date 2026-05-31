package entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "Produit")
public class Produit implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produit")
    private Integer idProduit;

    @Column(name = "nom_produit", nullable = false, length = 100)
    private String nomProduit;

    @Column(name = "categorie", nullable = false, length = 50)
    private String categorie;

    @Column(name = "marque", length = 50)
    private String marque;

    @Column(name = "prix", nullable = false, precision = 10, scale = 2)
    private BigDecimal prix;

    @Column(name = "quantite_stock")
    private Integer quantiteStock;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "date_ajout", insertable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateAjout;

    @Column(name = "disponible")
    private Boolean disponible;

    public Produit() {
        this.quantiteStock = 0; 
        this.disponible = true;
    }

    public Produit(String nomProduit, String categorie, String marque, BigDecimal prix, Integer quantiteStock, String description, Boolean disponible) {
        this.nomProduit = nomProduit;
        this.categorie = categorie;
        this.marque = marque;
        this.prix = prix;
        this.quantiteStock = quantiteStock != null ? quantiteStock : 0;
        this.description = description;
        this.disponible = disponible != null ? disponible : true;
    }

    public Integer getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(Integer idProduit) {
        this.idProduit = idProduit;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public Integer getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(Integer quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(Date dateAjout) {
        this.dateAjout = dateAjout;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    
    @Override
    public String toString() {
        return "Produit{" +
                "idProduit=" + idProduit +
                ", nomProduit='" + nomProduit + '\'' +
                ", categorie='" + categorie + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", quantiteStock=" + quantiteStock +
                ", description='" + description + '\'' +
                ", dateAjout=" + dateAjout +
                ", disponible=" + disponible +
                '}';
    }
}