package org.example.biblio.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.beans.JavaBean;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Entity @Table(name = "livres")
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, length = 150)
    private String titre;
    @Column(nullable = false, length = 100)
    private  String auteur;
    private int annee,exemplaires;

}
