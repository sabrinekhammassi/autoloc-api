package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AgenceRequest(
        @NotBlank(message = "nom est obligatoire")
        @Size(max = 100, message = "nom ne doit pas dépasser 100 caractères") String nom,
        @NotBlank(message = "ville est obligatoire")
        @Size(max = 100, message = "ville ne doit pas dépasser 100 caractères") String ville,
        @NotBlank(message = "adresse est obligatoire")
        @Size(max = 255, message = "adresse ne doit pas dépasser 255 caractères") String adresse,
        @Size(max = 20, message = "telephone ne doit pas dépasser 20 caractères") String telephone) {
}
