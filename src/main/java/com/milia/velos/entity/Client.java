package com.milia.velos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "client")
public class Client extends Personne {

    @Embedded
    private Adresse adresse;
}
