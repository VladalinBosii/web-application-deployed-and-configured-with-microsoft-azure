package be.kdg.integration4.evalebiketeam12.exceptions;
import be.kdg.integration4.evalebiketeam12.service.LogService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.resource.NoResourceFoundException;


@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final LogService logService;

    public GlobalExceptionHandler(LogService logService) {
        this.logService = logService;
    }

    //needs to be thrown in service (500)
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<Map<String, String>> handleDatabaseError(DatabaseException ex) {
        logger.error("Database error occurred:", ex);
        saveErrorLog("database", HttpStatus.INTERNAL_SERVER_ERROR);

        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    //needs to be thrown in service (409 ?)
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Map<String, String>> handleCustomException(CustomException ex) {
        logger.warn("Custom exception occurred: {}", ex.getMessage());
        saveErrorLog("custom", HttpStatus.CONFLICT);

        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    //403
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, String>> handleAccessDeniedException(AccessDeniedException ex) {
        logger.warn("Access denied error occurred:", ex);
        saveErrorLog("access", HttpStatus.FORBIDDEN);

        Map<String, String> error = new HashMap<>();
        error.put("error", "You do not have permission to access this resource.");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
    }

    //400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        logger.warn("Validation error occurred:", ex);
        saveErrorLog("validation", HttpStatus.BAD_REQUEST);

        Map<String, String> error = new HashMap<>();
        error.put("error", "Validation failed: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    //404
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String, String>> handleNoResourceFoundException(NoResourceFoundException ex) {
        logger.warn("Resource not found error occurred:", ex);
        //save into system logs
        saveErrorLog("notfound", HttpStatus.NOT_FOUND);

        //Create json error message
        Map<String, String> error = new HashMap<>();
        error.put("error", "The requested resource was not found.");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    //500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
        logger.error("Unhandled exception occurred:", ex);
        saveErrorLog("system", HttpStatus.INTERNAL_SERVER_ERROR);

        Map<String, String> error = new HashMap<>();
        error.put("error", "An unexpected error occurred. Please contact support.");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    private void saveErrorLog(String defaultEntityName, HttpStatus status) {
        //Get current user
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = (authentication != null) ? authentication.getName() : "anonymous";


        //Get http request
        String path = "unknown";
        var requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes servletRequestAttributes) {
            path = servletRequestAttributes.getRequest().getRequestURI();
        }

        String entityName = extractEntityNameFromPath(path, defaultEntityName);

        if (entityName.equals("static") || entityName.equals("favicon.ico")) {
            return;
        }

        //save it
        logService.save(username, "error", entityName, null, status.value());
    }

    private String extractEntityNameFromPath(String path, String defaultEntityName) {
        if (path == null || path.isBlank()) return defaultEntityName;

        String[] parts = path.split("/");
        for (String part : parts) {
            if (!part.isBlank() && !part.equalsIgnoreCase("api") && !part.matches("\\d+")) {
                return singularize(part.toLowerCase());
            }
        }
        return defaultEntityName;
    }

    private String singularize(String word) {
        if (word.endsWith("s") && word.length() > 1) {
            return word.substring(0, word.length() - 1);
        }
        return word;
    }
}
