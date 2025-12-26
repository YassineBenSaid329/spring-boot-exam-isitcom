package org.learn.examen.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @NoArgsConstructor
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String qualite;
    private int anciennete;
    @ManyToOne
    @JoinColumn(name = "entreprise_id")
    private Entreprise entreprise;

    public Employe(String nom, String qualite, int anciennete, Entreprise entreprise)
    {
        this.anciennete = anciennete;
        this.nom = nom;
        this.qualite = qualite;
        this.entreprise = entreprise;
    }

    public Employe(String nom, String qualite, int anciennete) {
        this.nom = nom;
        this.qualite = qualite;
        this.anciennete = anciennete;
    }
}
