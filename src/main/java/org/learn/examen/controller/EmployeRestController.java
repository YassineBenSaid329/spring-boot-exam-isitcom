package org.learn.examen.controller;

import lombok.AllArgsConstructor;
import org.learn.examen.entity.Employe;
import org.learn.examen.service.ServiceEmploye;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employes")
@AllArgsConstructor
public class EmployeRestController {
    private final ServiceEmploye service;

    @PostMapping
    public ResponseEntity<Employe> addEmploye(@RequestBody Employe employe)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addEmploye(employe));
    }

    @GetMapping("/recherche1")
    public ResponseEntity<List<Employe>> searchByEntrepriseAndQualite(@RequestParam String intitule,@RequestParam String qualite)
    {
        return ResponseEntity.ok(service.findEmployeeByIntituleAndQualite(intitule,qualite));
    }

    @GetMapping("/recherche2/{year}")
    public ResponseEntity<List<Employe>> searchByAnciennete(@PathVariable int year)
    {
        return ResponseEntity.ok(service.findEmployeByAnciennete(year));
    }
}
