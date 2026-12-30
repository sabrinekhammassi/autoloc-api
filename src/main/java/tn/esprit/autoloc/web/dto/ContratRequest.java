package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ContratRequest(
        @NotNull(message = "dateSignature est obligatoire") LocalDate dateSignature,
        @NotNull(message = "montantTotal est obligatoire")
        @Min(value = 0, message = "montantTotal doit être positif ou nul") BigDecimal montantTotal,
        boolean valide,
        @NotNull(message = "reservationId est obligatoire")
        @Positive(message = "reservationId doit être positif") Long reservationId,
        @Valid List<PaiementRequest> paiements) {
}
