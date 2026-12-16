package tn.esprit.autoloc.repository.projection;

public interface ClientReservationCountProjection {
    Long getClientId();

    String getNom();

    String getPrenom();

    Long getNombreReservations();
}
