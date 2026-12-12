package tn.esprit.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final String SERVICE_METHODS =
            "execution(* tn.esprit.autolocapi.service..*(..))";
    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(pointcut = SERVICE_METHODS, throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        logger.error("Exception dans {} : {} - {}",
                joinPoint.getSignature().toShortString(),
                exception.getClass().getName(),
                exception.getMessage());
    }
}
