package com.milia.velos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "produit", catalog = "production")
public class Produit {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM")
    private String nom;

    @ManyToOne
    @JoinColumn(name = "MARQUE_ID")
    private Marque marque;

    @ManyToOne @JoinColumn(name = "CATEGORIE_ID") private Categorie categorie;
    @Column(name = "ANNEE_MODEL")
    private Short anneeModel;

    @Column(name = "PRIX_DEPART")
    private BigDecimal prixDepart;
}
