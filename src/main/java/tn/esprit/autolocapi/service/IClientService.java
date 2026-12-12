package tn.esprit.autolocapi.service;

import java.util.List;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

public interface IClientService {
    Client ajouterClient(Client client);
    ClientResponseDto ajouterClient(ClientRequestDto requestDto);
    Client modifierClient(Client client);
    Client getClientById(Long idClient);
    ClientResponseDto getClientResponseById(Long idClient);
    List<Client> getAllClients();
    void supprimerClient(Long idClient);
}
