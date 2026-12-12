package tn.esprit.autolocapi.dto;

import java.time.LocalDate;

import tn.esprit.autolocapi.domain.StatutReservation;

public record ReservationResponseDto(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        String nomClient,
        String prenomClient,
        String marqueVehicule,
        String modeleVehicule,
        String immatriculationVehicule) {
}
