package tn.esprit.autolocapi.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.StatutReservation;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.dto.ReservationResponseDto;

class ReservationMapperTest {

    private final ReservationMapper mapper = Mappers.getMapper(ReservationMapper.class);

    @Test
    void mapsReservationAndRelatedClientAndVehicleFieldsIntoFlatDto() throws Exception {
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

        ReservationResponseDto response = mapper.toResponseDto(reservation);
        String json = new ObjectMapper().findAndRegisterModules().writeValueAsString(response);

        assertEquals(9L, response.idReservation());
        assertEquals(LocalDate.of(2026, 12, 20), response.dateDebut());
        assertEquals(LocalDate.of(2026, 12, 25), response.dateFin());
        assertEquals(StatutReservation.CONFIRMEE, response.statut());
        assertEquals("Martin", response.nomClient());
        assertEquals("Lea", response.prenomClient());
        assertEquals("Renault", response.marqueVehicule());
        assertEquals("Clio", response.modeleVehicule());
        assertEquals("123-TUN-456", response.immatriculationVehicule());
        assertFalse(json.contains("\"client\""));
        assertFalse(json.contains("\"vehicule\""));
    }
}
