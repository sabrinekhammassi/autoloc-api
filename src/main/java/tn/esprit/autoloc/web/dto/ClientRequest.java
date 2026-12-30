package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ClientRequest(
        @NotBlank(message = "nom est obligatoire")
        @Size(max = 50, message = "nom ne doit pas dépasser 50 caractères") String nom,
        @NotBlank(message = "prenom est obligatoire")
        @Size(max = 50, message = "prenom ne doit pas dépasser 50 caractères") String prenom,
        @NotBlank(message = "email est obligatoire")
        @Email(message = "email invalide")
        @Size(max = 150, message = "email ne doit pas dépasser 150 caractères") String email,
        @Size(max = 20, message = "telephone ne doit pas dépasser 20 caractères") String telephone,
        @NotBlank(message = "numPermis est obligatoire")
        @Size(max = 30, message = "numPermis ne doit pas dépasser 30 caractères") String numPermis,
        @NotNull(message = "dateInscription est obligatoire")
        @PastOrPresent(message = "dateInscription ne peut pas être dans le futur") LocalDate dateInscription) {
}
