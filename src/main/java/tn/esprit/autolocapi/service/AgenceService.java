package tn.esprit.autolocapi.service;

import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import lombok.AllArgsConstructor;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {
    private static final Logger logger = LoggerFactory.getLogger(AgenceService.class);
    private static final DateTimeFormatter CHECK_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }

    @Scheduled(fixedDelay = 120_000)
    public void suivreNombreAgences() {
        int total = agenceRepository.findAll().size();
        logger.info("Vérification du nombre d'agences à {} : {} agence(s) enregistrée(s).",
                LocalDateTime.now().format(CHECK_DATE_FORMAT), total);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        if (agence.getVehicules() == null || agence.getVehicules().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "L'agence doit contenir au moins un vehicule");
        }
        for (Vehicule vehicule : agence.getVehicules()) {
            vehicule.setAgence(agence);
        }
        return agenceRepository.save(agence);
    }
}
