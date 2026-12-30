package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.domain.RoleEmploye;

public record EmployeRequest(
        @NotBlank(message = "nom est obligatoire")
        @Size(max = 50, message = "nom ne doit pas dépasser 50 caractères") String nom,
        @NotBlank(message = "prenom est obligatoire")
        @Size(max = 50, message = "prenom ne doit pas dépasser 50 caractères") String prenom,
        @NotNull(message = "role est obligatoire") RoleEmploye role,
        @NotNull(message = "agenceId est obligatoire")
        @Positive(message = "agenceId doit être positif") Long agenceId) {
}
