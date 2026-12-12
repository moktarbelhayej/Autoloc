package tn.esprit.autolocapi.service;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.domain.Equipement;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import lombok.AllArgsConstructor;       

@Service
@AllArgsConstructor 
public class VehiculeService implements IVehiculeService {
    private static final Logger logger = LoggerFactory.getLogger(VehiculeService.class);
    private static final DateTimeFormatter REPORT_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

   /* @Autowired 
    private IVehiculeRepository vehiculeRepository;
    */ 
   private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
	@Override
	public Vehicule getvehiculeById(Long id) {
		return vehiculeRepository.findById(id).orElse(null);
	}

	@Override
	public List<Vehicule> getAllVehicules() {
		return vehiculeRepository.findAll();
	}

	@Override
	public Vehicule ajouterVehicule(Vehicule vehicule) {
		return vehiculeRepository.save(vehicule);
	}

	@Override
	public Vehicule modifierVehicule(Vehicule vehicule) {
		return vehiculeRepository.save(vehicule);
	}

	@Override
	public void supprimerVehicule(Long id) {
		vehiculeRepository.deleteById(id);
	}

	@Scheduled(initialDelay = 5_000, fixedRate = 60_000)
	public void actualiserEtatVehicules() {
		int total = vehiculeRepository.findAll().size();
		logger.info("Actualisation de l'état des véhicules à {} : {} véhicule(s) enregistré(s).",
		        LocalDateTime.now().format(REPORT_DATE_FORMAT), total);
	}

	@Scheduled(cron = "0 0 9 * * MON")
	public void genererRapportVehicules() {
		int total = vehiculeRepository.findAll().size();
		logger.info("Rapport hebdomadaire des véhicules généré le {} : {} véhicule(s) au total.",
		        LocalDateTime.now().format(REPORT_DATE_FORMAT), total);
	}

	@Override
	@Transactional
	public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
		Vehicule vehicule = vehiculeRepository.findById(idVehicule)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Vehicule introuvable : " + idVehicule));
		Equipement equipement = equipementRepository.findById(idEquipement)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Equipement introuvable : " + idEquipement));
		if (!vehicule.getEquipements().contains(equipement)) {
			vehicule.getEquipements().add(equipement);
		}
		return vehiculeRepository.save(vehicule);
	}

	@Override
	@Transactional
	public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
		Vehicule vehicule = vehiculeRepository.findById(idVehicule)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Vehicule introuvable : " + idVehicule));
		Equipement equipement = equipementRepository.findById(idEquipement)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Equipement introuvable : " + idEquipement));
		vehicule.getEquipements().remove(equipement);
		return vehiculeRepository.save(vehicule);
	}
}
