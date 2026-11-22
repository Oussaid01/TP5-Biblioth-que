package org.example.biblio.repository;


import org.example.biblio.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Integer> {
    List<Livre> findByAuteurContainingIgnoreCase(String auteur);
    List<Livre> findByExemplairesGreaterThan(int exemplaires);
    List<Livre> findByAnneeGreaterThanEqualOrderByAnneeDesc(int annee);
}

