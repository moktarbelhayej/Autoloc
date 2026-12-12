package tn.esprit.autolocapi.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

class ClientMapperTest {

    private final ClientMapper mapper = Mappers.getMapper(ClientMapper.class);

    @Test
    void mapsClientRequestWithAllOptionalFields() {
        ClientRequestDto request = new ClientRequestDto(
                "Martin", "Lea", "lea@example.com", "0601020304");

        Client client = mapper.toEntity(request);

        assertEquals("Martin", client.getNom());
        assertEquals("Lea", client.getPrenom());
        assertEquals("lea@example.com", client.getEmail());
        assertEquals("0601020304", client.getTelephone());
    }

    @Test
    void mapsClientRequestWhenOptionalFieldsAreAbsent() {
        Client client = mapper.toEntity(
                new ClientRequestDto("Martin", "Lea", null, null));

        assertNull(client.getEmail());
        assertNull(client.getTelephone());
    }

    @Test
    void responseDtoContainsOnlyTheRequestedClientFields() {
        Client client = new Client();
        client.setIdClient(17L);
        client.setNom("Martin");
        client.setPrenom("Lea");
        client.setEmail("lea@example.com");
        client.setTelephone("0601020304");

        ClientResponseDto response = mapper.toResponseDto(client);

        assertEquals(new ClientResponseDto(17L, "Martin", "Lea", "0601020304"), response);
    }
}
