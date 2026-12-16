package com.milia.velos.controller;

import com.milia.velos.entity.Produit;
import com.milia.velos.repository.ProduitRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProduitController {
    private final ProduitRepository repo;
    public ProduitController(ProduitRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/produits")
    public List<Produit> liste() {
        return repo.findAll();
    }
}
