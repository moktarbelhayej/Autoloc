package tn.esprit.autolocapi.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final String SERVICE_METHODS =
            "execution(* tn.esprit.autolocapi.service..*(..))";
    private static final long SLOW_METHOD_THRESHOLD_MS = 1_000;
    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around(SERVICE_METHODS)
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedTimeNanos = System.nanoTime() - startTime;
            long elapsedTimeMs = elapsedTimeNanos / 1_000_000;
            String methodName = joinPoint.getSignature().toShortString();
            if (elapsedTimeNanos > SLOW_METHOD_THRESHOLD_MS * 1_000_000) {
                logger.warn("Méthode lente : {} a duré {} ms",
                        methodName, elapsedTimeMs);
            } else {
                logger.info("Temps d'exécution de {} : {} ms",
                        methodName, elapsedTimeMs);
            }
        }
    }
}
