package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.web.dto.AgenceChiffreAffairesDTO;
import tn.esprit.autoloc.web.dto.AgenceResponse;
import tn.esprit.autoloc.web.dto.ClientReservationCountDTO;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

public interface IRequeteService {
    List<ContratDTO> contratsParClient(String nom, String prenom);

    List<ReservationResponseDTO> reservationsParClientVehiculeEtPeriode(
            Long clientId, Long vehiculeId, LocalDate dateDebut, LocalDate dateFin);

    List<AgenceResponse> agencesAvecContratSuperieurA(BigDecimal montant);

    List<VehiculeDTO> vehiculesDisponibles(
            String ville, CategorieVehicule categorie, LocalDate dateDebut, LocalDate dateFin);

    List<AgenceChiffreAffairesDTO> chiffreAffairesParAgence();

    List<ContratDTO> contratsEcheanceSousHeures(int heures);

    List<ClientReservationCountDTO> topCinqClientsParReservations();
}
