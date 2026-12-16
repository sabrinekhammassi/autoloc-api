package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.projection.AgenceChiffreAffairesProjection;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    java.util.Optional<Agence> findFirstByNom(String nom);

    List<Agence> findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(BigDecimal montant);

    @Query("select a.idAgence as agenceId, a.nom as agenceNom, sum(c.montantTotal) as chiffreAffaires "
            + "from Agence a left join a.vehicules v left join v.reservations r left join r.contrat c "
            + "group by a.idAgence, a.nom order by a.nom asc")
    List<AgenceChiffreAffairesProjection> calculerChiffreAffairesParAgence();
}
