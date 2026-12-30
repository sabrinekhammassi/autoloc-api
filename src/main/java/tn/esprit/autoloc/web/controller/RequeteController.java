package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.service.IRequeteService;
import tn.esprit.autoloc.web.dto.AgenceChiffreAffairesDTO;
import tn.esprit.autoloc.web.dto.AgenceResponse;
import tn.esprit.autoloc.web.dto.ClientReservationCountDTO;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

@RestController
@RequestMapping("/api/requetes")
@RequiredArgsConstructor
@Tag(name = "Requêtes métier", description = "Recherches Spring Data et rapports JPQL")
public class RequeteController {
    private final IRequeteService service;

    @GetMapping("/contrats/client")
    @Operation(summary = "Contrats d'un client recherché par nom et prénom")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public List<ContratDTO> contratsParClient(@RequestParam String nom, @RequestParam String prenom) {
        return service.contratsParClient(nom, prenom);
    }

    @GetMapping("/reservations/client-vehicule")
    @Operation(summary = "Réservations d'un client et d'un véhicule, triées par date de fin décroissante")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public List<ReservationResponseDTO> reservationsParClientVehicule(
            @RequestParam Long clientId,
            @RequestParam Long vehiculeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return service.reservationsParClientVehiculeEtPeriode(clientId, vehiculeId, dateDebut, dateFin);
    }

    @GetMapping("/agences/contrat-superieur")
    @Operation(summary = "Agences ayant au moins un contrat supérieur au montant indiqué")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public List<AgenceResponse> agencesAvecContratSuperieurA(@RequestParam BigDecimal montant) {
        return service.agencesAvecContratSuperieurA(montant);
    }

    @GetMapping("/vehicules/disponibles")
    @Operation(summary = "Véhicules disponibles pour une ville, une catégorie et une période")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public List<VehiculeDTO> vehiculesDisponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return service.vehiculesDisponibles(ville, categorie, dateDebut, dateFin);
    }

    @GetMapping("/agences/chiffre-affaires")
    @Operation(summary = "Chiffre d'affaires total par agence")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    public List<AgenceChiffreAffairesDTO> chiffreAffairesParAgence() {
        return service.chiffreAffairesParAgence();
    }

    @GetMapping("/contrats/echeance")
    @Operation(summary = "Contrats arrivant à échéance dans les N prochaines heures")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public List<ContratDTO> contratsEcheanceSousHeures(@RequestParam int heures) {
        return service.contratsEcheanceSousHeures(heures);
    }

    @GetMapping("/clients/top-reservations")
    @Operation(summary = "Top 5 des clients par nombre de réservations")
    @ApiResponse(responseCode = "200", description = "Requête réussie")
    public List<ClientReservationCountDTO> topCinqClientsParReservations() {
        return service.topCinqClientsParReservations();
    }
}
