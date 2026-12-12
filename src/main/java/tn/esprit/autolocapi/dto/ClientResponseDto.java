package tn.esprit.autolocapi.dto;

public record ClientResponseDto(
        Long idClient,
        String nom,
        String prenom,
        String telephone) {
}
