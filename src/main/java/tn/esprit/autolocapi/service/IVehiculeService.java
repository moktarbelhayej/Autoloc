package tn.esprit.autolocapi.service;
import tn.esprit.autolocapi.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    public Vehicule ajouterVehicule(Vehicule vehicule);
    public Vehicule modifierVehicule(Vehicule vehicule);
    public Vehicule getvehiculeById(Long idVehicule);
    public List<Vehicule> getAllVehicules();
    public void supprimerVehicule(Long idVehicule);
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

}
