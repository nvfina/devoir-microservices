package com.milia.velos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "employe")
public class Employe extends Personne {
    @Column(name = "ACTIF")
    private Byte actif;

    @ManyToOne @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @ManyToOne @JoinColumn(name = "MANAGER_ID")
    private Employe manager;

}
