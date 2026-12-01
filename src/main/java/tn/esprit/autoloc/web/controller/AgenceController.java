package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    public ResponseEntity<Agence> create(@RequestBody Agence agence) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.create(agence));
    }

    @PostMapping("/avec-vehicules")
    public ResponseEntity<Agence> ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(agenceService.ajouterAgenceEtAffecterVehicules(agence));
    }

    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/ville/{ville}")
    public List<Agence> findByVille(@PathVariable String ville) {
        return agenceService.findByVille(ville);
    }

    // 7. GET /api/agences/nom-termine/Centre
    @GetMapping("/nom-termine/{suffixe}")
    public List<Agence> findByNomSeTerminantPar(@PathVariable String suffixe) {
        return agenceService.findByNomSeTerminantPar(suffixe);
    }

    @GetMapping("/{id}")
    public Agence findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PutMapping("/{id}")
    public Agence update(@PathVariable Long id, @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agenceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}