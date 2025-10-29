package com.example.TP8.controllers;

import com.example.TP8.entities.Compte;
import com.example.TP8.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banque")
public class CompteController1 {

    @Autowired
    private CompteRepository compteRepository;

    @GetMapping("/comptes")
    public List<Compte> aficherComptes(){
        return compteRepository.findAll();
    }

    @GetMapping("/comptes/{id}")
    public ResponseEntity<Compte> affichercompteParId(@PathVariable Long id){
        return compteRepository.findById(id)
                .map(compte -> ResponseEntity.ok().body(compte))
                .orElse(ResponseEntity.notFound().build());
        }

    @PostMapping("/comptes/add")
    public Compte ajoutCompte (@RequestBody Compte compte){
        return compteRepository.save(compte);
    }

    @PostMapping("/compte/edit/{id}")
    public ResponseEntity<Compte> modifierCompteParId(@PathVariable Long id, @RequestBody Compte compteDet){
        return compteRepository.findById(id)
                .map(compte -> {
                    compte.setSolde(compteDet.getSolde());
                    compte.setType((compteDet.getType()));
                    compte.setDateCreation(compteDet.getDateCreation());
                    Compte updatedCompte = compteRepository.save(compte);
                    return ResponseEntity.ok().body(updatedCompte);
                }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/comptes/remove/{id}")
    public ResponseEntity<Void> supprimerCompte(@PathVariable Long id){
        return compteRepository.findById(id).
                map(compte -> {
                    compteRepository.delete(compte);
                    return ResponseEntity.ok().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }

}
