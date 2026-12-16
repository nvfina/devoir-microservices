package com.milia.velos.controller;

import com.milia.velos.entity.Employe;
import com.milia.velos.repository.EmployeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeController {
    private final EmployeRepository repo;
    public EmployeController(EmployeRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/employes")
    public List<Employe> liste() {
        return repo.findAll();
    }
}
