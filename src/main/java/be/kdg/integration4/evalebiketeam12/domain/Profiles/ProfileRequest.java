package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Requestable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.lang.annotation.Annotation;
import java.time.LocalDateTime;

public class ProfileRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Profile profile; // Can hold any Profile, but will validate at runtime using the setter
    private LocalDateTime requestDate;

    public ProfileRequest() {}

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        if (profile != null && !isValidProfile(profile)) {
            throw new IllegalArgumentException("ProfileRequest can only hold profiles annotated with @Requestable.");
        }
        this.profile = profile;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }

    private boolean isValidProfile(Profile profile) {
        Class<? extends Profile> profileClass = profile.getClass();
        Annotation annotation = profileClass.getAnnotation(Requestable.class);
        return annotation != null;
    }
}