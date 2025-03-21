package be.kdg.integration4.evalebiketeam12.configuration;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Requestable;
import org.reflections.Reflections;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class RoleConfig {
    private static final String PROFILE_PACKAGE = "be.kdg.integration4.evalebiketeam12.domain.Profiles";

    @Bean
    public List<Class<? extends Profile>> requestableRoles() {
        Reflections reflections = new Reflections(PROFILE_PACKAGE);
        return reflections.getSubTypesOf(Profile.class).stream()
                .filter(clazz -> clazz.isAnnotationPresent(Requestable.class))
                .collect(Collectors.toList());
    }
}
