package fr.dpeynot.mimir.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "@within(fr.dpeynot.mimir.definitions.listeners.Listener)", throwing = "ex")
    public void handleException(JoinPoint joinPoint, Exception ex) {
        log.error("Exception caught in listener {}", joinPoint.getSignature().getName(),ex);
    }

}
