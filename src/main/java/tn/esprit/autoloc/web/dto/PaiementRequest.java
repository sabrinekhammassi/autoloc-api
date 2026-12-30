package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.domain.ModePaiement;

public record PaiementRequest(
        @NotNull(message = "montant est obligatoire")
        @Min(value = 0, message = "montant doit être positif ou nul") BigDecimal montant,
        @NotNull(message = "datePaiement est obligatoire") LocalDate datePaiement,
        @NotNull(message = "modePaiement est obligatoire") ModePaiement modePaiement) {
}
