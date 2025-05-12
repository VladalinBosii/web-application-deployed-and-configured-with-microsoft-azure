package be.kdg.integration4.evalebiketeam12.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailNotificationServiceImpl implements EmailNotificationService {

    private final JavaMailSender mailSender;

    @Value("${base-url}")
    private String baseUrl;

    public EmailNotificationServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendReportMail(String userEmail, String userName, String testId) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(userEmail);
        msg.setSubject("Your bike check is complete");
        msg.setText(
                "Hi " + userName + ",\n\n"
                        + "Your bike has finished testing.\n"
                        + "You can find a report at the following link: link\n"
                        + "Report id "+ testId + "\n"
                        + "If you have any questions, reply to this email.\n\n"
                        + "Best,\n"
                        + "The eValEbike Team");

        mailSender.send(msg);
    }
}

