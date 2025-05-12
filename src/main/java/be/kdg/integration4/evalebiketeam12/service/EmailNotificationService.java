package be.kdg.integration4.evalebiketeam12.service;

public interface EmailNotificationService {
    void sendReportMail(String userEmail, String userName, String testId);
}
