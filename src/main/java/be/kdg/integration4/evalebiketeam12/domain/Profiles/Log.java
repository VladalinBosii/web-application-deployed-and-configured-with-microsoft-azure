package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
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
    @Column
    private Integer statusCode;

}
