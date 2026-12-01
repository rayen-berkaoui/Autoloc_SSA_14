package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4. Agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // 7. Agences dont le nom se termine par une chaîne (LIKE %x)
    List<Agence> findByNomEndingWith(String suffixe);
}
