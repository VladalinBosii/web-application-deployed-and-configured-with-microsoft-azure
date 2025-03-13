package be.kdg.integration4.evalebiketeam12.domain.Profiles;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.lang.annotation.Annotation;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class ProfileRequest {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id")
    private Profile profile; // Can hold any Profile, but will validate at runtime using the setter
    @Setter
    private LocalDateTime requestDate;

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        if (profile != null && !isValidProfile(profile)) {
            throw new IllegalArgumentException("ProfileRequest can only hold profiles annotated with @Requestable.");
        }
        this.profile = profile;
    }

    private boolean isValidProfile(Profile profile) {
        Class<? extends Profile> profileClass = profile.getClass();
        Annotation annotation = profileClass.getAnnotation(Requestable.class);
        return annotation != null;
    }
}