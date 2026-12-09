package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule update(Long id, Vehicule vehicule);
    void delete(Long id);
    Vehicule findById(Long id);
    List<Vehicule> findAll();

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Partie II
    List<Vehicule> findByMarqueContenant(String chaine);
    List<Vehicule> findByModeleCommencantPar(String prefixe);

    // Partie III
    List<Vehicule> findByTarifSuperieur(BigDecimal tarif);
    List<Vehicule> findByTarifInferieur(BigDecimal tarif);
    List<Vehicule> findByTarifSuperieurOuEgal(BigDecimal tarif);

    // Partie IV
    List<Vehicule> findByMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByCategorieOuCategorie(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> findByMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    // Partie VI
    List<Vehicule> findDisponiblesParTarifCroissant();
    List<Vehicule> findAllParTarifDecroissant();

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Atelier JPQL
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}
