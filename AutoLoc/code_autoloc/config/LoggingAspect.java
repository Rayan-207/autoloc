package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void avantMethode(JoinPoint joinPoint) {
        log.info("Méthode appelée : {}", joinPoint.getSignature().getName());
        log.info("Paramètres : {}", Arrays.toString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void apresMethode(JoinPoint joinPoint) {
        log.info("Fin de la méthode : {}", joinPoint.getSignature().getName());
    }
}
