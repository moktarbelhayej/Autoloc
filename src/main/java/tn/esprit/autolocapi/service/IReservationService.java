package tn.esprit.autolocapi.service;

import java.util.List;

import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation getReservationById(Long idReservation);
    List<Reservation> getAllReservations();
    List<ReservationResponseDto> getAllReservationDtos();
    List<ReservationResponseDto> getReservationDtosByClientId(Long idClient);
    void supprimerReservation(Long idReservation);
}
