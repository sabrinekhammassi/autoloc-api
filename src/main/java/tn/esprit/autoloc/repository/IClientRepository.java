package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.projection.ClientReservationCountProjection;

public interface IClientRepository extends JpaRepository<Client, Long> {
    List<Client> findAllByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    @Query("select c.idClient as clientId, c.nom as nom, c.prenom as prenom, "
            + "count(r.idReservation) as nombreReservations "
            + "from Client c left join c.reservations r "
            + "group by c.idClient, c.nom, c.prenom "
            + "order by count(r.idReservation) desc, c.idClient asc")
    List<ClientReservationCountProjection> trouverClientsLesPlusReserves(Pageable pageable);
}
