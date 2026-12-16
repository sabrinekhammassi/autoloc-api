package tn.esprit.autoloc.web.dto;

import java.math.BigDecimal;

public record AgenceChiffreAffairesDTO(Long agenceId, String agenceNom, BigDecimal chiffreAffaires) {
}
