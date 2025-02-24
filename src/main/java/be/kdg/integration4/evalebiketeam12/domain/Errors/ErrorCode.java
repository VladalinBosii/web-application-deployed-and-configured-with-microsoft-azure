package be.kdg.integration4.evalebiketeam12.domain.Errors;

public enum ErrorCode {
    ERORR_1("Testbench"),
    ERORR_2("Website");
    String label;
    ErrorCode(String label) {
        this.label=label;
    }
}
