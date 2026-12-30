package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

public record VehiculeRequest(
        @NotBlank(message = "immatriculation est obligatoire")
        @Size(max = 20, message = "immatriculation ne doit pas dépasser 20 caractères") String immatriculation,
        @NotBlank(message = "marque est obligatoire")
        @Size(max = 50, message = "marque ne doit pas dépasser 50 caractères") String marque,
        @NotBlank(message = "modele est obligatoire")
        @Size(max = 50, message = "modele ne doit pas dépasser 50 caractères") String modele,
        @NotNull(message = "categorie est obligatoire") CategorieVehicule categorie,
        @NotNull(message = "tarifJournalier est obligatoire")
        @Min(value = 0, message = "tarifJournalier doit être positif ou nul") BigDecimal tarifJournalier,
        @NotNull(message = "statut est obligatoire") StatutVehicule statut,
        @NotNull(message = "agenceId est obligatoire")
        @Positive(message = "agenceId doit être positif") Long agenceId) {
}
