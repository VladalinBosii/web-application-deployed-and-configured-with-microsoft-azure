package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Profile profile;
    @Column
    private String message;
    @Column
    private LocalDateTime timestamp;

    public long getId() {
        return id;
    }

    public Profile getProfile() {
        return profile;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
