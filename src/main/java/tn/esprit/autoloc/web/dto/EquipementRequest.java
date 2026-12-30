package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EquipementRequest(
        @NotBlank(message = "libelle est obligatoire")
        @Size(max = 100, message = "libelle ne doit pas dépasser 100 caractères") String libelle) {
}
