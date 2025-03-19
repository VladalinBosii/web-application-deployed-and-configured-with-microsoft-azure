package be.kdg.integration4.evalebiketeam12.domain.Errors;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Error {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "error_seq")
    @SequenceGenerator(name = "error_seq", sequenceName = "error_sequence", allocationSize = 1)
    private long id;
    @Column
    private String message;
    @Column
    private LocalDateTime timestamp;
    @Enumerated(EnumType.STRING)
    private ErrorCode errorCode;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
}
