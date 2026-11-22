package org.example.biblio.services;

import org.example.biblio.model.Livre;
import org.example.biblio.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivreService {
    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public List<Livre> listerLivres(){
        return    livreRepository.findAll();
    }

    public Livre trouverLivre(int id){
        return livreRepository.findById(id).orElse(null);
    }

    public List<Livre> trouverLivreParAuteur(String auteur){
        return livreRepository.findByAuteurContainingIgnoreCase(auteur);
    }

    public Livre ajouterLivre(Livre livre) {
        if (livre.getExemplaires() < 0){
            throw  new IllegalArgumentException("Le nombre d'exemplaires doit être positif");
        }else{
        return livreRepository.save(livre);
        }
    }

    public Livre modifierLivre(Livre nouveauLivre) {
        if (nouveauLivre.getExemplaires() < 0) {
            throw new IllegalArgumentException("Le nombre d'exemplaires doit être positif");
        }

        if (!livreRepository.existsById(nouveauLivre.getId())) {
            throw new IllegalArgumentException("Livre introuvable avec l'id " + nouveauLivre.getId());
        }else {

            Livre livre = livreRepository.findById(nouveauLivre.getId()).orElseThrow(() -> new IllegalArgumentException("Livre introuvable!"));
            livre.setAnnee(nouveauLivre.getAnnee());
            livre.setExemplaires(nouveauLivre.getExemplaires());
            livre.setAuteur(nouveauLivre.getAuteur());
            livre.setTitre(nouveauLivre.getTitre());

            return livreRepository.save(livre);

        }
    }

   public Boolean supprimerLivre(int id) {
       if (!livreRepository.existsById(id)) {
           return false;
       } else {
           livreRepository.deleteById(id);
           return true;
       }
   }

   public List<Livre> trouverLivreParExemplaire(int e){
        return livreRepository.findByExemplairesGreaterThan(e);
   }

   public List<Livre> trouverLivreParAnnee(int annee){
        return livreRepository.findByAnneeGreaterThanEqualOrderByAnneeDesc(annee);
   }
}
