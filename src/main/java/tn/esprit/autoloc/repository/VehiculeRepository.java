package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Partie I – Recherches simples =====
    // 1. Véhicules ayant une marque précise
    List<Vehicule> findByMarque(String marque);

    // 2. Véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Véhicules ayant un statut donné (ex : DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ===== Partie II – Recherches partielles =====
    // 5. Marque contenant une chaîne (LIKE %x%)
    List<Vehicule> findByMarqueContaining(String chaine);

    // 6. Modèle commençant par une chaîne (LIKE x%)
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // ===== Partie III – Comparaisons numériques =====
    // 8. Tarif > valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Tarif < valeur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10. Tarif >= valeur
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV – Combinaison de critères =====
    // 11. Marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12. Catégorie1 OU catégorie2 (ex : SUV OU BERLINE)
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13. Marque ET tarif < valeur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI – Tri =====
    // 17. Véhicules d'un statut donné triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18. Tous les véhicules triés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ===== Atelier JPQL =====
    // Véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Nombre de véhicules de chaque agence : [idAgence, nom, nombre]
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
