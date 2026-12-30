package tn.esprit.autoloc.aspect;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceLoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceLoggingAspect.class);

    @Pointcut("execution(public * tn.esprit.autoloc.service.*ServiceImpl.*(..))")
    public void serviceMethod() {
    }

    @Before("serviceMethod()")
    public void logBefore(JoinPoint joinPoint) {
        LOGGER.info("[AOP @Before] Début de {} avec les paramètres {}", methodName(joinPoint),
                Arrays.toString(joinPoint.getArgs()));
    }

    @Around("serviceMethod()")
    public Object logDuration(ProceedingJoinPoint joinPoint) throws Throwable {
        long startNanos = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedMillis = (System.nanoTime() - startNanos) / 1_000_000;
            LOGGER.info("[AOP @Around] Durée de {} : {} ms", methodName(joinPoint), elapsedMillis);
            if (elapsedMillis > 1000) {
                LOGGER.warn("[AOP @Around] Méthode lente : {} a duré plus de 1000 ms ({} ms)",
                        methodName(joinPoint), elapsedMillis);
            }
        }
    }

    @AfterReturning("serviceMethod()")
    public void logAfterReturning(JoinPoint joinPoint) {
        LOGGER.info("[AOP @AfterReturning] {} terminé avec succès", methodName(joinPoint));
    }

    @AfterThrowing(pointcut = "serviceMethod()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        LOGGER.warn("[AOP @AfterThrowing] {} a échoué : {}", methodName(joinPoint), exception.toString());
    }

    @After("serviceMethod()")
    public void logAfter(JoinPoint joinPoint) {
        LOGGER.info("[AOP @After] Fin de l'appel à {}", methodName(joinPoint));
    }

    private static String methodName(JoinPoint joinPoint) {
        return joinPoint.getSignature().toShortString();
    }
}
