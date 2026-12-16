package com.milia.velos.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stock", catalog = "production")
public class Stock {

    @EmbeddedId
    private StockId id;

    @MapsId("magasinId")
    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @MapsId("produitId")
    @ManyToOne
    @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;

    @Column(name = "QUANTITE")
    private Integer quantite;


}
