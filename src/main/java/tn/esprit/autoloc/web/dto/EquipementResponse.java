package tn.esprit.autoloc.web.dto;

import java.util.List;

public record EquipementResponse(Long id, String libelle, List<Long> vehiculeIds) {
}
