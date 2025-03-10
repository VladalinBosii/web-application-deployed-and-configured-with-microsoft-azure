package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Errors.TestBenchError;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name= "role")
@NoArgsConstructor
public abstract class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    @OneToMany
    private List<TestBenchError> testBenchErrors=new ArrayList<>();

    @OneToMany(fetch=FetchType.LAZY)
    private final List<Log> logs = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<TestBenchError> getTestBenchErrors() {
        return testBenchErrors;
    }

    public void setTestBenchErrors(List<TestBenchError> testBenchErrors) {
        this.testBenchErrors = testBenchErrors;
    }

    public List<Log> getLogs() {
        return logs;
    }
}
