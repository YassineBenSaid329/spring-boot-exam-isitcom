package org.learn.examen.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
public class Entreprise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private String intitule;
    private String ville;
    @OneToMany(mappedBy = "entreprise")
    @JsonIgnore
    private List<Employe> employees;

    public Entreprise(String intitule, String ville){
        this.intitule = intitule;
        this.ville = ville;
    }

    public Entreprise(String intitule, String ville, List<Employe> employees) {
        this.intitule = intitule;
        this.ville = ville;
        this.employees = employees;
    }
}
