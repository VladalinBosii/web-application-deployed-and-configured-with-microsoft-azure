package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import be.kdg.integration4.evalebiketeam12.service.EmailNotificationService;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/notifyUser")
public class NotificationController {

    private final EmailNotificationService emailService;
    private final TestService testService;

    public NotificationController(EmailNotificationService emailService, TestService testService) {
        this.emailService = emailService;
        this.testService = testService;
    }
    @PostMapping("/{testId}")
    @PreAuthorize("hasAnyRole('TECHNICIAN','ADMIN')")
    public ResponseEntity<?> sendReportDoneEmail(
            @PathVariable String testId) {
        Bike bike = testService
                .getBikeWithModelAndOwnerByTestId(testId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "No test or bike found for ID " + testId
                        )
                );

        try {
            // 2) Delegate everything to the EmailService
            emailService.sendReportMail(
                    bike.getOwner().getEmail(),
                    bike.getOwner().getFirstName() + " " + bike.getOwner().getLastName(),
                    testId
            );
            return ResponseEntity.ok("Email sent!");
        } catch (MailException me) {
            return ResponseEntity
                    .status(HttpStatus.BAD_GATEWAY)
                    .body("Unable to send email at this time");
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
