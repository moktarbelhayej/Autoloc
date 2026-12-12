package tn.esprit.autolocapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto requestDto);

    ClientResponseDto toResponseDto(Client client);
}
