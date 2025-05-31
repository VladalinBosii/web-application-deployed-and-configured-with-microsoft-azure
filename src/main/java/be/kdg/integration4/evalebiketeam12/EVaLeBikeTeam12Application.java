package be.kdg.integration4.evalebiketeam12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class EVaLeBikeTeam12Application {

    public static void main(String[] args) {
        SpringApplication.run(EVaLeBikeTeam12Application.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
