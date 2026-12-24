package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger log = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(pointcut = "execution(* tn.esprit.autoloc.service.*.*(..))", throwing = "exception")
    public void apresException(JoinPoint joinPoint, Throwable exception) {
        log.error("Méthode concernée : {}", joinPoint.getSignature().getName());
        log.error("Type de l'exception : {}", exception.getClass().getSimpleName());
        log.error("Message d'erreur : {}", exception.getMessage());
    }
}
