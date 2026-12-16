package swagger.transformer;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(Throwable.class)
    @ResponseBody
    public ErrorResponse handleException(HttpServletResponse response, Throwable throwable) {
        logError("5000", "Internal Server Error", throwable);
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        return new ErrorResponse("5000");
    }

    private void logError(String code, String message, Throwable throwable) {
        System.out.println(code + " : " + message);
        throwable.printStackTrace();
    }

    class ErrorResponse {

        private String code;
        private String message;
        private Map<String, String> args;

        public ErrorResponse(String code) {
            this.code = code;
        }
    }
}
