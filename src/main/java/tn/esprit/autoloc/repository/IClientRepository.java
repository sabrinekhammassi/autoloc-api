package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientReservationCountDTO;

public interface IClientRepository extends JpaRepository<Client, Long> {
    List<Client> findAllByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    @Query("select new tn.esprit.autoloc.web.dto.ClientReservationCountDTO("
            + "c.idClient, c.nom, c.prenom, count(r.idReservation)) "
            + "from Client c left join c.reservations r "
            + "group by c.idClient, c.nom, c.prenom "
            + "order by count(r.idReservation) desc, c.idClient asc")
    List<ClientReservationCountDTO> trouverClientsLesPlusReserves(Pageable pageable);
}
