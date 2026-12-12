package tn.esprit.autolocapi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.domain.StatutReservation;
import tn.esprit.autolocapi.service.IClientService;
import tn.esprit.autolocapi.service.IReservationService;

class DtoControllerTest {

    private IClientService clientService;
    private IReservationService reservationService;
    private MockMvc clientMvc;
    private MockMvc reservationMvc;

    @BeforeEach
    void setUp() {
        clientService = mock(IClientService.class);
        reservationService = mock(IReservationService.class);
        clientMvc = MockMvcBuilders.standaloneSetup(new ClientController(clientService)).build();
        reservationMvc =
                MockMvcBuilders.standaloneSetup(new ReservationController(reservationService)).build();
    }

    @Test
    void createsClientWithAllFieldsAtRequestedApiPath() throws Exception {
        when(clientService.ajouterClient(any(ClientRequestDto.class)))
                .thenReturn(new ClientResponseDto(3L, "Martin", "Lea", "0601020304"));

        clientMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Martin","prenom":"Lea","email":"lea@example.com","telephone":"0601020304"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idClient").value(3))
                .andExpect(jsonPath("$.nom").value("Martin"))
                .andExpect(jsonPath("$.telephone").value("0601020304"))
                .andExpect(jsonPath("$.email").doesNotExist());
    }

    @Test
    void createsClientWithoutOptionalFieldsAndRejectsMissingRequiredNames() throws Exception {
        when(clientService.ajouterClient(any(ClientRequestDto.class)))
                .thenReturn(new ClientResponseDto(4L, "Martin", "Lea", null));

        clientMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Martin","prenom":"Lea"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.telephone").doesNotExist());

        clientMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"","prenom":"Lea"}
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void looksUpClientByIdAndReturnsItsDto() throws Exception {
        when(clientService.getClientResponseById(3L))
                .thenReturn(new ClientResponseDto(3L, "Martin", "Lea", "0601020304"));

        clientMvc.perform(get("/api/clients/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idClient").value(3))
                .andExpect(jsonPath("$.prenom").value("Lea"));
    }

    @Test
    void returnsFlatReservationDtosForAllAndForOneClient() throws Exception {
        ReservationResponseDto response = new ReservationResponseDto(
                9L, null, null, StatutReservation.CONFIRMEE, "Martin", "Lea",
                "Renault", "Clio", "123-TUN-456");
        when(reservationService.getAllReservationDtos()).thenReturn(List.of(response));
        when(reservationService.getReservationDtosByClientId(3L)).thenReturn(List.of(response));

        reservationMvc.perform(get("/api/reservations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nomClient").value("Martin"))
                .andExpect(jsonPath("$[0].marqueVehicule").value("Renault"))
                .andExpect(jsonPath("$[0].client").doesNotExist())
                .andExpect(jsonPath("$[0].vehicule").doesNotExist());

        reservationMvc.perform(get("/api/reservations/client/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idReservation").value(9));
    }
}
