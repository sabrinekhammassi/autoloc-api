package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.domain.StatutReservation;

public record ReservationWithContratRequestDTO(
        @NotNull(message = "dateDebut est obligatoire") LocalDate dateDebut,
        @NotNull(message = "dateFin est obligatoire") LocalDate dateFin,
        @NotNull(message = "statut est obligatoire") StatutReservation statut,
        @NotNull(message = "vehiculeId est obligatoire")
        @Positive(message = "vehiculeId doit être positif") Long vehiculeId,
        @NotNull(message = "clientId est obligatoire")
        @Positive(message = "clientId doit être positif") Long clientId,
        @NotNull(message = "dateSignature est obligatoire") LocalDate dateSignature,
        @NotNull(message = "montantTotal est obligatoire")
        @Min(value = 0, message = "montantTotal doit être positif ou nul") BigDecimal montantTotal,
        boolean valide) {
}
