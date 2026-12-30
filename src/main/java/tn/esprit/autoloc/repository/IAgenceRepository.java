package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceChiffreAffairesDTO;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    java.util.Optional<Agence> findFirstByNom(String nom);

    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    @Query("select new tn.esprit.autoloc.web.dto.AgenceChiffreAffairesDTO(a.idAgence, a.nom, sum(c.montantTotal)) "
            + "from Agence a left join a.vehicules v left join v.reservations r left join r.contrat c "
            + "group by a.idAgence, a.nom order by a.nom asc")
    List<AgenceChiffreAffairesDTO> calculerChiffreAffairesParAgence();
}
