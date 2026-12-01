package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    private static final String SERVICE_METHODS = "execution(* tn.esprit.autoloc.service.*.*(..))";

    @Before(SERVICE_METHODS)
    public void logBefore(JoinPoint joinPoint) {
        log.info("[LOGGING] Appel de la méthode : {} | Paramètres : {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @After(SERVICE_METHODS)
    public void logAfter(JoinPoint joinPoint) {
        log.info("[LOGGING] Fin d'exécution de la méthode : {}",
                joinPoint.getSignature().getName());
    }
}