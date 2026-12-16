package com.milia.velos.repository;

import com.milia.velos.dtos.StockProduitDto;
import com.milia.velos.entity.Stock;
import com.milia.velos.entity.StockId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, StockId> {
    @Query("select new com.milia.velos.dtos.StockProduitDto(p.id, p.nom, coalesce(sum(s.quantite), 0L)) " +
            "from Produit p left join Stock s on s.produit = p " +
            "group by p.id, p.nom")
    List<StockProduitDto> stockParProduit();
}