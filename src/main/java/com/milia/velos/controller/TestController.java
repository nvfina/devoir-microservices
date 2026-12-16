package com.milia.velos.controller;

import com.milia.velos.entity.*;
import jakarta.persistence.EntityManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {
    private final EntityManager em;
    public TestController(EntityManager em) { this.em = em; }

    @GetMapping("/test/clients")
    public List<Client> clients() {
        return em.createQuery("select c from Client c", Client.class).setMaxResults(5).getResultList();
    }

    @GetMapping("/test/commandes")
    public List<Commande> commandes() {
        return em.createQuery("select c from Commande c", Commande.class).setMaxResults(5).getResultList();
    }

    @GetMapping("/test/articles")
    public List<ArticleCommande> articles() {
        return em.createQuery("select a from ArticleCommande a", ArticleCommande.class).setMaxResults(5).getResultList();
    }
}