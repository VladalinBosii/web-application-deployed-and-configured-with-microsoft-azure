package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import be.kdg.integration4.evalebiketeam12.service.EmailNotificationServiceImpl;
import jakarta.validation.constraints.Email;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/api/notifyUser")
public class NotificationController {

    private final EmailNotificationServiceImpl emailService;
    private final BikeService bikeService;

    public NotificationController(EmailNotificationServiceImpl emailService, BikeService bikeService) {
        this.emailService = emailService;
        this.bikeService = bikeService;
    }
    @PostMapping("/{testId}")
    public ResponseEntity<?> sendReportDoneEmail(
            @PathVariable Long bikeId,
            @PathVariable String testId) {

        Bike bike = bikeService
                .getBikeWithBikeModelAndOwner(bikeId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Bike not found with id " + bikeId
                        )
                );

        String userEmail = bike.getOwner().getEmail();
        String userName = String.format("%s %s",
                bike.getOwner().getFirstName(),
                bike.getOwner().getLastName());
        try {
            emailService.sendReportMail(userEmail, userName, testId);
            return ResponseEntity.ok("Email sent!");
        } catch (Exception ex) {
            return ResponseEntity
                    .status(429)
                    .body("Error: " + ex.getMessage());
        }
    }
    @PostMapping("/{userEmail}/{userName}/{testId}")
    public ResponseEntity<?> sendDummyReportDoneEmail(            @PathVariable String userEmail,
                                                                  @PathVariable String userName,
                                                                  @PathVariable String testId
                                                                  ){
        emailService.sendReportMail(userEmail, userName, testId);
        return ResponseEntity.ok("Email sent!");
    }


}
