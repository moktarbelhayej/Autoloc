package tn.esprit.autolocapi.config;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final String SERVICE_METHODS =
            "execution(* tn.esprit.autolocapi.service..*(..))";
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before(SERVICE_METHODS)
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("Appel de {} avec les paramètres {}",
                joinPoint.getSignature().toShortString(),
                Arrays.deepToString(joinPoint.getArgs()));
    }

    @After(SERVICE_METHODS)
    public void logMethodExit(JoinPoint joinPoint) {
        logger.info("Fin de l'exécution de {}",
                joinPoint.getSignature().toShortString());
    }
}
