package org.learn.examen.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.learn.examen.entity.Employe;
import org.learn.examen.repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceEmploye implements IServiceEmploye {
    private final EmployeRepository repo;

    @Override
    public Employe addEmploye(Employe employe) {
        return repo.save(employe);
    }

    @Override
    public List<Employe> findEmployeByAnciennete(int year) {
        return repo.findByAncienneteLessThan(year);
    }

    @Override
    public List<Employe> findEmployeeByIntituleAndQualite(String intitule, String qualite) {
        return repo.findByEntreprise_IntituleAndQualite(intitule, qualite);
    }
}
