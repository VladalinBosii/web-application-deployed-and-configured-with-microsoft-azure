package be.kdg.integration4.evalebiketeam12.presentation.api.aop;

import be.kdg.integration4.evalebiketeam12.service.LogService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

@Aspect
@Component
public class LoggingAspect {

    private final LogService logService;

    public LoggingAspect(LogService logService) {
        this.logService = logService;
    }

    @AfterReturning(
            pointcut = "within(be.kdg.integration4.evalebiketeam12.presentation.api.*Controller) && " +
                    "(@annotation(org.springframework.web.bind.annotation.PostMapping) || " +
                    "@annotation(org.springframework.web.bind.annotation.PatchMapping) || " +
                    "@annotation(org.springframework.web.bind.annotation.DeleteMapping))",
            returning = "responseEntity"
    )
    public void logAfterControllerMethod(JoinPoint joinPoint, ResponseEntity<?> responseEntity) {
        if (!responseEntity.getStatusCode().is2xxSuccessful()) {
            return;
        }

        String action = determineAction(joinPoint);
        String entityName = extractEntityName(joinPoint);
        if (entityName.equals("api")) {
            entityName = "test";
        }
        Long entityId = extractEntityId(joinPoint);

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        logService.save(username, action, entityName, entityId, responseEntity.getStatusCodeValue());
    }

    @AfterReturning(
            pointcut = "within(be.kdg.integration4.evalebiketeam12.presentation.api.*Controller)",
            returning = "responseEntity"
    )
    public void logFailedRequests(JoinPoint joinPoint, ResponseEntity<?> responseEntity) {
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return;
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        String entityName = extractEntityName(joinPoint);

        logService.save(username, "error", entityName, null, responseEntity.getStatusCodeValue());
    }

    private String determineAction(JoinPoint joinPoint) {
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();

        if (method.isAnnotationPresent(PostMapping.class)) return "create";
        if (method.isAnnotationPresent(PatchMapping.class)) return "update";
        if (method.isAnnotationPresent(DeleteMapping.class)) return "delete";

        return "unknown";
    }

    private String extractEntityName(JoinPoint joinPoint) {
        Class<?> controllerClass = joinPoint.getTarget().getClass();
        String className = controllerClass.getSimpleName();

        if (className.endsWith("Controller")) {
            className = className.substring(0, className.length() - "Controller".length());
        }

        if (className.endsWith("s")) {
            className = className.substring(0, className.length() - 1);
        }

        return className.toLowerCase();
    }

    private Long extractEntityId(JoinPoint joinPoint) {
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] args = joinPoint.getArgs();

        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            PathVariable pathVariable = parameter.getAnnotation(PathVariable.class);
            if (pathVariable != null) {
                if (args[i] instanceof Long) {
                    return (Long) args[i];
                } else if (args[i] instanceof String) {
                    return null;
                } else {
                    return args[i] == null ? 0 : Long.parseLong(args[i].toString());
                }
            }
        }
        return null;
    }
}
