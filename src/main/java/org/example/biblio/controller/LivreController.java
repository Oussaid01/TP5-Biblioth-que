package org.example.biblio.controller;

import org.example.biblio.model.Livre;
import org.example.biblio.services.LivreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {
    private final LivreService livreService;
    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public List<Livre> lister() {
        return livreService.listerLivres();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> consulter(@PathVariable int id) {
        Livre livre = livreService.trouverLivre(id);
        if (livre == null){
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(livre);
        }
    }

    @GetMapping("/recherche")
    public ResponseEntity rechercher(@RequestParam(required = false) String auteur) {
        List<Livre> livres = livreService.trouverLivreParAuteur(auteur);
        if (!livres.isEmpty()) {
            return ResponseEntity.status(201).body(livres);
        } else {
            return ResponseEntity.status(404).body("Aucun Livre Trouvé");
        }
    }

    @PostMapping
    public ResponseEntity<?> ajouter(@RequestBody Livre livre) {
        try {
            Livre cree = livreService.ajouterLivre(livre);
            return ResponseEntity.status(HttpStatus.CREATED).body(cree);
        }catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<String> supprimer(@RequestParam int id) {
        Boolean deleted = livreService.supprimerLivre(id);

        if (deleted == true) {
            return ResponseEntity.ok("Livre est supprimé");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livre introuvable");
    }

    @PutMapping
    public ResponseEntity<?> modifier(@RequestBody Livre livre) {
        try{
            livreService.modifierLivre(livre);
            return ResponseEntity.status(201).body("Livre est modifié");
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }


    @GetMapping("/disponibles")
    public ResponseEntity<List<Livre>> disponible() {
        List<Livre> livres = livreService.trouverLivreParExemplaire(0);
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/recents")
    public ResponseEntity<List<Livre>> livreParAnneee(@RequestParam(required = true) int depuis) {
        List<Livre> livres = livreService.trouverLivreParAnnee(depuis);
        return ResponseEntity.ok(livres);
    }
}

