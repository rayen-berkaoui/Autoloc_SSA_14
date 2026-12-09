package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(vehicule));
    }

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/marque/{marque}")
    public List<Vehicule> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @GetMapping("/statut/{statut}")
    public List<Vehicule> findByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.findByStatut(statut);
    }

    // ===== Partie II – Recherches partielles =====
    // 5. GET /api/vehicules/marque-contient/nau
    @GetMapping("/marque-contient/{chaine}")
    public List<Vehicule> findByMarqueContenant(@PathVariable String chaine) {
        return vehiculeService.findByMarqueContenant(chaine);
    }

    // 6. GET /api/vehicules/modele-commence/Me
    @GetMapping("/modele-commence/{prefixe}")
    public List<Vehicule> findByModeleCommencantPar(@PathVariable String prefixe) {
        return vehiculeService.findByModeleCommencantPar(prefixe);
    }

    // ===== Partie III – Comparaisons numériques =====
    // 8. GET /api/vehicules/tarif/superieur?valeur=100
    @GetMapping("/tarif/superieur")
    public List<Vehicule> findByTarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal valeur) {
        return vehiculeService.findByTarifSuperieur(valeur);
    }

    // 9. GET /api/vehicules/tarif/inferieur?valeur=50
    @GetMapping("/tarif/inferieur")
    public List<Vehicule> findByTarifInferieur(@RequestParam(defaultValue = "50") BigDecimal valeur) {
        return vehiculeService.findByTarifInferieur(valeur);
    }

    // 10. GET /api/vehicules/tarif/superieur-ou-egal?valeur=80
    @GetMapping("/tarif/superieur-ou-egal")
    public List<Vehicule> findByTarifSuperieurOuEgal(@RequestParam(defaultValue = "80") BigDecimal valeur) {
        return vehiculeService.findByTarifSuperieurOuEgal(valeur);
    }

    // ===== Partie IV – Combinaison de critères =====
    // 11. GET /api/vehicules/marque/Renault/statut/DISPONIBLE
    @GetMapping("/marque/{marque}/statut/{statut}")
    public List<Vehicule> findByMarqueEtStatut(@PathVariable String marque, @PathVariable StatutVehicule statut) {
        return vehiculeService.findByMarqueEtStatut(marque, statut);
    }

    // 12. GET /api/vehicules/categories?c1=SUV&c2=BERLINE
    @GetMapping("/categories")
    public List<Vehicule> findByCategorieOuCategorie(@RequestParam(defaultValue = "SUV") CategorieVehicule c1,
                                                     @RequestParam(defaultValue = "BERLINE") CategorieVehicule c2) {
        return vehiculeService.findByCategorieOuCategorie(c1, c2);
    }

    // 13. GET /api/vehicules/marque/Renault/tarif-inferieur?valeur=100
    @GetMapping("/marque/{marque}/tarif-inferieur")
    public List<Vehicule> findByMarqueEtTarifInferieur(@PathVariable String marque,
                                                       @RequestParam(defaultValue = "100") BigDecimal valeur) {
        return vehiculeService.findByMarqueEtTarifInferieur(marque, valeur);
    }

    // ===== Partie VI – Tri =====
    // 17. GET /api/vehicules/disponibles/tri-tarif-croissant
    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<Vehicule> findDisponiblesParTarifCroissant() {
        return vehiculeService.findDisponiblesParTarifCroissant();
    }

    // 18. GET /api/vehicules/tri-tarif-decroissant
    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> findAllParTarifDecroissant() {
        return vehiculeService.findAllParTarifDecroissant();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/affecter")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    //1
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/count-par-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
