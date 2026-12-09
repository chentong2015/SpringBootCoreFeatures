package swagger.exception;

import java.util.Map;

public class ErrorResponse {

    private String code;

    private String message;

    private Map<String, String> args;

    public ErrorResponse() {
        this.code = "1000";
    }

    public ErrorResponse(String code) {
        this.code = code;
    }

    public ErrorResponse(String code, Map<String, String> args) {
        this.code = code;
        this.args = args;
    }

    public String getCode() {
        return code;
    }

    public Map<String, String> getArgs() {
        return args;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
