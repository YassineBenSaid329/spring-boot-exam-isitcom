package org.learn.examen.repository;

import org.learn.examen.entity.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Integer> {
    List<Entreprise> findByVille(String ville);

}
