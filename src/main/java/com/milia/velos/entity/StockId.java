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
public class StockId implements Serializable {
    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Column(name = "PRODUIT_ID")
    private Integer produitId;

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StockId s)) return false;
        return Objects.equals(magasinId, s.magasinId) && Objects.equals(produitId, s.produitId);
    }
    @Override public int hashCode() { return Objects.hash(magasinId, produitId); }
}
