package com.milia.velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class ArticleCommandeId implements Serializable {
    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ArticleCommandeId a)) return false;
        return Objects.equals(numeroCommande, a.numeroCommande)
                && Objects.equals(ligne, a.ligne);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroCommande, ligne);
    }

}
