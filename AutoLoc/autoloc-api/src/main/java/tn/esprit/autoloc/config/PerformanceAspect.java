package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTempsExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String nomMethode = joinPoint.getSignature().getName();
            log.info("Temps d'exécution de {} : {} ms", nomMethode, duree);
            if (duree > 1000) {
                log.warn("La méthode {} dépasse 1000 ms ({} ms)", nomMethode, duree);
            }
        }
    }
}
