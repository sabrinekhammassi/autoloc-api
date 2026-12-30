package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeSchedulerService {
    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void terminerLocationsEtLibererVehicules() {
        LocalDate aujourdHui = LocalDate.now();
        List<Reservation> reservationsTerminees = reservationRepository
                .findAllByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, aujourdHui);

        for (Reservation reservation : reservationsTerminees) {
            reservation.setStatut(StatutReservation.TERMINEE);
            Vehicule vehicule = reservation.getVehicule();
            // Un véhicule en maintenance ne doit pas redevenir disponible.
            if (vehicule.getStatut() != StatutVehicule.MAINTENANCE) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
            }
            log.info("Location {} terminée ; véhicule {} : {}.",
                    reservation.getIdReservation(), vehicule.getIdVehicule(), vehicule.getStatut());
        }

        reservationRepository.saveAll(reservationsTerminees);
        List<Vehicule> vehicules = reservationsTerminees.stream()
                .map(Reservation::getVehicule)
                .distinct()
                .toList();
        vehiculeRepository.saveAll(vehicules);
    }
}
