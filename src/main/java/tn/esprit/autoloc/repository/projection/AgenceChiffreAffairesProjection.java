package tn.esprit.autoloc.repository.projection;

import java.math.BigDecimal;

public interface AgenceChiffreAffairesProjection {
    Long getAgenceId();

    String getAgenceNom();

    BigDecimal getChiffreAffaires();
}
