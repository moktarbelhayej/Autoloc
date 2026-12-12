package tn.esprit.autolocapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;

import tn.esprit.autolocapi.config.ExceptionHandlingAspect;
import tn.esprit.autolocapi.config.LoggingAspect;
import tn.esprit.autolocapi.config.PerformanceAspect;

class AopAspectsTest {

    @Test
    void aspectsInterceptServiceCallsAndPreserveResultsAndExceptions() throws InterruptedException {
        AspectJProxyFactory factory = new AspectJProxyFactory(new DemoService());
        factory.addAspect(new LoggingAspect());
        factory.addAspect(new PerformanceAspect());
        factory.addAspect(new ExceptionHandlingAspect());
        DemoService service = factory.getProxy();

        assertEquals("vehicule-42", service.findVehicle(42L));
        assertEquals("operation-lente", service.slowOperation());
        IllegalStateException exception = assertThrows(
                IllegalStateException.class, service::fail);
        assertEquals("erreur de démonstration", exception.getMessage());
    }

    public static class DemoService {

        public String findVehicle(Long id) {
            return "vehicule-" + id;
        }

        public String slowOperation() throws InterruptedException {
            Thread.sleep(1_010);
            return "operation-lente";
        }

        public void fail() {
            throw new IllegalStateException("erreur de démonstration");
        }
    }
}
