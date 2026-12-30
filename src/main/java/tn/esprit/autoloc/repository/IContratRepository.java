package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    boolean existsByReservationIdReservation(Long reservationId);

    List<Contrat> findAllByReservationClientNomIgnoreCaseAndReservationClientPrenomIgnoreCase(
            String nom, String prenom);

    @Query("select c from Contrat c "
            + "where c.valide = true and c.reservation.dateFin between :dateDebut and :dateFin "
            + "order by c.reservation.dateFin asc")
    List<Contrat> findAllEcheancesBetween(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin);

    List<Contrat> findAllByValideTrueAndReservationDateFinBetween(LocalDate debut, LocalDate fin);
}
