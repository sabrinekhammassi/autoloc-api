package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record MaintenanceRequest(
        @NotNull(message = "dateDebut est obligatoire") LocalDate dateDebut,
        LocalDate dateFin,
        @NotBlank(message = "description est obligatoire")
        @Size(max = 1000, message = "description ne doit pas dépasser 1000 caractères") String description,
        @NotNull(message = "vehiculeId est obligatoire")
        @Positive(message = "vehiculeId doit être positif") Long vehiculeId) {
}
