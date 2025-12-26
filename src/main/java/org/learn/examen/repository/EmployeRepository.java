package org.learn.examen.repository;

import org.learn.examen.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
    List<Employe> findByEntreprise_IntituleAndQualite(String intitule, String qualite);
    List<Employe> findByAncienneteLessThan(int year);
}
