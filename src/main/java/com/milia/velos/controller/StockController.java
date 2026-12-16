package com.milia.velos.controller;

import com.milia.velos.dtos.StockProduitDto;
import com.milia.velos.repository.StockRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StockController {
    private final StockRepository repo;
    public StockController(StockRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/stock")
    public List<StockProduitDto> stock() {
        return repo.stockParProduit();
    }
}