package ma.projet.classes;

import javax.persistence.*;

@Entity
@Table(name = "ligne_commande_produit")
public class LigneCommandeProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "quantite")
    private int quantite;

    // Many-to-One relationship with Produit
    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    // Many-to-One relationship with Commande
    @ManyToOne
    @JoinColumn(name = "commande_id")
    private Commande commande;

    // Constructors
    public LigneCommandeProduit() {}

    public LigneCommandeProduit(int quantite, Produit produit, Commande commande) {
        this.quantite = quantite;
        this.produit = produit;
        this.commande = commande;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

//    @Override
//    public String toString() {
//        return "LigneCommandeProduit{" +
//                "id=" + id +
//                ", quantite=" + quantite +
//                ", produit=" + (produit != null ? produit.getReference() : "null") +
//                ", commande=" + (commande != null ? commande.getId() : "null") +
//                '}';
//    }
}
