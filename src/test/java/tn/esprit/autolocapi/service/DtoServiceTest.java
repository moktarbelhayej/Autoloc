package tn.esprit.autolocapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.StatutReservation;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.mapper.ReservationMapper;
import tn.esprit.autolocapi.repository.ClientRepository;
import tn.esprit.autolocapi.repository.ReservationRepository;

class DtoServiceTest {

    @Test
    void clientServiceCreatesAndLooksUpClientsAsDtos() {
        ClientRepository repository = mock(ClientRepository.class);
        Client client = new Client();
        client.setIdClient(12L);
        client.setNom("Martin");
        client.setPrenom("Lea");
        client.setTelephone("0601020304");
        when(repository.save(any(Client.class))).thenReturn(client);
        when(repository.findById(12L)).thenReturn(Optional.of(client));
        ClientService service = new ClientService(
                repository, Mappers.getMapper(ClientMapper.class));

        ClientResponseDto created = service.ajouterClient(
                new ClientRequestDto("Martin", "Lea", null, "0601020304"));
        ClientResponseDto found = service.getClientResponseById(12L);

        assertEquals(new ClientResponseDto(12L, "Martin", "Lea", "0601020304"), created);
        assertEquals(created, found);
        verify(repository).findById(12L);
    }

    @Test
    void reservationServiceMapsAllAndPerClientQueriesToFlatDtos() {
        ReservationRepository repository = mock(ReservationRepository.class);
        Reservation reservation = sampleReservation();
        when(repository.findAllWithClientAndVehicule()).thenReturn(List.of(reservation));
        when(repository.findByClient_IdClient(12L)).thenReturn(List.of(reservation));
        ReservationService service = new ReservationService(
                repository, Mappers.getMapper(ReservationMapper.class));

        List<ReservationResponseDto> all = service.getAllReservationDtos();
        List<ReservationResponseDto> byClient = service.getReservationDtosByClientId(12L);

        assertEquals("Martin", all.get(0).nomClient());
        assertEquals("Renault", all.get(0).marqueVehicule());
        assertEquals(all, byClient);
        verify(repository).findAllWithClientAndVehicule();
        verify(repository).findByClient_IdClient(12L);
    }

    private Reservation sampleReservation() {
        Client client = new Client();
        client.setNom("Martin");
        client.setPrenom("Lea");
        Vehicule vehicule = new Vehicule();
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");
        vehicule.setImmatriculation("123-TUN-456");
        Reservation reservation = new Reservation();
        reservation.setIdReservation(9L);
        reservation.setDateDebut(LocalDate.of(2026, 12, 20));
        reservation.setDateFin(LocalDate.of(2026, 12, 25));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setClient(client);
        reservation.setVehicule(vehicule);
        return reservation;
    }
}
