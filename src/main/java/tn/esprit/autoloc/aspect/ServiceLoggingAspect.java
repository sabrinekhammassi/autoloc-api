package tn.esprit.autoloc.aspect;

import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ServiceLoggingAspect {
    @Pointcut("execution(public * tn.esprit.autoloc.service.*ServiceImpl.*(..))")
    public void serviceMethod() {
    }

    @Before("serviceMethod()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("[AOP @Before] Début de {} avec les paramètres {}", methodName(joinPoint),
                Arrays.toString(joinPoint.getArgs()));
    }

    @Around("serviceMethod()")
    public Object logDuration(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("[AOP @Around] Durée de {} : {} ms", methodName(joinPoint), duree);
            if (duree > 1000) {
                log.warn("[AOP @Around] Méthode lente : {} a duré plus de 1000 ms ({} ms)",
                        methodName(joinPoint), duree);
            }
        }
    }

    @AfterReturning("serviceMethod()")
    public void logAfterReturning(JoinPoint joinPoint) {
        log.info("[AOP @AfterReturning] {} terminé avec succès", methodName(joinPoint));
    }

    @AfterThrowing(pointcut = "serviceMethod()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        log.warn("[AOP @AfterThrowing] {} a échoué : {}", methodName(joinPoint), exception.toString());
    }

    @After("serviceMethod()")
    public void logAfter(JoinPoint joinPoint) {
        log.info("[AOP @After] Fin de l'appel à {}", methodName(joinPoint));
    }

    private static String methodName(JoinPoint joinPoint) {
        return joinPoint.getSignature().toShortString();
    }
}
