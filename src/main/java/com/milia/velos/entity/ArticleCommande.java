package com.milia.velos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande")
public class ArticleCommande {
    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande") @ManyToOne @JoinColumn(name = "NUMERO_COMMANDE")
    private Commande commande;

    @ManyToOne @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;

    @Column(name = "QUANTITE")
    private Integer quantite;

    @Column(name = "PRIX_DEPART")
    private BigDecimal prixDepart;

    @Column(name = "REMISE")
    private BigDecimal remise;
}