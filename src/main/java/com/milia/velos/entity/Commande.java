package com.milia.velos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @Column(name = "NUMERO")
    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT")
    private Byte statut;

    @Column(name = "DATE_COMMANDE")
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE") private LocalDate dateLivraisonVoulue;
    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @ManyToOne @JoinColumn(name = "VENDEUR_ID")
    private Employe vendeur;
}
