package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import tn.esprit.autoloc.domain.StatutReservation;

public record ReservationRequest(
        @NotNull(message = "dateDebut est obligatoire") LocalDate dateDebut,
        @NotNull(message = "dateFin est obligatoire") LocalDate dateFin,
        @NotNull(message = "statut est obligatoire") StatutReservation statut,
        @NotNull(message = "vehiculeId est obligatoire")
        @Positive(message = "vehiculeId doit être positif") Long vehiculeId,
        @NotNull(message = "clientId est obligatoire")
        @Positive(message = "clientId doit être positif") Long clientId) {
}
