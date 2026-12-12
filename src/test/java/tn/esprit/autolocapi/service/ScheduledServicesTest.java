package tn.esprit.autolocapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.lang.reflect.Method;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.scheduling.annotation.Scheduled;

import tn.esprit.autolocapi.AutolocApiApplication;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

class ScheduledServicesTest {

    @Test
    void vehicleTasksReadAndReportTheCurrentVehicleCount() {
        VehiculeRepository vehiculeRepository = mock(VehiculeRepository.class);
        when(vehiculeRepository.findAll()).thenReturn(
                List.of(mock(Vehicule.class), mock(Vehicule.class), mock(Vehicule.class)));
        VehiculeService service = new VehiculeService(
                vehiculeRepository, mock(EquipementRepository.class));

        service.actualiserEtatVehicules();
        service.genererRapportVehicules();

        verify(vehiculeRepository, org.mockito.Mockito.times(2)).findAll();
    }

    @Test
    void agencyTaskReadsAndReportsTheCurrentAgencyCount() {
        AgenceRepository agenceRepository = mock(AgenceRepository.class);
        when(agenceRepository.findAll()).thenReturn(
                List.of(mock(Agence.class), mock(Agence.class)));
        AgenceService service = new AgenceService(agenceRepository);

        service.suivreNombreAgences();

        verify(agenceRepository).findAll();
    }

    @Test
    void scheduledTasksUseTheRequestedIntervalsAndCron() throws Exception {
        assertSchedule(VehiculeService.class, "actualiserEtatVehicules",
                5_000, 60_000, -1, "");
        assertSchedule(AgenceService.class, "suivreNombreAgences",
                -1, -1, 120_000, "");
        assertSchedule(VehiculeService.class, "genererRapportVehicules",
                -1, -1, -1, "0 0 9 * * MON");
        assertNotNull(AutolocApiApplication.class.getAnnotation(
                org.springframework.scheduling.annotation.EnableScheduling.class));
    }

    private void assertSchedule(Class<?> serviceType, String methodName,
            long initialDelay, long fixedRate, long fixedDelay, String cron) throws Exception {
        Method method = serviceType.getMethod(methodName);
        Scheduled schedule = method.getAnnotation(Scheduled.class);

        assertNotNull(schedule);
        assertEquals(initialDelay, schedule.initialDelay());
        assertEquals(fixedRate, schedule.fixedRate());
        assertEquals(fixedDelay, schedule.fixedDelay());
        assertEquals(cron, schedule.cron());
    }
}
