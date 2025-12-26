package org.learn.examen.service;

import org.learn.examen.entity.Employe;

import java.util.List;

public interface IServiceEmploye {
    Employe addEmploye(Employe employe);
    List<Employe> findEmployeeByIntituleAndQualite(String intitule, String qualite);
    List<Employe> findEmployeByAnciennete(int year);
}
