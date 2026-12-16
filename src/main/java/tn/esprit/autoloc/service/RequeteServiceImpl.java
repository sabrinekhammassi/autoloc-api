package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.AgenceChiffreAffairesDTO;
import tn.esprit.autoloc.web.dto.AgenceResponse;
import tn.esprit.autoloc.web.dto.ClientReservationCountDTO;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;
import tn.esprit.autoloc.web.mapper.ContratMapper;
import tn.esprit.autoloc.web.mapper.ReservationMapper;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RequeteServiceImpl implements IRequeteService {
    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IClientRepository clientRepository;
    private final ContratMapper contratMapper;
    private final ReservationMapper reservationMapper;
    private final AgenceMapper agenceMapper;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public List<ContratDTO> contratsParClient(String nom, String prenom) {
        return contratRepository
                .findAllByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(nom, prenom)
                .stream().map(contratMapper::toResponse).toList();
    }

    @Override
    public List<ReservationResponseDTO> reservationsParClientVehiculeEtPeriode(
            Long clientId, Long vehiculeId, LocalDate dateDebut, LocalDate dateFin) {
        validerPeriode(dateDebut, dateFin);
        return reservationRepository
                .findAllByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDesc(
                        clientId, vehiculeId, dateDebut, dateFin)
                .stream().map(reservationMapper::toResponse).toList();
    }

    @Override
    public List<AgenceResponse> agencesAvecContratSuperieurA(BigDecimal montant) {
        if (montant == null || montant.signum() < 0) {
            throw new IllegalArgumentException("montant doit etre positif ou nul");
        }
        return agenceRepository.findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(montant)
                .stream().map(agenceMapper::toResponse).toList();
    }

    @Override
    public List<VehiculeDTO> vehiculesDisponibles(
            String ville, CategorieVehicule categorie, LocalDate dateDebut, LocalDate dateFin) {
        if (ville == null || ville.isBlank()) {
            throw new IllegalArgumentException("ville est obligatoire");
        }
        validerPeriode(dateDebut, dateFin);
        return vehiculeRepository.findDisponibles(ville.trim(), categorie, dateDebut, dateFin)
                .stream().map(vehiculeMapper::toResponse).toList();
    }

    @Override
    public List<AgenceChiffreAffairesDTO> chiffreAffairesParAgence() {
        return agenceRepository.calculerChiffreAffairesParAgence().stream()
                .map(row -> new AgenceChiffreAffairesDTO(
                        row.getAgenceId(), row.getAgenceNom(),
                        row.getChiffreAffaires() == null ? BigDecimal.ZERO : row.getChiffreAffaires()))
                .toList();
    }

    @Override
    public List<ContratDTO> contratsEcheanceSousHeures(int heures) {
        if (heures <= 0) {
            throw new IllegalArgumentException("heures doit etre strictement positif");
        }

        LocalDateTime maintenant = LocalDateTime.now();
        LocalDate debut = maintenant.toLocalDate();
        // dateFin est un LocalDate : l'echeance est la fin de cette journee.
        LocalDate fin = maintenant.plusHours(heures).toLocalDate().minusDays(1);
        if (fin.isBefore(debut)) {
            return List.of();
        }

        return contratRepository.findAllEcheancesBetween(debut, fin)
                .stream().map(contratMapper::toResponse).toList();
    }

    @Override
    public List<ClientReservationCountDTO> topCinqClientsParReservations() {
        return clientRepository.trouverClientsLesPlusReserves(PageRequest.of(0, 5)).stream()
                .map(row -> new ClientReservationCountDTO(
                        row.getClientId(), row.getNom(), row.getPrenom(), row.getNombreReservations()))
                .toList();
    }

    private static void validerPeriode(LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut == null || dateFin == null) {
            throw new IllegalArgumentException("dateDebut et dateFin sont obligatoires");
        }
        if (dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("dateFin ne peut pas preceder dateDebut");
        }
    }
}
